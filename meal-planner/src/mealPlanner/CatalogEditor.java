package mealPlanner;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.eclipse.emf.ecore.change.util.ChangeRecorder;
import recipebook.Recipe;
import recipebook.RecipebookFactory;
import recipebook.Suitability;
import supermarket.SupermarketFactory;

final class CatalogEditor {
    private final WeeklyPlan plan;
    private final String tokenField;
    private final String path;

    CatalogEditor(WeeklyPlan plan, String tokenField, String path) {
        this.plan = plan;
        this.tokenField = tokenField;
        this.path = path;
    }

    boolean supermarket() {
        return "/supermarket".equals(path);
    }

    // apply the form action and save it, or undo the edit if it breaks an OCL rule
    void submit(Map<String, List<String>> form) throws IOException {
        var recorder = new ChangeRecorder(List.of(plan.store(), plan.recipeBook()));
        try {
            apply(form);
        } catch (IOException | RuntimeException exception) {
            recorder.endRecording().apply();
            throw exception;
        } finally {
            recorder.dispose();
        }
    }

    private void apply(Map<String, List<String>> form) throws IOException {
        if (supermarket()) {
        	if ("import".equals(value(form, "action"))) { CsvImportAndListener.run(plan, required(form, "csv")); } else if ("aisle".equals(value(form, "action"))) {
                String name = required(form, "name");
                if (plan.store().getAisles().stream().anyMatch(name::equalsIgnoreCase)) {
                    throw new IllegalArgumentException("That aisle already exists.");
                }
                plan.store().getAisles().add(name);
            } else {
                product(form);
            }
        } else if ("ingredient".equals(value(form, "action"))) {
            plan.recipeBook().getIngredients().add(newIngredient(required(form, "name"), required(form, "category")));
        } else {
            recipe(form);
        }
        plan.saveCatalog(supermarket());
    }

    private void product(Map<String, List<String>> form) throws IOException {
        String index = value(form, "product");
        double price = number(form, "price", false);
        boolean available = form.containsKey("available");
        if (index.isEmpty()) {
            var product = SupermarketFactory.eINSTANCE.createProduct();
            product.setName(required(form, "name"));
            product.setUnit(required(form, "unit"));
            product.setPackageQuantity(number(form, "quantity", true));
            product.setPrice(price);
            product.setAvailable(available);
            String selection = value(form, "ingredient");
            boolean newIngredient = "new".equals(selection);
            if (newIngredient) {
                var ingredient = newIngredient(required(form, "ingredientName"), required(form, "category"));
                plan.recipeBook().getIngredients().add(ingredient);
                product.setIngredient(ingredient);
            } else {
                product.setIngredient(at(plan.ingredients(), selection));
            }
            plan.store().getProducts().add(product);
            if (newIngredient) {
                // check the store first so a rejected product leaves no ingredient in the recipe book file
                OclCheck.check(plan.store());
                plan.saveCatalog(false);
            }
        } else {
            var product = at(plan.store().getProducts(), index);
            product.setPrice(price);
            product.setAvailable(available);
        }
    }

    private recipebook.Ingredient newIngredient(String name, String category) {
        if (!plan.store().getAisles().contains(category)) {
            throw new IllegalArgumentException("Choose an existing supermarket aisle.");
        }
        if (plan.ingredients().stream().anyMatch(existing -> name.equalsIgnoreCase(existing.getName()))) {
            throw new IllegalArgumentException("That ingredient already exists. Select it from the ingredient list.");
        }
        var ingredient = RecipebookFactory.eINSTANCE.createIngredient();
        ingredient.setName(name);
        ingredient.setCategory(category);
        return ingredient;
    }

