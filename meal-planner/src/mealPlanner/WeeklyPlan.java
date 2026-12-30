package mealPlanner;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ThreadLocalRandom;
import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.xml.sax.SAXException;

import candidateRecipes.CandidateRecipes;
import candidateRecipes.CandidateRecipesPackage;
import mealSchedule.Meal;
import mealSchedule.MealSchedule;
import mealSchedule.MealScheduleFactory;
import mealSchedule.MealSchedulePackage;
import recipebook.Ingredient;
import recipebook.Recipe;
import recipebook.RecipeBook;
import recipebook.RecipebookPackage;
import shoppingList.Item;
import shoppingList.ShoppingList;
import shoppingList.ShoppingListPackage;
import supermarket.Supermarket;
import supermarket.SupermarketPackage;
import userPrefrences.UserPrefrences;
import userPrefrences.UserPrefrencesFactory;
import userPrefrences.UserPrefrencesPackage;
import yearPlan.YearPlanPackage;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.plugin.EcorePlugin;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EContentAdapter;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.m2m.qvt.oml.BasicModelExtent;
import org.eclipse.m2m.qvt.oml.ExecutionContextImpl;
import org.eclipse.m2m.qvt.oml.TransformationExecutor;

final class WeeklyPlan {
	private static final String STORE = "models/supermarket/Supermarket.xmi";
    // metamodel files inside the models folder, by namespace
    private static final Map<String, String> METAMODELS = Map.of(
            RecipebookPackage.eNS_URI, "recipe-book/recipebook.ecore",
            UserPrefrencesPackage.eNS_URI, "user-preferences/userPrefrences.ecore",
            CandidateRecipesPackage.eNS_URI, "candidate-recipes/candidateRecipes.ecore",
            MealSchedulePackage.eNS_URI, "meal-schedule/mealSchedule.ecore",
            SupermarketPackage.eNS_URI, "supermarket/supermarket.ecore",
            ShoppingListPackage.eNS_URI, "shopping-list/shoppingList.ecore",
            YearPlanPackage.eNS_URI, "year-plan/yearPlan.ecore",
            csv.CsvPackage.eNS_URI, "csv.ecore");
    private static final Map<String, Object> SAVE_OPTIONS = Map.of(XMLResource.OPTION_ENCODING, "UTF-8");

    // the three model files that belong to one week
    record WeekFiles(String preferences, String schedule, String shopping) {
        // the files used before the calendar was added
        static final WeekFiles ORIGINAL = new WeekFiles("models/user-preferences/UserPrefrences.xmi",
                "models/meal-schedule/GeneratedMealSchedule.xmi", "models/shopping-list/GeneratedShoppingList.xmi");

        static WeekFiles of(int year, int week) {
            String folder = String.format(java.util.Locale.ROOT, "models/weeks/%d/week-%02d/", year, week);
            return new WeekFiles(folder + "UserPrefrences.xmi", folder + "MealSchedule.xmi", folder + "ShoppingList.xmi");
        }
    }

    record MealSlot(String day, String mealType) {
        static MealSlot of(Meal meal) {
            return new MealSlot(meal.getDay(), meal.getMealType());
        }
    }

    record MealStatus(Meal meal, List<String> missing) {}
    record ReplanResult(boolean saved, boolean noCandidates, List<String> unsuitableMealTypes) {}
    record Assessment(ShoppingList shopping, double pricedTotal, double budget,
                      List<MealStatus> meals, boolean complete) {
        boolean overBudget() {
            return budget > 0 && pricedTotal - budget > 0.000001;
        }
    }

    static final class LockedMealException extends IOException {
        LockedMealException(String message) {
            super(message);
        }
    }

