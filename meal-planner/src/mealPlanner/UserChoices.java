package mealPlanner;

import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import userPrefrences.UserPrefrences;
import userPrefrences.UserPrefrencesFactory;

public final class UserChoices {
    private static final List<String> DAYS = List.of("Monday", "Tuesday", "Wednesday", "Thursday",
            "Friday", "Saturday", "Sunday");
    private static final List<String> MEALS = List.of("Breakfast", "Lunch", "Dinner");

    private final WeeklyPlan plan;
    private final int year;
    private final String dates;
    private final String tokenField;
    private String catalogNotice = "";

    private final LinkedHashSet<String> permittedFallbacks = new LinkedHashSet<>();
    private final LinkedHashSet<WeeklyPlan.MealSlot> lockedSlots = new LinkedHashSet<>();
    private final LinkedHashSet<WeeklyPlan.MealSlot> selectedSlots = new LinkedHashSet<>();
    private UserPrefrences settings;
    private List<String> pendingFallbacks = List.of();
    private String message = "";
    private boolean editingPlan;

    UserChoices(WeeklyPlan plan, int year, String dates, String tokenField) {
        this.plan = plan;
        this.year = year;
        this.dates = dates;
        this.tokenField = tokenField;
        settings = plan.preferencesSnapshot();
        var savedMeals = plan.schedule().getMeals();
        editingPlan = savedMeals.isEmpty();
        if (savedMeals.isEmpty()) {
            selectDefaultDays(settings.getDaysPerWeek());
        } else {
            savedMeals.forEach(meal -> selectedSlots.add(WeeklyPlan.MealSlot.of(meal)));
        }
    }

    public static void main(String[] args) throws IOException {
        PlannerServer.start();
    }

    WeeklyPlan plan() {
        return plan;
    }

    // apply a submitted form and keep the outcome as the message on the page
    void update(Map<String, List<String>> form) {
        try {
            submit(form);
        } catch (IllegalArgumentException exception) {
            editingPlan = true;
            message = exception.getMessage() == null || exception.getMessage().isBlank()
                    ? "Enter valid numbers for the filters. People must be at least 1."
                    : exception.getMessage();
        } catch (WeeklyPlan.LockedMealException exception) {
            message = exception.getMessage();
        } catch (IOException | IllegalStateException exception) {
            exception.printStackTrace();
            message = "The planner could not update the week. See the Eclipse Console for details.";
        }
    }

    void warn(String text) {
        message = text;
    }

    // what needs attention in this week, or an empty text
    String problems() {
        return planNotice(plan.assessment(settings)).strip();
    }

    void recipeDeleted(String name, int meals) throws IOException {
        catalogNotice = "The recipe " + name + " was deleted. It was used in " + meals
                + (meals == 1 ? " meal" : " meals") + ". Regenerate the plan to choose another.";
        plan.refresh(settings);
    }

    double pricedTotal() {
        return plan.assessment(settings).pricedTotal();
    }

    // recheck this week after a catalog edit and describe what changed
    String recheck(String updated, double previousTotal) throws IOException {
        var assessment = plan.assessment(settings);
        String change = "";
        if (Math.abs(assessment.pricedTotal() - previousTotal) > .000001) {
            change = String.format(java.util.Locale.ROOT, " Total price now became %.2f kr (before it was %.2f kr).",
                    assessment.pricedTotal(), previousTotal);
        }
        catalogNotice = updated + change;
        String summary = change + planNotice(assessment);
        try {
            plan.refresh(settings);
        } catch (OclCheck.Violation violation) {
            summary += " The shopping list was not updated. " + violation.getMessage();
        }
        return summary;
    }