    // validate the recipe before creating or updating it
    private void recipe(Map<String, List<String>> form) {
        var factory = RecipebookFactory.eINSTANCE;
        var recipe = factory.createRecipe();
        recipe.setName(required(form, "name"));
        recipe.setInstructions(required(form, "instructions"));
        recipe.setServings(Integer.parseInt(required(form, "servings")));
        recipe.setTimeToCook(Integer.parseInt(required(form, "minutes")));
        if (recipe.getServings() < 1 || recipe.getTimeToCook() < 0) {
            throw new IllegalArgumentException("Enter at least one serving and a nonnegative cooking time.");
        }
        recipe.setVegetarian(form.containsKey("vegetarian"));
        if (!value(form, "kcal").isBlank()) {
            recipe.setKcal(number(form, "kcal", false));
        }
        recipe.setBreakfastSuitability(suitability(form, "Breakfast"));
        recipe.setLunchSuitability(suitability(form, "Lunch"));
        recipe.setDinnerSuitability(suitability(form, "Dinner"));
        var ingredients = form.getOrDefault("ingredient", List.of());
        var quantities = form.getOrDefault("quantity", List.of());
        var units = form.getOrDefault("unit", List.of());
        if (ingredients.size() != quantities.size() || ingredients.size() != units.size()) {
            throw new IllegalArgumentException("Complete each ingredient row.");
        }
        for (int i = 0; i < ingredients.size(); i++) {
            var entry = factory.createRecipeIngredient();
            entry.setIngredient(at(plan.ingredients(), ingredients.get(i)));
            entry.setQuantity(positive(quantities.get(i)));
            if (units.get(i).isBlank()) throw new IllegalArgumentException("Enter a unit for each ingredient.");
            entry.setUnit(units.get(i).strip());
            recipe.getIngredients().add(entry);
        }
        if (recipe.getIngredients().isEmpty()) throw new IllegalArgumentException("Add at least one ingredient.");
        String index = value(form, "recipeIndex");
        if (index.isEmpty()) {
            plan.recipeBook().getRecipes().add(recipe);
            return;
        }
        var existing = at(plan.recipeBook().getRecipes(), index);
        existing.setName(recipe.getName());
        existing.setInstructions(recipe.getInstructions());
        existing.setServings(recipe.getServings());
        existing.setTimeToCook(recipe.getTimeToCook());
        existing.setKcal(recipe.getKcal());
        existing.setVegetarian(recipe.isVegetarian());
        existing.setBreakfastSuitability(recipe.getBreakfastSuitability());
        existing.setLunchSuitability(recipe.getLunchSuitability());
        existing.setDinnerSuitability(recipe.getDinnerSuitability());
        var entries = List.copyOf(recipe.getIngredients());
        existing.getIngredients().clear();
        existing.getIngredients().addAll(entries);
    }

    // pass the current editor contents to acceleo
    String page(String message, Recipe editing) throws IOException {
        var parameters = Map.<String, Object>of("message", html(message),
                "content", supermarket() ? products() : recipes(editing, message));
        if (supermarket()) {
            return GenerateHtml.render("SupermarketToHTML", "renderLiveSupermarket", "supermarket.html", parameters);
        }
        return GenerateHtml.render("RecipeBookToHTML", "renderLiveRecipeBook", "recipe-book.html", parameters);
    }