    private final Path project;
    // every week shares the recipe book, the store and the resource set
    private final ResourceSetImpl resources;
    private final Resource storeResource;
    private final Resource scheduleResource;
    private final Resource shoppingResource;
    private final Resource book;
    private final Resource preferences;
    private final Runnable changed;
    // loading a transformation is slow, so the pricing one is kept for all weeks
    private final TransformationExecutor[] pricing;
    // watch nested changes in the store and recipe book
    private EContentAdapter modelListener() {
        return new EContentAdapter() {
            @Override
            public void notifyChanged(Notification notification) {
                super.notifyChanged(notification);
                if (!notification.isTouch() && notification.getEventType() != Notification.REMOVING_ADAPTER
                        && notification.getEventType() != Notification.RESOLVE) {
                    changed.run();
                }
            }
        };
    }

    WeeklyPlan(Path project, Runnable changed) throws IOException {
        this.project = project;
        this.changed = changed;
        resources = new ResourceSetImpl();
        pricing = new TransformationExecutor[1];
        URI base = URI.createFileURI(project.toString()).appendSegment("");
        EcorePlugin.getPlatformResourceMap().put("meal-planner", base);
        org.eclipse.ocl.pivot.model.OCLstdlib.install();
        org.eclipse.ocl.pivot.internal.delegate.OCLDelegateDomain.initialize(null);
        org.eclipse.ocl.pivot.model.OCLstdlib.install();
        org.eclipse.ocl.pivot.internal.delegate.OCLDelegateDomain.initialize(null);
        resources.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
        var packages = new org.eclipse.emf.ecore.EPackage[] {
            RecipebookPackage.eINSTANCE, UserPrefrencesPackage.eINSTANCE, CandidateRecipesPackage.eINSTANCE,
            MealSchedulePackage.eINSTANCE, SupermarketPackage.eINSTANCE, ShoppingListPackage.eINSTANCE,
            YearPlanPackage.eINSTANCE, csv.CsvPackage.eINSTANCE
        };
        for (var modelPackage : packages) {
            resources.getPackageRegistry().put(modelPackage.getNsURI(), modelPackage);
            resources.getPackageRegistry().put("platform:/resource/meal-planner/models/"
                    + METAMODELS.get(modelPackage.getNsURI()), modelPackage);
        }

        book = resources.getResource(uri("models/recipe-book/RecipeBook.xmi"), true);
        preferences = resources.getResource(uri(WeekFiles.ORIGINAL.preferences()), true);
        storeResource = resources.getResource(uri(STORE), true);
        scheduleResource = resources.getResource(uri(WeekFiles.ORIGINAL.schedule()), true);
        shoppingResource = resources.createResource(uri(WeekFiles.ORIGINAL.shopping()));
        storeResource.eAdapters().add(modelListener());
        book.eAdapters().add(modelListener());
    }

    // another week with its own preferences, schedule and shopping list
    WeeklyPlan(WeeklyPlan shared, WeekFiles files, int week) {
        project = shared.project;
        changed = shared.changed;
        resources = shared.resources;
        pricing = shared.pricing;
        storeResource = shared.storeResource;
        book = shared.book;
        // nothing is written until the week is saved
        preferences = loadOrCreate(files.preferences(), WeeklyPlan::defaultPreferences);
        scheduleResource = loadOrCreate(files.schedule(), () -> {
            var empty = MealScheduleFactory.eINSTANCE.createMealSchedule();
            empty.setWeek(week);
            return empty;
        });
        var shopping = resources.getResource(uri(files.shopping()), false);
        shoppingResource = shopping != null ? shopping : resources.createResource(uri(files.shopping()));
    }

    Resource loadOrCreate(String file, java.util.function.Supplier<org.eclipse.emf.ecore.EObject> empty) {
        if (Files.exists(project.resolve(file))) {
            return resources.getResource(uri(file), true);
        }
        var resource = resources.createResource(uri(file));
        resource.getContents().add(empty.get());
        return resource;
    }

    static UserPrefrences defaultPreferences() {
        var defaults = UserPrefrencesFactory.eINSTANCE.createUserPrefrences();
        defaults.setNumberOfPeople(1);
        defaults.setDaysPerWeek(5);
        return defaults;
    }

    // the saved parts of this week, or null when a file does not exist yet
    UserPrefrences savedPreferences() {
        return isSaved(preferences) ? currentPreferences() : null;
    }