    private static String planNotice(WeeklyPlan.Assessment assessment) {
        var notice = new StringBuilder();
        long empty = assessment.meals().stream().filter(meal -> meal.meal().getRecipe() == null).count();
        if (empty > 0) {
            notice.append(empty == 1 ? " One meal has no recipe." : " " + empty + " meals have no recipe.");
        }
        long affected = assessment.meals().stream().filter(meal -> !meal.missing().isEmpty()).count();
        if (affected == 1) {
            notice.append(" One scheduled meal has unavailable ingredients.");
        } else if (affected > 1) {
            notice.append(" ").append(affected).append(" scheduled meals have unavailable ingredients.");
        }
        if (assessment.overBudget()) {
            notice.append(assessment.complete() ? " The shopping list exceeds your weekly budget by "
                    : " The items with prices alone exceed your weekly budget by ")
                    .append(money(assessment.pricedTotal() - assessment.budget()))
                    .append(". Regenerate the plan to find alternatives.");
        }
        return notice.toString();
    }

    // refresh the model before generating the shopping list, or return null if it breaks a rule
    String shoppingListPage() throws IOException {
        try {
            var assessment = plan.refresh(settings);
            String budgetLabel = assessment.budget() > 0 ? money(assessment.budget()) : "";
            String overBudgetBy = assessment.overBudget()
                    ? money(assessment.pricedTotal() - assessment.budget()) : "";
            return GenerateHtml.renderToGenerated("ShoppingListToHTML", "renderShoppingList", "shopping-list.html",
                    Map.of("list", assessment.shopping(), "budgetLabel", budgetLabel, "overBudgetBy", overBudgetBy))
                    .replace("href=\"weekly-menu.html\"", "href=\"" + YearCalendar.weekPath(year, plan.schedule().getWeek()) + "\"");
        } catch (OclCheck.Violation violation) {
            message = "The shopping list could not be created. " + violation.getMessage();
            return null;
        }
    }

    private static String money(double value) {
        return String.format(java.util.Locale.ROOT, "%.2f kr", value);
    }

    private void submit(Map<String, List<String>> form) throws IOException {
        switch (value(form, "action")) {
            case "reset" -> {
                editingPlan = true;
                var defaults = WeeklyPlan.defaultPreferences();
                plan.savePreferences(defaults);
                settings = defaults;
                selectDefaultDays(5);
                permittedFallbacks.clear();
                lockedSlots.clear();
                pendingFallbacks = List.of();
                message = "Filters, weight-0 permissions and meal locks cleared. Regenerate to update the saved plan.";
                return;
            }
            case "apply" -> {
                var applied = readSettings(form);
                readSlots(form);
                readLocks(form);
                applied.setDaysPerWeek((int) selectedSlots.stream().map(WeeklyPlan.MealSlot::day).distinct().count());
                plan.savePreferences(applied);
                settings = applied;
            }
            case "allow" -> {
                if (pendingFallbacks.isEmpty()) {
                    return;
                }
                permittedFallbacks.addAll(pendingFallbacks);
            }
            case "reroll" -> readLocks(form);
            default -> { return; }
        }

        editingPlan = true;
        pendingFallbacks = List.of();
        plan.reloadStore(Files.readAllBytes(plan.storePath()));
        var result = plan.replan(settings, List.copyOf(permittedFallbacks), lockedSlots, selectedSlots);
        pendingFallbacks = result.unsuitableMealTypes();
        if (result.saved()) {
            message = "Weekly menu updated below.";
        } else if (result.noCandidates()) {
            message = "No recipes match the applied filters and current stock.";
        } else if (!pendingFallbacks.isEmpty()) {
            message = "No suitable recipes are available for " + String.join(", ", pendingFallbacks)
                    + ". Try recipes rated 0 for those meal times?";
        } else {
            message = "No complete plan was found within the weekly budget."
                    + (plan.schedule().getMeals().isEmpty() ? "" : " The last saved plan is shown below.");
        }
    }

    private void selectDefaultDays(int count) {
        selectedSlots.clear();
        for (String day : DAYS.subList(0, count > 0 ? Math.min(count, 7) : 5)) {
            for (String meal : MEALS) {
                selectedSlots.add(new WeeklyPlan.MealSlot(day, meal));
            }
        }
    }

    private void readSlots(Map<String, List<String>> form) {
        var checked = form.getOrDefault("slot", List.of());
        selectedSlots.clear();
        for (String day : DAYS) {
            for (String meal : MEALS) {
                if (checked.contains(day + ":" + meal)) {
                    selectedSlots.add(new WeeklyPlan.MealSlot(day, meal));
                }
            }
        }
    }