    private String products() {
        var rows = new StringBuilder("<h2>Products</h2>");
        var products = plan.store().getProducts();
        for (int i = 0; i < products.size(); i++) {
            var product = products.get(i);
            rows.append("""
                    <form method="post" class="product">%s<input type="hidden" name="product" value="%d">
                    <strong>%s <small>(%s, %s %s per pack)</small></strong>
                    <label>Price per pack (kr)<input type="number" name="price" min="0" step="any" required value="%s"></label>
                    <label><input type="checkbox" name="available"%s> In stock</label><button>Save</button></form>
                    """.formatted(tokenField, i, html(product.getName()),
                    html(product.getIngredient() == null ? "" : product.getIngredient().getCategory()), product.getPackageQuantity(),
                    html(product.getUnit()), product.getPrice(), product.isAvailable() ? " checked" : ""));
        }
        var ingredients = plan.ingredients();
        for (int i = 0; i < ingredients.size(); i++) {
            var ingredient = ingredients.get(i);
            if (products.stream().noneMatch(product -> product.getIngredient() == ingredient)) {
                rows.append("""
                        <form method="post" class="product">%s
                        <input type="hidden" name="ingredient" value="%d">
                        <strong>%s <small>(%s, out of stock)</small></strong>
                        <label>Product name <input name="name" value="%s" required></label>
                        <label>Pack quantity <input name="quantity" type="number" min="0" step="any" required></label>
                        <label>Unit <select name="unit"><option>gr</option><option>ml</option><option>pcs</option></select></label>
                        <label>Price per pack (kr) <input name="price" type="number" min="0" step="any" required></label>
                        <label><input name="available" type="checkbox"> In stock</label>
                        <button>Save product</button></form>
                        """.formatted(tokenField, i, html(ingredient.getName()), html(ingredient.getCategory()),
                        html(ingredient.getName())));
            }
        }
        String aisleNames = plan.store().getAisles().stream().map(CatalogEditor::html)
                .collect(java.util.stream.Collectors.joining(", "));
        return """
                <section><h2>Add product</h2><form method="post">%s
                <label>Product name <input name="name" required></label>%s
                <div id="new-ingredient" class="row wide" hidden>
                  <label>Ingredient name <input name="ingredientName" disabled required></label>
                  <label>Aisle <select name="category" disabled required><option value="">Choose an aisle</option>%s</select></label>
                </div>
                <label>Pack quantity <input name="quantity" type="number" min="0" step="any" required></label>
                <label>Unit <select name="unit"><option>gr</option><option>ml</option><option>pcs</option></select></label>
                <label>Price per pack (kr) <input name="price" type="number" min="0" step="any" required></label>
                <label><input name="available" type="checkbox" checked> In stock</label>
                <button>Add product</button></form></section>
                <script>
                const newIngredient = document.querySelector('#new-ingredient');
                const ingredientChoice = newIngredient.closest('form').elements.ingredient;
                function toggleNewIngredient() {
                  const creating = ingredientChoice.value === 'new';
                  newIngredient.hidden = !creating;
                  for (const field of newIngredient.querySelectorAll('input, select')) field.disabled = !creating;
                }
                ingredientChoice.addEventListener('change', toggleNewIngredient);
                toggleNewIngredient();
                </script>
                   
<section><h2>Export CSV</h2><form method="get" action="/supermarket.csv"><button>Export CSV</button></form></section>

<section><h2>Import CSV</h2><form method="post">%s
                
<input type="file" accept=".csv" onchange="this.files[0].text().then(t => this.form.elements.csv.value = t)">
                
<textarea name="csv" rows="6" class="wide" required placeholder="Name,Ingredient,PackQuantity,Unit,Price,Available"></textarea>
                
<button name="action" value="import">Import CSV</button></form></section>
                <section><h2>Aisles</h2><p>%s</p><form method="post">%s
                <label>Name <input name="name" required></label>
                <button name="action" value="aisle">Add aisle</button></form></section>
                <section>%s</section>
                """.formatted(tokenField,
                        ingredientOptions().replace("</select>", "<option value=\"new\">Create new ingredient</option></select>"),
                        aisleOptions(), tokenField, aisleNames, tokenField, rows);
    }

    Recipe recipeToEdit(String query) {
        if (supermarket() || query == null || !query.matches("edit=[0-9]{1,9}")) return null;
        return recipeAt(query.substring(5));
    }

    Recipe recipeAt(String position) {
        if (!position.matches("[0-9]{1,9}")) return null;
        int index = Integer.parseInt(position);
        var recipes = plan.recipeBook().getRecipes();
        return index < recipes.size() ? recipes.get(index) : null;
    }