    MealSchedule savedSchedule() {
        return isSaved(scheduleResource) ? schedule() : null;
    }

    ShoppingList savedShopping() throws IOException {
        if (!isSaved(shoppingResource)) {
            return null;
        }
        if (shoppingResource.getContents().isEmpty()) {
            shoppingResource.load(Map.of());
        }
        return (ShoppingList) shoppingResource.getContents().getFirst();
    }

    static boolean isSaved(Resource resource) {
        return Files.exists(Path.of(resource.getURI().toFileString()));
    }

    Supermarket store() {
        return (Supermarket) storeResource.getContents().getFirst();
    }

    Path storePath() {
        return project.resolve(STORE);
    }

    void reloadStore(byte[] bytes) throws IOException {
        var staged = new XMIResourceFactoryImpl().createResource(uri(STORE));
        resources.getResources().add(staged);
        try {
            staged.load(new ByteArrayInputStream(bytes), Map.of());
            if (staged.getContents().size() != 1 || !(staged.getContents().getFirst() instanceof Supermarket replacement)) {
                throw new IOException("Supermarket.xmi must contain a Supermarket.");
            }
            storeResource.getContents().set(0, replacement);
        } finally {
            resources.getResources().remove(staged);
        }
    }

    RecipeBook recipeBook() {
        return (RecipeBook) book.getContents().getFirst();
    }
    

    // CSV import: T2M (text -> Csv model), then M2M (QVTo CsvToSupermarket), then merge into the store
    void importCsv(String text) {
        csv.CsvFile csvModel = CsvToModel.parse(text.lines().toList());
        OclCheck.check(csvModel); //OCL of csv.ecore : HasRows , SixCells
        var output = execute("CsvToSupermarket", new ExecutionContextImpl(),
                new BasicModelExtent(java.util.Collections.singletonList(csvModel)), new BasicModelExtent(book.getContents()));
        var imported = (Supermarket) output.getContents().getFirst();
        for (var product : List.copyOf(imported.getProducts())) {
            var same = store().getProducts().stream()
                    .filter(p -> p.getName().equalsIgnoreCase(product.getName())
                            && p.getPackageQuantity() == product.getPackageQuantity())
                    .findFirst();
            if (same.isPresent()) {
                same.get().setPrice(product.getPrice());
                same.get().setAvailable(product.isAvailable());
            } else {
                store().getProducts().add(product);
            }
        }
        for (String aisle : imported.getAisles()) {
            if (!store().getAisles().contains(aisle)) {
                store().getAisles().add(aisle);
            }
        }
    }

    void saveCatalog(boolean storeChanged) throws IOException {
        Resource resource = storeChanged ? storeResource : book;
        writeModel(resource, resource.getContents().getFirst());
    }

  
        // ...your existing code stays below
    // Plans refer to recipes by position, so every plan is written again after a recipe is removed.
    // Meals that used the recipe stay in the plan without one. Returns how many there are for each plan.
    Map<WeeklyPlan, Integer> deleteRecipe(Recipe recipe, java.util.Collection<WeeklyPlan> plans) throws IOException {
        var recipes = recipeBook().getRecipes();
        int position = recipes.indexOf(recipe);
        var emptied = new java.util.LinkedHashMap<WeeklyPlan, List<Meal>>();
        for (var plan : plans) {
            EcoreUtil.resolveAll(plan.schedule());
            emptied.put(plan, plan.schedule().getMeals().stream().filter(meal -> meal.getRecipe() == recipe).toList());
        }
        emptied.values().forEach(meals -> meals.forEach(meal -> meal.setRecipe(null)));
        recipes.remove(position);
        try {
            saveRecipesAndPlans(plans);
        } catch (IOException | RuntimeException exception) {
            // put everything back, so the files keep matching each other
            recipes.add(position, recipe);
            emptied.values().forEach(meals -> meals.forEach(meal -> meal.setRecipe(recipe)));
            try {
                saveRecipesAndPlans(plans);
            } catch (IOException | RuntimeException second) {
                exception.addSuppressed(second);
            }
            throw exception;
        }
        var counts = new java.util.LinkedHashMap<WeeklyPlan, Integer>();
        emptied.forEach((plan, meals) -> counts.put(plan, meals.size()));
        return counts;
    }