    // show short day labels but submit the full day names
    private String mealGrid() {
        var columns = new StringBuilder();
        for (int i = 0; i < DAYS.size(); i++) {
            String day = DAYS.get(i);
            boolean fullDay = MEALS.stream().allMatch(meal -> selectedSlots.contains(new WeeklyPlan.MealSlot(day, meal)));
            columns.append("""
                    <fieldset data-day="%d"><legend><label><input type="checkbox" data-whole-day aria-label="%s"%s> %s</label></legend>
                    """.formatted(i, day, fullDay ? " checked" : "", day.substring(0, 3)));
            for (String meal : MEALS) {
                columns.append("""
                        <label><input type="checkbox" name="slot" value="%s:%s" data-meal="%s"
                        aria-label="%s %s"%s> %s</label>
                        """.formatted(day, meal, meal, day, meal,
                        selectedSlots.contains(new WeeklyPlan.MealSlot(day, meal)) ? " checked" : "", meal));
            }
            columns.append("</fieldset>");
        }
        return columns.toString();
    }

    private void readLocks(Map<String, List<String>> form) {
        var selected = form.getOrDefault("lock", List.of());
        lockedSlots.clear();
        var meals = plan.schedule().getMeals();
        for (int i = 0; i < meals.size(); i++) {
            var meal = meals.get(i);
            if (meal.getRecipe() != null && selected.contains(Integer.toString(i))) {
                lockedSlots.add(WeeklyPlan.MealSlot.of(meal));
            }
        }
    }

    private UserPrefrences readSettings(Map<String, List<String>> form) {
        var next = UserPrefrencesFactory.eINSTANCE.createUserPrefrences();
        next.setNumberOfPeople(Integer.parseInt(value(form, "people")));
        next.setVegetarianOnly(form.containsKey("vegetarianOnly"));
        next.setWeeklyBudget(limit(form, "budget"));
        next.setMaxKcal(limit(form, "kcal"));
        next.setMaxCookingTime((int) limit(form, "minutes"));
        if (/*next.getNumberOfPeople() < 1
                ||*/ next.getMaxCookingTime() != limit(form, "minutes")) {
            throw new IllegalArgumentException();
        }
        var excluded = form.getOrDefault("exclude", List.of());
        var ingredients = plan.ingredients();
        for (int i = 0; i < ingredients.size(); i++) {
            if (excluded.contains(Integer.toString(i))) {
                next.getExcludeIngredients().add(ingredients.get(i));
            }
        }
        return next;
    }

    private static double limit(Map<String, List<String>> form, String name) {
        String input = value(form, name);
        double number = input.isBlank() ? 0 : Double.parseDouble(input);
        if (!Double.isFinite(number) || number < 0) {
            throw new IllegalArgumentException();
        }
        return number;
    }

    static String value(Map<String, List<String>> form, String key) {
        return form.getOrDefault(key, List.of("")).getFirst();
    }