    // the form shows a saved recipe, an unsaved AI draft or nothing
    private String recipes(Recipe editing, String message) {
        boolean saved = editing != null && plan.recipeBook().getRecipes().contains(editing);
        var list = new StringBuilder("<h2>Recipes</h2><div class=\"recipes\">");
        var recipes = plan.recipeBook().getRecipes();
        for (int i = 0; i < recipes.size(); i++) {
            var recipe = recipes.get(i);
            list.append("""
                    <article class="recipe-card%s"><h3>%s</h3><p>%d min, %d %s%s</p>%s%s</article>
                    """.formatted(recipe == editing ? " is-editing" : "", html(recipe.getName()), recipe.getTimeToCook(), recipe.getServings(),
                            recipe.getServings() == 1 ? "serving" : "servings",
                            recipe.isVegetarian() ? ", Vegetarian" : "",
                            recipe == editing ? "<strong>Editing</strong>" : "<a href=\"?edit=" + i + "#recipe-form\">Edit</a>",
                            recipe == editing ? "" : deleteForm(i, recipe.getName())));
        }
        var rows = new StringBuilder();
        if (editing != null) {
            for (var entry : editing.getIngredients()) {
                rows.append(ingredientRow(plan.ingredients().indexOf(entry.getIngredient()),
                        Double.toString(entry.getQuantity()), entry.getUnit()));
            }
        }
        return list + """
                </div><script>
                for (const form of document.querySelectorAll('.delete-recipe')) {
                  form.addEventListener('submit', event => {
                    if (!confirm('Delete ' + form.dataset.name + '? Planned meals that use it will be left without a recipe. This cannot be undone.')) {
                      event.preventDefault();
                    }
                  });
                }
                </script><section id="recipe-form"><h2>Recipe Wizard</h2>%s<form method="post" action="/recipe-book">%s
                <input type="hidden" name="recipeIndex" value="%s">
                <label>Name <input name="name" required value="%s"></label>
                <label>Servings <input name="servings" type="number" min="1" value="%s" required></label>
                <label>Cooking time (min) <input name="minutes" type="number" min="0" required value="%s"></label>
                <label>Calories per serving <input name="kcal" type="number" min="0" step="any" value="%s"></label>
                <label><input name="vegetarian" type="checkbox"%s> Vegetarian</label>
                <div class="row wide">%s%s%s</div>
                <label class="wide">Instructions <textarea name="instructions" required>%s</textarea></label>
                <div id="ingredient-rows" class="wide">%s</div>
                <button type="button" id="add-ingredient">Add ingredient row</button>
                <button name="action" value="recipe">%s</button>%s</form>
                <template id="ingredient-row">%s</template>
                <script>
                const rows = document.querySelector('#ingredient-rows');
                function addRow() {
                  const row = document.querySelector('#ingredient-row').content.cloneNode(true);
                  rows.append(row);
                }
                rows.addEventListener('click', event => {
                  if (event.target.matches('.remove') && rows.children.length > 1) {
                    event.target.closest('.row').remove();
                  }
                });
                document.querySelector('#add-ingredient').onclick = addRow;
                if (!rows.children.length) addRow();
                </script></section>
                <section><h2>Add ingredient</h2><form method="post">%s
                <label>Name <input name="name" required></label>
                <label>Category <select name="category" required><option value="">Choose a supermarket aisle</option>%s</select></label>
                <button name="action" value="ingredient">Add ingredient</button></form></section>
                """.formatted(saved ? "" : generatorForm(message), tokenField, saved ? recipes.indexOf(editing) : "",
                        editing == null ? "" : html(editing.getName()), editing == null ? "" : editing.getServings(),
                        editing == null ? "" : editing.getTimeToCook(),
                        editing == null || editing.getKcal() == null ? "" : editing.getKcal(),
                        editing != null && editing.isVegetarian() ? " checked" : "",
                        suitabilitySelect("Breakfast", editing == null ? Suitability.SO_SO : editing.getBreakfastSuitability()),
                        suitabilitySelect("Lunch", editing == null ? Suitability.SO_SO : editing.getLunchSuitability()),
                        suitabilitySelect("Dinner", editing == null ? Suitability.SO_SO : editing.getDinnerSuitability()),
                        editing == null ? "" : html(editing.getInstructions()), rows,
                        saved ? "Save changes" : "Add recipe",
                        saved ? "<a href=\"/recipe-book#recipe-form\">Cancel edit</a>" : editing == null ? ""
                                : "<button name=\"action\" value=\"discard\" formnovalidate>Discard draft</button>",
                        ingredientRow(-1, "", "gr"), tokenField, aisleOptions());
    }

    // the name guards against deleting another recipe from an outdated page
    private String deleteForm(int index, String name) {
        return """
                <form method="post" action="/recipe-book" class="delete-recipe" data-name="%s">%s
                <input type="hidden" name="recipe" value="%d"><input type="hidden" name="recipeName" value="%s">
                <button name="action" value="delete" aria-label="Delete %s">Delete</button></form>
                """.formatted(html(name), tokenField, index, html(name), html(name));
    }