    private void saveRecipesAndPlans(java.util.Collection<WeeklyPlan> plans) throws IOException {
        saveCatalog(false);
        for (var plan : plans) {
            writeModel(plan.scheduleResource, plan.schedule());
        }
    }

    // save the applied filters so the browser can restore them on restart
    void savePreferences(UserPrefrences settings) throws IOException {
        var previous = currentPreferences();
        var copy = EcoreUtil.copy(settings);
        preferences.getContents().set(0, copy);
        try {
            writeModel(preferences, copy);
        } catch (IOException | RuntimeException exception) {
            preferences.getContents().set(0, previous);
            throw exception;
        }
    }

    Assessment assessment(UserPrefrences settings) {
        return assess(schedule(), settings);
    }

    Assessment refresh() throws IOException {
        return refresh(currentPreferences());
    }

    Assessment refresh(UserPrefrences settings) throws IOException {
        Assessment assessment = assessment(settings);
        // opening the shopping list of an empty week does not create files
        if (isSaved(scheduleResource)) {
            save(shoppingResource, assessment.shopping());
        }
        return assessment;
    }

    ReplanResult replan(List<String> permittedFallbacks) throws IOException {
        // reload preferences in case the model was edited in eclipse
        preferences.unload();
        preferences.load(Map.of());
        return replan(currentPreferences(), permittedFallbacks, java.util.Set.of(), null);
    }

    private UserPrefrences currentPreferences() {
        return (UserPrefrences) preferences.getContents().getFirst();
    }

    UserPrefrences preferencesSnapshot() {
        return EcoreUtil.copy(currentPreferences());
    }

    List<Ingredient> ingredients() {
        return List.copyOf(((RecipeBook) book.getContents().getFirst()).getIngredients());
    }

    MealSchedule schedule() {
        return (MealSchedule) scheduleResource.getContents().getFirst();
    }

