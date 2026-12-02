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
    // The exported weekly menu links to this loopback address.
    private static final int PORT = 18765;
    private static final List<String> DAYS = List.of("Monday", "Tuesday", "Wednesday", "Thursday",
            "Friday", "Saturday", "Sunday");
    private static final List<String> MEALS = List.of("Breakfast", "Lunch", "Dinner");

    private final WeeklyPlan plan;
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
            if (!host.equals(exchange.getRequestHeaders().getFirst("Host"))
                    || (!"/".equals(path) && !catalog)) {
                exchange.sendResponseHeaders(404, -1);
                return;
            }
            if ("POST".equals(exchange.getRequestMethod())) {
                byte[] body = exchange.getRequestBody().readNBytes(65537);
                if (body.length > 65536) {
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
            sendHtml(exchange, catalog ? editor.page(catalogMessage, editor.recipeToEdit(exchange.getRequestURI().getQuery())) : page());
        }
    }

    private boolean updateCatalog(CatalogEditor editor, Map<String, List<String>> form) {
        try {
            double previousTotal = plan.refresh(settings).pricedTotal();
            long previousRevision = modelRevision[0];
            editor.submit(form);
            if (modelRevision[0] != previousRevision) {
                var assessment = plan.refresh(settings);
                long affected = assessment.meals().stream().filter(meal -> !meal.missing().isEmpty()).count();
                var notice = new StringBuilder(editor.supermarket() ? "Supermarket updated." : "Recipe book updated.");
                if (Math.abs(assessment.pricedTotal() - previousTotal) > .000001) {
                    notice.append(String.format(java.util.Locale.ROOT, " Priced items now total %.2f kr (previously %.2f kr).",
                            assessment.pricedTotal(), previousTotal));
                }
                if (affected > 0) {
                    notice.append(" ").append(affected).append(" scheduled meals have unavailable ingredients.");
                }
                if (assessment.overBudget()) {
                    notice.append(" This exceeds your weekly budget. Regenerate the plan to find alternatives.");
                }
                catalogNotice = notice.toString();
                catalogRevision++;
            }
            catalogMessage = "Saved. " + catalogNotice;
            return true;
        } catch (IllegalArgumentException exception) {
            catalogMessage = exception instanceof NumberFormatException ? "Enter valid numbers." : exception.getMessage();
        } catch (IOException | IllegalStateException exception) {
            exception.printStackTrace();
            catalogMessage = "Could not finish saving or refreshing the plan. See the Eclipse Console.";
        }
        return false;
    }

    private void showShoppingList(HttpExchange exchange) throws IOException {
        try {
            plan.refresh(settings);
            GenerateHtml.main(new String[] {"ShoppingListToHTML", "models/shopping-list/GeneratedShoppingList.xmi"});
        } catch (Exception exception) {
            exception.printStackTrace();
            exchange.sendResponseHeaders(500, -1);
            return;
        }
        String html = Files.readString(Path.of("generated", "shopping-list.html"));
        sendHtml(exchange, html.replace("href=\"weekly-menu.html\"", "href=\"/\""));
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
                settings = UserPrefrencesFactory.eINSTANCE.createUserPrefrences();
                selectDefaultDays(5);
                settings.setNumberOfPeople(1);
                permittedFallbacks.clear();
                lockedSlots.clear();
                pendingFallbacks = List.of();
                message = "Filters, weight-0 permissions and meal locks cleared. Regenerate to update the saved plan.";
                return;
            }
            case "apply" -> {
                settings = readSettings(form);
                readSlots(form);
                readLocks(form);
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
            editingPlan = false;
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

    private String mealGrid() {
        var columns = new StringBuilder();
        for (int i = 0; i < DAYS.size(); i++) {
            String day = DAYS.get(i);
            boolean fullDay = MEALS.stream().allMatch(meal -> selectedSlots.contains(new WeeklyPlan.MealSlot(day, meal)));
            columns.append("""
                    <fieldset data-day="%d"><legend><label><input type="checkbox" data-whole-day%s> %s</label></legend>
                    """.formatted(i, fullDay ? " checked" : "", day));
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

    private String page() {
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
                var missing = recipe == null ? List.<String>of() : plan.missing(recipe);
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
                            <small>%d servings · %d min</small>
                            <dl aria-label="Ingredients">
                            """.formatted(escape(recipe.getName()), i, escape(meal.getDay()), escape(meal.getMealType()),
                            lockedSlots.contains(WeeklyPlan.MealSlot.of(meal)) ? " checked" : "",
                            meal.getServings(), recipe.getTimeToCook()));
                    if (!missing.isEmpty()) {
                        meals.append("<p><strong>Unavailable · Missing: ").append(escape(String.join(", ", missing)))
                                .append("</strong></p>");
                    }
                    double scale = (double) meal.getServings() / Math.max(1, recipe.getServings());
                    var quantity = new java.text.DecimalFormat("0.##");
                    for (var entry : recipe.getIngredients()) {
                        meals.append("<dt>").append(escape(entry.getIngredient().getName())).append("</dt><dd>")
                                .append(quantity.format(entry.getQuantity() * scale)).append(" ")
                                .append(escape(entry.getUnit())).append("</dd>");
                    }
                    meals.append("</dl><p>").append(escape(recipe.getInstructions())).append("</p>");
                }
                meals.append("</div></article>");
            }
            meals.append("</section>");
        }
        return """
                <!doctype html>
                <html lang="en"><meta charset="utf-8"><meta name="viewport" content="width=device-width, initial-scale=1">
                <title>Weekly Menu · Shopping Playground</title>
                <link rel="stylesheet" href="/platform.css">
                <style>
                section { background: var(--surface); border: 1px solid var(--line); padding: 1.25rem; margin-block: 1rem }
                .meal-heading, .presets { display: flex; align-items: center; gap: .75rem; flex-wrap: wrap }
                .meal-heading { justify-content: space-between; border-bottom: 2px solid var(--ink) }
                .meal-heading h2 { margin: 0 0 .4rem }
                .presets { margin: .85rem 0 }
                .presets button { background: white; color: var(--accent); padding: .25rem .55rem }
                .presets button[aria-pressed=true] { background: var(--accent); color: white }
                .meal-help { color: var(--muted); font-size: .9rem; margin: 0 0 .65rem }
                .meal-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(6.7rem, 1fr)); gap: .5rem; margin-bottom: 1.25rem }
                .meal-grid fieldset { min-width: 0; margin: 0; padding: .35rem; border: 1px solid var(--line) }
                .meal-grid legend { color: var(--accent); font-weight: 650 }
                .meal-grid label { display: block; cursor: pointer }
                .fields { display: grid; grid-template-columns: repeat(auto-fit, minmax(9rem, 1fr)); gap: .75rem }
                label input[type=number] { display: block; width: 100%%;  }
                details { margin-block: 1rem }
                summary { cursor: pointer }
                .plan-editor { margin: 0 }
                .plan-editor > summary { color: var(--accent); font-weight: 650 }
                .plan-editor[open] > summary { margin-bottom: 1rem }
                .ingredient { display: inline-block; margin: .25rem .75rem .25rem 0 }
                .actions { display: flex; gap: .5rem; flex-wrap: wrap }
                button[name=action][value=reset] { background: transparent; color: var(--accent) }
                .recipe-heading { display: flex; justify-content: space-between; align-items: baseline; flex-wrap: wrap; gap: .75rem }
                a, .slot { color: var(--accent) }
                .menu { margin-top: 2rem }
                .day-block { background: transparent; border: 0; padding: 0; margin: 1.8rem 0 }
                .day-block > h3 { font-size: 1.7rem; margin: 0; padding-bottom: .45rem;
                    border-bottom: 2px solid var(--ink) }
                .meal { display: grid; grid-template-columns: minmax(7rem, 1fr) 4fr; gap: 1.2rem;
                    border-bottom: 1px solid var(--line); padding: 1.3rem 0 }
                .day-block > .meal:last-child { border-bottom: 0; }
                small { display: block; color: var(--muted) }
                .recipe-heading h4 { font-size: 1.35rem; margin: 0 0 .25rem }
                .recipe-heading label { cursor: pointer }
                dl { display: grid; grid-template-columns: 1fr auto; margin: .75rem 0 }
                dt, dd { margin: 0; padding: .2rem .4rem; border-bottom: 1px solid var(--line) }
                dd { text-align: right; font-variant-numeric: tabular-nums }
                .unavailable { background: #e9e5e0; color: var(--muted) }
                @media (max-width: 520px) { .meal { grid-template-columns: 1fr; gap: .5rem } }
                </style>
                <body><main>
                <header class="page-header"><h1>Weekly menu</h1><p>Week %d · <a href="/shopping-list.html">Shopping list</a></p></header>
                <p id="catalog-notice" role="status">%s</p>
                <section aria-label="Meal preferences">
                  <details class="plan-editor"%s>
                  <summary>Edit plan</summary>
                  <form method="post" id="choices">
                    %s
                    <div class="meal-heading">
                      <h2>Meals to plan</h2>
                      <label><input type="checkbox" id="select-all"> Select all</label>
                    </div>
                    <div class="presets">
                      <button type="button" data-preset="weekdays" aria-pressed="false">Weekdays</button>
                      <button type="button" data-preset="weekends" aria-pressed="false">Weekends</button>
                      <label><input type="checkbox" data-meal-toggle="Breakfast"> Breakfasts</label>
                      <label><input type="checkbox" data-meal-toggle="Lunch"> Lunches</label>
                      <label><input type="checkbox" data-meal-toggle="Dinner"> Dinners</label>
                      <span id="meal-count" role="status"></span>
                    </div>
                    <p class="meal-help">Meal shortcuts apply to days with meals selected, or all seven days if none are selected.</p>
                    <div class="meal-grid">%s</div>
                    <h2>Other filters</h2>
                    <div class="fields">
                      <label>People <input type="number" name="people" min="1" required value="%d"></label>
                      <label>Weekly budget (kr) <input type="number" name="budget" min="0" step="any" value="%s"></label>
                      <label>Max calories <input type="number" name="kcal" min="0" step="any" value="%s"></label>
                      <label>Max cooking time (min) <input type="number" name="minutes" min="0" value="%s"></label>
                    </div>
                    <p><label><input type="checkbox" name="vegetarianOnly"%s> Vegetarian only</label></p>
                    <p>Leave a limit blank to clear it.</p>
                    <details><summary>Excluded ingredients (%d)</summary>%s</details>
                    <button name="action" value="apply">Apply filters and plan</button>
                    <hr>
                    <div class="actions">
                    <button name="action" value="reroll" formnovalidate>Regenerate plan</button>
                    <button name="action" value="reset" formnovalidate>Reset all filters</button>
                    </div>
                  </form>
                  <p>Weight-0 permission: %s</p>
                  <p role="status">%s</p>
                  %s
                  </details>
                </section>
                <div class="menu" id="meal-plan">
                  <h2>Meal plan</h2>
                  <p>Tick Lock beside any recipe you want to keep when you regenerate the plan.</p>
                  %s
                </div>
                </main>
                <script>
                const modelRevision = %d;
                setInterval(async () => {
                  try {
                    const response = await fetch('/model-revision', {cache: 'no-store'});
                    if (response.ok && Number(await response.text()) !== modelRevision) {
                      const notice = document.querySelector('#catalog-notice');
                      if (!notice.querySelector('a')) {
                        const link = document.createElement('a');
                        link.href = '/';
                        link.textContent = 'Refresh menu';
                        notice.replaceChildren('Recipe book or supermarket changed. ', link);
                      }
                    }
                  } catch {}
                }, 2000);
                const days = [...document.querySelectorAll('[data-day]')];
                const slots = [...document.querySelectorAll('[name=slot]')];
                const all = document.querySelector('#select-all');
                const toggles = [...document.querySelectorAll('[data-meal-toggle]')];
                const daySlots = day => [...day.querySelectorAll('[name=slot]')];
                const activeDays = () => days.filter(day => daySlots(day).some(slot => slot.checked));
                const presets = [...document.querySelectorAll('[data-preset]')];
                const presetDays = preset => days.filter(day =>
                  (Number(day.dataset.day) < 5) === (preset.dataset.preset === 'weekdays'));
                function sync() {
                  for (const preset of presets) {
                    const selected = presetDays(preset).every(day => daySlots(day).some(slot => slot.checked));
                    preset.setAttribute('aria-pressed', String(selected));
                  }
                  for (const day of days) {
                    day.querySelector('[data-whole-day]').checked = daySlots(day).every(slot => slot.checked);
                  }
                  for (const toggle of toggles) {
                    const matching = activeDays().flatMap(daySlots).filter(slot => slot.dataset.meal === toggle.dataset.mealToggle);
                    toggle.checked = matching.length > 0 && matching.every(slot => slot.checked);
                  }
                  const count = slots.filter(slot => slot.checked).length;
                  all.checked = count === slots.length;
                  document.querySelector('#meal-count').textContent = count + (count === 1 ? ' meal selected' : ' meals selected');
                }
                for (const day of days) {
                  day.querySelector('[data-whole-day]').addEventListener('change', event => {
                    for (const slot of daySlots(day)) slot.checked = event.target.checked;
                    sync();
                  });
                }
                for (const slot of slots) slot.addEventListener('change', sync);
                all.addEventListener('change', () => {
                  for (const slot of slots) slot.checked = all.checked;
                  sync();
                });
                for (const preset of presets) {
                  preset.addEventListener('click', () => {
                    const mealTypes = new Set(slots.filter(slot => slot.checked).map(slot => slot.dataset.meal));
                    const enable = preset.getAttribute('aria-pressed') !== 'true';
                    for (const day of presetDays(preset)) {
                      for (const slot of daySlots(day)) {
                        slot.checked = enable && (mealTypes.size === 0 || mealTypes.has(slot.dataset.meal));
                      }
                    }
                    sync();
                  });
                }
                for (const toggle of toggles) {
                  toggle.addEventListener('change', () => {
                    const active = activeDays();
                    for (const day of active.length ? active : days) {
                      for (const slot of daySlots(day)) {
                        if (slot.dataset.meal === toggle.dataset.mealToggle) slot.checked = toggle.checked;
                      }
                    }
                    sync();
                  });
                }
                sync();
                </script></body></html>
                """.formatted(plan.schedule().getWeek(), escape(catalogNotice), editingPlan ? " open" : "", tokenField(), mealGrid(),
                Math.max(settings.getNumberOfPeople(), 1), formatLimit(settings.getWeeklyBudget()),
                formatLimit(settings.getMaxKcal()), settings.getMaxCookingTime() > 0 ? settings.getMaxCookingTime() : "",
                settings.isVegetarianOnly() ? " checked" : "", settings.getExcludeIngredients().size(), exclusions,
                permittedFallbacks.isEmpty() ? "None" : escape(String.join(", ", permittedFallbacks)),
                escape(message), pendingFallbacks.isEmpty() ? "" :
                        "<form method=\"post\">" + tokenField()
                        + "<button name=\"action\" value=\"allow\">Give it a try</button></form>", meals, catalogRevision);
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