    private String generatorForm(String message) {
        return """
                <form method="post" action="/recipe-book" id="generator">%s
                <label class="wide">What would you like? (optional)
                <input name="wish" maxlength="300" size="40" placeholder="Quick vegetarian dinner"></label>
                <button name="action" value="generate">AI recipe generator</button>
                <span id="generator-status" role="status"></span></form>
                <p id="generator-result"><strong>%s</strong></p>
                <script>
                // stay on the page while waiting, so the progress can be shown
                document.querySelector('#generator').addEventListener('submit', async event => {
                  event.preventDefault();
                  const form = event.target;
                  const status = document.querySelector('#generator-status');
                  const data = new URLSearchParams(new FormData(form, event.submitter));
                  event.submitter.disabled = true;
                  status.textContent = 'Starting...';
                  document.querySelector('#generator-result').hidden = true;
                  const timer = setInterval(async () => {
                    try {
                      const text = await (await fetch('/ai-progress', {cache: 'no-store'})).text();
                      if (text) status.textContent = text;
                    } catch {}
                  }, 1000);
                  try {
                    const response = await fetch('/recipe-book', {method: 'POST', body: data});
                    if (!response.ok) throw new Error();
                    history.replaceState(null, '', '/recipe-book#recipe-form');
                    location.reload();
                  } catch {
                    status.textContent = 'The app did not answer. Reload the page and check that it is still running.';
                    event.submitter.disabled = false;
                  } finally {
                    clearInterval(timer);
                  }
                });
                </script>
                """.formatted(tokenField, html(message));
    }

    private String aisleOptions() {
        var options = new StringBuilder();
        for (String aisle : plan.store().getAisles()) {
            String name = html(aisle);
            options.append("<option>").append(name).append("</option>");
        }
        return options.toString();
    }

    private String ingredientRow(int ingredient, String quantity, String unit) {
        return """
                <div class="row">%s
                <label>Quantity <input name="quantity" type="number" min="0" step="any" required value="%s"></label>
                <label>Unit <input name="unit" value="%s" required></label>
                <button type="button" class="remove">Remove row</button></div>
                """.formatted(ingredientOptions(ingredient), html(quantity), html(unit));
    }

    private String ingredientOptions() {
        return ingredientOptions(-1);
    }

    private String ingredientOptions(int selected) {
        var options = new StringBuilder("<label>Ingredient <select name=\"ingredient\" required><option value=\"\">Choose</option>");
        var ingredients = plan.ingredients();
        for (int i = 0; i < ingredients.size(); i++) {
            options.append("<option value=\"").append(i).append("\"").append(i == selected ? " selected" : "")
                    .append(">").append(html(ingredients.get(i).getName())).append("</option>");
        }
        return options.append("</select></label>").toString();
    }

    private static String suitabilitySelect(String meal, Suitability selected) {
        return """
                <label>%s <select name="%s"><option value="1"%s>1, So-so</option>
                <option value="2"%s>2, Very suitable</option>
                <option value="0"%s>0, Unsuitable</option></select></label>
                """.formatted(meal, meal, selected == Suitability.SO_SO ? " selected" : "",
                        selected == Suitability.APPROPRIATE ? " selected" : "",
                        selected == Suitability.INAPPROPRIATE ? " selected" : "");
    }

    private static Suitability suitability(Map<String, List<String>> form, String meal) {
        return switch (value(form, meal)) {
            case "2" -> Suitability.APPROPRIATE;
            case "1" -> Suitability.SO_SO;
            case "0" -> Suitability.INAPPROPRIATE;
            default -> throw new IllegalArgumentException("Choose suitability for " + meal + ".");
        };
    }

    private static <T> T at(List<T> values, String input) {
        int index = Integer.parseInt(input);
        if (index < 0 || index >= values.size()) throw new IllegalArgumentException("Choose an existing entry.");
        return values.get(index);
    }

    private static double positive(String input) {
        return number(Map.of("quantity", List.of(input)), "quantity", true);
    }

    private static double number(Map<String, List<String>> form, String field, boolean positive) {
        double value = Double.parseDouble(required(form, field));
        if (!Double.isFinite(value) || value < 0 || (positive && value == 0)) {
            throw new IllegalArgumentException("Enter a valid " + field + ".");
        }
        return value;
    }

    private static String required(Map<String, List<String>> form, String field) {
        String value = value(form, field).strip();
        if (value.isEmpty()) throw new IllegalArgumentException("Enter " + field + ".");
        return value;
    }

    private static String value(Map<String, List<String>> form, String key) {
        return form.getOrDefault(key, List.of("")).getFirst();
    }

    static String html(String value) {
        return value == null ? "" : value.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;");
    }
}