    // find a plan that respects the selected slots and budget
    ReplanResult replan(UserPrefrences settings, List<String> permittedFallbacks,
                        java.util.Set<MealSlot> lockedSlots, java.util.Set<MealSlot> selectedSlots) throws IOException {
        if (selectedSlots != null && !selectedSlots.containsAll(lockedSlots)) {
            throw new LockedMealException("Your selection removes a locked meal. Unlock it or select that slot.");
        }
        if (selectedSlots != null && selectedSlots.isEmpty()) {
            throw new LockedMealException("Select at least one meal to plan.");
        }
        if (selectedSlots != null) {
            settings = EcoreUtil.copy(settings);
            settings.setDaysPerWeek(7);
        }
        var lockedMeals = new java.util.HashMap<MealSlot, Recipe>();
        for (Meal meal : schedule().getMeals()) {
            MealSlot slot = MealSlot.of(meal);
            if (lockedSlots.contains(slot) && meal.getRecipe() != null) {
                if (settings.isVegetarianOnly() && !meal.getRecipe().isVegetarian()) {
                    throw new LockedMealException(slot.day() + " " + slot.mealType()
                            + " has a locked recipe that is not marked vegetarian. Unlock it to continue.");
                }
                lockedMeals.put(slot, meal.getRecipe());
                List<String> missingIngredients = missing(meal.getRecipe());
                if (!missingIngredients.isEmpty()) {
                    throw new LockedMealException(slot.day() + " " + slot.mealType()
                            + " is locked and missing " + String.join(", ", missingIngredients)
                            + ". Unlock it to find a replacement.");
                }
            }
        }

        var settingsExtent = new BasicModelExtent(java.util.Collections.singletonList(settings));
        var filters = execute("FilterCandidateRecipes", new ExecutionContextImpl(),
                new BasicModelExtent(book.getContents()), settingsExtent);
        var candidates = (CandidateRecipes) filters.getContents().getFirst();
        candidates.getRecipes().removeIf(recipe -> !missing(recipe).isEmpty());
        if (candidates.getRecipes().isEmpty() && lockedMeals.isEmpty()) {
            return new ReplanResult(false, true, List.of());
        }
        int week = ((MealSchedule) scheduleResource.getContents().getFirst()).getWeek();
        var executor = executor("GenerateMealSchedule");
        try {
            for (int attempt = 0; attempt < 32; attempt++) {
                var context = new ExecutionContextImpl();
                context.setConfigProperty("weekNumber", week);
                context.setConfigProperty("randomSeed", ThreadLocalRandom.current().nextInt(65536));
                for (String mealType : permittedFallbacks) {
                    context.setConfigProperty("allow" + mealType + "Fallback", true);
                }
                var output = new BasicModelExtent();
                check(executor.execute(context, new BasicModelExtent(java.util.Collections.singletonList(candidates)),
                        settingsExtent, output));
                var proposal = (MealSchedule) output.getContents().getFirst();
                if (selectedSlots != null) {
                    proposal.getMeals().removeIf(meal -> !selectedSlots.contains(MealSlot.of(meal)));
                }
                var remainingLocks = new java.util.HashSet<>(lockedMeals.keySet());
                for (Meal meal : proposal.getMeals()) {
                    MealSlot slot = MealSlot.of(meal);
                    if (remainingLocks.remove(slot)) {
                        meal.setRecipe(lockedMeals.get(slot));
                    }
                }
                if (!remainingLocks.isEmpty()) {
                    throw new LockedMealException("The selected number of days removes a locked meal. "
                            + "Unlock that meal or increase the number of days.");
                }
                if (candidates.getRecipes().isEmpty()
                        && proposal.getMeals().stream().anyMatch(meal -> meal.getRecipe() == null)) {
                    return new ReplanResult(false, true, List.of());
                }
                List<String> unavailableTypes = proposal.getMeals().stream()
                        .filter(meal -> meal.getRecipe() == null).map(Meal::getMealType).distinct().toList();
                if (!unavailableTypes.isEmpty()) {
                    return new ReplanResult(false, false, unavailableTypes);
                }
                var assessment = assess(proposal, settings);
                if (!proposal.getMeals().isEmpty() && assessment.complete() && !assessment.overBudget()) {
                    // check both models first so that neither file is replaced if one is invalid
                    OclCheck.check(proposal);
                    OclCheck.check(assessment.shopping());
                    save(scheduleResource, proposal);
                    save(shoppingResource, assessment.shopping());
                    return new ReplanResult(true, false, List.of());
                }
            }
            return new ReplanResult(false, false, List.of());
        } finally {
            executor.cleanup();
        }
    }

    static String ingredientLabel(Ingredient ingredient) {
        return ingredient == null || ingredient.eIsProxy() ? "Unlinked ingredient" : ingredient.getName();
    }

    List<String> missing(Recipe recipe) {
        var missing = new TreeSet<String>();
        for (var entry : recipe.getIngredients()) {
            var ingredient = entry.getIngredient();
            boolean found = ingredient != null && !ingredient.eIsProxy() && store().getProducts().stream().anyMatch(product ->
                    product.isAvailable() && product.getIngredient() == ingredient
                    && java.util.Objects.equals(product.getUnit(), entry.getUnit())
                    && product.getPackageQuantity() > 0 && product.getPrice() >= 0);
            if (!found) {
                missing.add(ingredientLabel(ingredient));
            }
        }
        return List.copyOf(missing);
    }

