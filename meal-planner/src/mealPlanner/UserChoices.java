package mealPlanner;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.awt.Desktop;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import userPrefrences.UserPrefrences;
import userPrefrences.UserPrefrencesFactory;

public final class UserChoices {
    // the exported weekly menu links to this local server
    private static final int PORT = 18765;
    private static final List<String> DAYS = List.of("Monday", "Tuesday", "Wednesday", "Thursday",
            "Friday", "Saturday", "Sunday");
    private static final List<String> MEALS = List.of("Breakfast", "Lunch", "Dinner");

    private final WeeklyPlan plan;
    // track model edits separately from updates sent to the browser
    private final long[] modelRevision;
    private long catalogRevision;
    private String catalogMessage = "";
    private String catalogNotice = "";

    private final String token = UUID.randomUUID().toString();
    private final LinkedHashSet<String> permittedFallbacks = new LinkedHashSet<>();
    private final LinkedHashSet<WeeklyPlan.MealSlot> lockedSlots = new LinkedHashSet<>();
    private final LinkedHashSet<WeeklyPlan.MealSlot> selectedSlots = new LinkedHashSet<>();
    private UserPrefrences settings;
    private List<String> pendingFallbacks = List.of();
    private String message = "";
    private boolean editingPlan;

    private UserChoices(WeeklyPlan plan, long[] modelRevision) {
        this.plan = plan;
        this.modelRevision = modelRevision;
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
        long[] revision = {0};
        var choices = new UserChoices(new WeeklyPlan(Path.of("").toAbsolutePath(), () -> revision[0]++), revision);
        HttpServer server;
        try {
            server = HttpServer.create(new InetSocketAddress("127.0.0.1", PORT), 0);
        } catch (java.net.BindException exception) {
            throw new IOException("User Choices could not start on port " + PORT
                    + ". Stop any existing User Choices launch and try again.", exception);
        }
        String host = "127.0.0.1:" + server.getAddress().getPort();
        server.createContext("/", exchange -> choices.handle(exchange, host));
        server.start();
        URI url = URI.create("http://" + host + "/");
        System.out.println("User Choices: " + url);
        if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
            try {
                Desktop.getDesktop().browse(url);
            } catch (IOException exception) {
                System.out.println("Open the URL above in your browser.");
            }
        }
    }

    private void handle(HttpExchange exchange, String host) throws IOException {
        try (exchange) {
            String path = exchange.getRequestURI().getPath();
            if ("/platform.css".equals(path) && "GET".equals(exchange.getRequestMethod())
                    && host.equals(exchange.getRequestHeaders().getFirst("Host"))) {
                byte[] css = Files.readAllBytes(Path.of("generated", "platform.css"));
                exchange.getResponseHeaders().set("Content-Type", "text/css; charset=UTF-8");
                exchange.getResponseHeaders().set("Cache-Control", "no-cache");
                exchange.sendResponseHeaders(200, css.length);
                exchange.getResponseBody().write(css);
                return;
            }
            boolean catalog = "/recipe-book".equals(path) || "/supermarket".equals(path);
            if ("/model-revision".equals(path) && "GET".equals(exchange.getRequestMethod())
                    && host.equals(exchange.getRequestHeaders().getFirst("Host"))) {
                sendHtml(exchange, Long.toString(catalogRevision));
                return;
            }
            var editor = new CatalogEditor(plan, tokenField(), path);
            if (host.equals(exchange.getRequestHeaders().getFirst("Host"))
                    && "/shopping-list.html".equals(exchange.getRequestURI().getPath())
                    && "GET".equals(exchange.getRequestMethod())) {
                showShoppingList(exchange);
                return;
            }
            // export: send all supermarket products as a CSV file download
            if (host.equals(exchange.getRequestHeaders().getFirst("Host"))
                    && "/supermarket.csv".equals(path)
                    && "GET".equals(exchange.getRequestMethod())) {
                byte[] csv = editor.supermarketCsv().getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "text/csv; charset=UTF-8");
                exchange.getResponseHeaders().set("Content-Disposition", "attachment; filename=\"supermarket.csv\"");
                exchange.sendResponseHeaders(200, csv.length);
                exchange.getResponseBody().write(csv);
                return;
            }
            
            // export: send all recipes as a CSV file download
            if (host.equals(exchange.getRequestHeaders().getFirst("Host"))
                    && "/recipe-book.csv".equals(path)
                    && "GET".equals(exchange.getRequestMethod())) {
                byte[] csv = editor.recipesCsv().getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "text/csv; charset=UTF-8");
                exchange.getResponseHeaders().set("Content-Disposition", "attachment; filename=\"recipe-book.csv\"");
                exchange.sendResponseHeaders(200, csv.length);
                exchange.getResponseBody().write(csv);
                return;
            }
            
            if (!host.equals(exchange.getRequestHeaders().getFirst("Host"))
                    || (!"/".equals(path) && !catalog)) {
                exchange.sendResponseHeaders(404, -1);
                return;
            }
            if ("POST".equals(exchange.getRequestMethod())) {
                byte[] body = exchange.getRequestBody().readNBytes(1000001);
                if (body.length > 1000000) {
                    exchange.sendResponseHeaders(413, -1);
                    return;
                }
                Map<String, List<String>> form = new LinkedHashMap<>();
                try {
                    for (String field : new String(body, StandardCharsets.UTF_8).split("&")) {
                        String[] pair = field.split("=", 2);
                        if (pair.length == 2) {
                            form.computeIfAbsent(decode(pair[0]), key -> new ArrayList<>()).add(decode(pair[1]));
                        }
                    }
                } catch (IllegalArgumentException exception) {
                    exchange.sendResponseHeaders(400, -1);
                    return;
                }
                if (!token.equals(value(form, "token"))) {
                    exchange.sendResponseHeaders(403, -1);
                    return;
                }
                if (catalog) {
                    boolean saved = updateCatalog(editor, form);
                    String index = value(form, "recipeIndex");
                    String destination = !editor.supermarket() && index.matches("[0-9]{1,9}")
                            ? (saved ? path : path + "?edit=" + index) + "#recipe-form" : path;
                    exchange.getResponseHeaders().set("Location", destination);
                    exchange.sendResponseHeaders(303, -1);
                    return;
                }
                try {
                    submit(form);
                } catch (IllegalArgumentException exception) {
                    editingPlan = true;
                    message = "Enter valid numbers for the filters. People must be at least 1.";
                } catch (WeeklyPlan.LockedMealException exception) {
                    message = exception.getMessage();
                } catch (IOException | IllegalStateException exception) {
                    exception.printStackTrace();
                    message = "The planner could not update the week. See the Eclipse Console for details.";
                }
                exchange.getResponseHeaders().set("Location", "/");
                exchange.sendResponseHeaders(303, -1);
                return;
            }
            if (!"GET".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(405, -1);
                return;
            }
            String html;
            try {
                html = catalog ? editor.page(catalogMessage, editor.recipeToEdit(exchange.getRequestURI().getQuery())) : page();
            } catch (IOException | RuntimeException exception) {
                exception.printStackTrace();
                exchange.sendResponseHeaders(500, -1);
                return;
            }
            sendHtml(exchange, html);
        }
    }

    // recheck the current plan after a catalog edit
    private boolean updateCatalog(CatalogEditor editor, Map<String, List<String>> form) {
        try {
            double previousTotal = plan.refresh(settings).pricedTotal();
            long previousRevision = modelRevision[0];
            editor.submit(form);
            catalogMessage = "Saved.";
            if (modelRevision[0] != previousRevision) {
                var assessment = plan.refresh(settings);
                var notice = new StringBuilder(editor.supermarket() ? "Supermarket updated." : "Recipe book updated.");
                if (Math.abs(assessment.pricedTotal() - previousTotal) > .000001) {
                    notice.append(String.format(java.util.Locale.ROOT, " Total price now became %.2f kr (before it was %.2f kr).",
                            assessment.pricedTotal(), previousTotal));
                }
                catalogNotice = notice.toString();
                catalogRevision++;
                catalogMessage = "Saved. " + catalogNotice + planNotice(assessment);
            }
            return true;
        } catch (IllegalArgumentException exception) {
            catalogMessage = exception instanceof NumberFormatException ? "Enter valid numbers." : exception.getMessage();
        } catch (IOException | IllegalStateException exception) {
            exception.printStackTrace();
            catalogMessage = "Could not finish saving or refreshing the plan. See the Eclipse Console.";
        }
        return false;
    }

    private static String planNotice(WeeklyPlan.Assessment assessment) {
        var notice = new StringBuilder();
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

    // refresh the model before generating the shopping list
    private void showShoppingList(HttpExchange exchange) throws IOException {
        String html;
        try {
            var assessment = plan.refresh(settings);
            String budgetLabel = assessment.budget() > 0 ? money(assessment.budget()) : "";
            String overBudgetBy = assessment.overBudget()
                    ? money(assessment.pricedTotal() - assessment.budget()) : "";
            html = GenerateHtml.renderToGenerated("ShoppingListToHTML", "renderShoppingList", "shopping-list.html",
                    Map.of("list", assessment.shopping(), "budgetLabel", budgetLabel, "overBudgetBy", overBudgetBy));
        } catch (IOException | RuntimeException exception) {
            exception.printStackTrace();
            exchange.sendResponseHeaders(500, -1);
            return;
        }
        sendHtml(exchange, html.replace("href=\"weekly-menu.html\"", "href=\"/\""));
    }

    private static String money(double value) {
        return String.format(java.util.Locale.ROOT, "%.2f kr", value);
    }

    private static void sendHtml(HttpExchange exchange, String html) throws IOException {
        byte[] body = html.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.getResponseHeaders().set("Cache-Control", "no-store");
        exchange.sendResponseHeaders(200, body.length);
        exchange.getResponseBody().write(body);
    }

    private void submit(Map<String, List<String>> form) throws IOException {
        switch (value(form, "action")) {
            case "reset" -> {
                editingPlan = true;
                var defaults = UserPrefrencesFactory.eINSTANCE.createUserPrefrences();
                defaults.setNumberOfPeople(1);
                defaults.setDaysPerWeek(5);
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
            message = "No complete plan was found within the weekly budget. The last saved plan is shown below.";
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
        if (next.getNumberOfPeople() < 1
                || next.getMaxCookingTime() != limit(form, "minutes")) {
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

    private static String value(Map<String, List<String>> form, String key) {
        return form.getOrDefault(key, List.of("")).getFirst();
    }

    private static String decode(String value) {
        return URLDecoder.decode(value, StandardCharsets.UTF_8);
    }

    // build the state and meal details used by the live template
    private String page() throws IOException {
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
                    Map.entry("catalogNotice", escape(catalogNotice)),
                    Map.entry("planNotice", escape(planNotice(assessment).stripLeading())),
                    Map.entry("editorOpen", editingPlan ? " open" : ""),
                    Map.entry("tokenField", tokenField()),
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
                            "<form method=\"post\">" + tokenField()
                            + "<button name=\"action\" value=\"allow\">Give it a try</button></form>"),
                    Map.entry("meals", meals.toString()),
                    Map.entry("catalogRevision", Long.toString(catalogRevision))));
    }

    private static String formatLimit(Double value) {
        return value != null && value > 0 ? value.toString() : "";
    }

    private String tokenField() {
        return "<input type=\"hidden\" name=\"token\" value=\"" + token + "\">";
    }

    private static String escape(String text) {
        return text == null ? "" : text.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;");
    }
}