    // build the state and meal details used by the live template
    String page(long catalogRevision) throws IOException {
        var assessment = plan.assessment(settings);
        var exclusions = new StringBuilder();
        var ingredients = plan.ingredients();
        for (int i = 0; i < ingredients.size(); i++) {
            var ingredient = ingredients.get(i);
            exclusions.append("""
                    <label class="ingredient"><input type="checkbox" name="exclude" value="%d"%s> %s</label>
                    """.formatted(i, settings.getExcludeIngredients().contains(ingredient) ? " checked" : "",
                    escape(ingredient.getName())));
        }
        var meals = new StringBuilder();
        var scheduledMeals = plan.schedule().getMeals();
        var mealsByDay = new LinkedHashMap<String, List<Integer>>();
        for (int i = 0; i < scheduledMeals.size(); i++) {
            mealsByDay.computeIfAbsent(scheduledMeals.get(i).getDay(), day -> new ArrayList<>()).add(i);
        }
        for (var day : mealsByDay.entrySet()) {
            meals.append("<section class=\"day-block\"><h3>").append(escape(day.getKey())).append("</h3>");
            var indices = day.getValue();
            for (int i : indices) {
                var meal = scheduledMeals.get(i);
                var recipe = meal.getRecipe();
                var missing = assessment.meals().get(i).missing();
                meals.append("""
                        <article class="meal%s">
                          <div class="slot"><strong>%s</strong></div>
                          <div>
                        """.formatted(recipe == null || !missing.isEmpty() ? " unavailable" : "",
                        escape(meal.getMealType())));
                if (recipe == null) {
                    meals.append("<p>No suitable recipe available</p>");
                } else {
                    meals.append("""
                            <div class="recipe-heading">
                              <h4>%s</h4>
                              <label><input type="checkbox" form="choices" name="lock" value="%d"
                                aria-label="Lock %s %s"%s> Lock</label>
                            </div>
                            <small>%d servings, %d min</small>
                            """.formatted(escape(recipe.getName()), i, escape(meal.getDay()), escape(meal.getMealType()),
                            lockedSlots.contains(WeeklyPlan.MealSlot.of(meal)) ? " checked" : "",
                            meal.getServings(), recipe.getTimeToCook()));
                    if (!missing.isEmpty()) {
                        meals.append("<p><strong>Unavailable. Missing: ").append(escape(String.join(", ", missing)))
                                .append("</strong></p>");
                    }
                    meals.append("<dl aria-label=\"Ingredients\">");
                    double scale = (double) meal.getServings() / Math.max(1, recipe.getServings());
                    var quantity = new java.text.DecimalFormat("0.##");
                    for (var entry : recipe.getIngredients()) {
                        meals.append("<dt>").append(escape(WeeklyPlan.ingredientLabel(entry.getIngredient()))).append("</dt><dd>")
                                .append(quantity.format(entry.getQuantity() * scale)).append(" ")
                                .append(escape(entry.getUnit())).append("</dd>");
                    }
                    meals.append("</dl><p>").append(escape(recipe.getInstructions())).append("</p>");
                }
                meals.append("</div></article>");
            }
            meals.append("</section>");
        }
        return GenerateHtml.render("MealScheduleToHTML", "renderLiveWeeklyMenu", "weekly-menu.html",
                Map.ofEntries(
                    Map.entry("schedule", plan.schedule()),
                    Map.entry("year", Integer.toString(year)),
                    Map.entry("dates", escape(dates)),
                    Map.entry("catalogNotice", escape(catalogNotice)),
                    Map.entry("planNotice", escape(planNotice(assessment).stripLeading())),
                    Map.entry("editorOpen", editingPlan ? " open" : ""),
                    Map.entry("tokenField", tokenField),
                    Map.entry("mealGrid", mealGrid()),
                    Map.entry("people", Integer.toString(Math.max(settings.getNumberOfPeople(), 1))),
                    Map.entry("budget", formatLimit(settings.getWeeklyBudget())),
                    Map.entry("kcal", formatLimit(settings.getMaxKcal())),
                    Map.entry("minutes", settings.getMaxCookingTime() > 0 ? Integer.toString(settings.getMaxCookingTime()) : ""),
                    Map.entry("vegetarianChecked", settings.isVegetarianOnly() ? " checked" : ""),
                    Map.entry("excludedCount", Integer.toString(settings.getExcludeIngredients().size())),
                    Map.entry("exclusions", exclusions.toString()),
                    Map.entry("message", escape(message)),
                    Map.entry("fallbackForm", pendingFallbacks.isEmpty() ? "" :
                            "<form method=\"post\">" + tokenField
                            + "<button name=\"action\" value=\"allow\">Give it a try</button></form>"),
                    Map.entry("meals", meals.toString()),
                    Map.entry("catalogRevision", Long.toString(catalogRevision))));
    }

    private static String formatLimit(Double value) {
        return value != null && value > 0 ? value.toString() : "";
    }

    private static String escape(String text) {
        return text == null ? "" : text.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;");
    }
}