    // price the shopping list and check whether each meal is available
    private Assessment assess(MealSchedule schedule, UserPrefrences settings) {
        if (pricing[0] == null) {
            pricing[0] = executor("MealScheduleToShoppingList");
        }
        var output = new BasicModelExtent();
        check(pricing[0].execute(new ExecutionContextImpl(),
                new BasicModelExtent(java.util.Collections.singletonList(schedule)),
                new BasicModelExtent(java.util.Collections.singletonList(store())), output));
        var shopping = (ShoppingList) output.getContents().getFirst();
        List<Double> prices = shopping.getAisles().stream().flatMap(aisle -> aisle.getItems().stream())
                .map(Item::getPrice).toList();
        double total = prices.stream().filter(java.util.Objects::nonNull).mapToDouble(Double::doubleValue).sum();
        var meals = new ArrayList<MealStatus>();
        for (var meal : schedule.getMeals()) {
            meals.add(new MealStatus(meal, meal.getRecipe() == null ? List.of() : missing(meal.getRecipe())));
        }
        boolean complete = prices.stream().noneMatch(java.util.Objects::isNull)
                && meals.stream().allMatch(meal -> meal.meal().getRecipe() != null && meal.missing().isEmpty());
        double budget = settings.getWeeklyBudget();
        return new Assessment(shopping, total, budget, List.copyOf(meals), complete);
    }

    private BasicModelExtent execute(String name, ExecutionContextImpl context, BasicModelExtent... inputs) {
        var executor = executor(name);
        try {
            var output = new BasicModelExtent();
            var models = java.util.Arrays.copyOf(inputs, inputs.length + 1);
            models[inputs.length] = output;
            check(executor.execute(context, models));
            return output;
        } finally {
            executor.cleanup();
        }
    }

    private TransformationExecutor executor(String name) {
        var executor = new TransformationExecutor(
                uri("../meal-planner-transformations/transforms/" + name + ".qvto"),
                resources.getPackageRegistry());
        check(executor.loadTransformation());
        return executor;
    }

    private URI uri(String path) {
        return URI.createFileURI(project.resolve(path).normalize().toString());
    }

    private void save(Resource resource, org.eclipse.emf.ecore.EObject root) throws IOException {
        var previous = List.copyOf(resource.getContents());
        resource.getContents().clear();
        resource.getContents().add(root);
        try {
            writeModel(resource, root);
        } catch (IOException | RuntimeException exception) {
            resource.getContents().clear();
            resource.getContents().addAll(previous);
            throw exception;
        }
    }

    void writeModel(Resource resource, org.eclipse.emf.ecore.EObject root) throws IOException {
        // every model file is written here, so a broken OCL rule always stops the save
        OclCheck.check(root);
        // keep the local metamodel link for eclipse editors and qvto launches
        var bytes = new ByteArrayOutputStream();
        resource.save(bytes, SAVE_OPTIONS);
        Path output = Path.of(resource.getURI().toFileString());
        Files.createDirectories(output.getParent());
        String metamodel = output.getParent().relativize(project.resolve("models")
                .resolve(METAMODELS.get(root.eClass().getEPackage().getNsURI()))).toString().replace('\\', '/');
        Path temporary = Files.createTempFile(output.getParent(), ".plan-", ".tmp");
        try {
            var parser = DocumentBuilderFactory.newNSInstance();
            parser.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            var document = parser.newDocumentBuilder().parse(new ByteArrayInputStream(bytes.toByteArray()));
            var element = document.getDocumentElement();
            element.setAttributeNS(XMLConstants.XMLNS_ATTRIBUTE_NS_URI, "xmlns:xsi",
                    XMLConstants.W3C_XML_SCHEMA_INSTANCE_NS_URI);
            element.setAttributeNS(XMLConstants.W3C_XML_SCHEMA_INSTANCE_NS_URI, "xsi:schemaLocation",
                    root.eClass().getEPackage().getNsURI() + " " + metamodel);
            var writer = TransformerFactory.newInstance().newTransformer();
            writer.transform(new DOMSource(document), new StreamResult(temporary.toFile()));
            Files.move(temporary, output, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (ParserConfigurationException | SAXException | TransformerException exception) {
            throw new IOException("Could not save " + output.getFileName(), exception);
        } finally {
            Files.deleteIfExists(temporary);
        }
    }

    private static void check(Diagnostic diagnostic) {
        if (diagnostic.getSeverity() >= Diagnostic.ERROR) {
            throw new IllegalStateException(diagnostic.toString(), diagnostic.getException());
        }
    }
}
