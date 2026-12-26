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
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Pattern;

// Serves the calendar, the page of each week and the catalog editors.
final class PlannerServer {
    // the exported weekly menu links to this local server
    private static final int PORT = 18765;
    private static final Pattern WEEK_PATH = Pattern.compile("/([1-9][0-9]{3})-week-([1-9][0-9]?)(-shopping-list\\.html)?");
    private static final Pattern YEAR_PATH = Pattern.compile("/year-([1-9][0-9]{3})");
    // keep the catalog message readable when many weeks are affected
    private static final int LISTED_WEEKS = 5;

    private final WeeklyPlan original;
    private final Path project;
    // calendars are created when their year is first opened
    private final Map<Integer, YearCalendar> calendars = new TreeMap<>();
    // track model edits separately from updates sent to the browser
    private final long[] modelRevision;
    private final String token = UUID.randomUUID().toString();
    private final String tokenField = "<input type=\"hidden\" name=\"token\" value=\"" + token + "\">";
    private long catalogRevision;
    private String catalogMessage = "";

    private PlannerServer(Path project) throws IOException {
        this.project = project;
        long[] revision = {0};
        modelRevision = revision;
        original = new WeeklyPlan(project, () -> revision[0]++);
        calendar(YearCalendar.currentYear());
    }

    private YearCalendar calendar(int year) throws IOException {
        var calendar = calendars.get(year);
        if (calendar == null) {
            calendar = new YearCalendar(project, original, year, tokenField);
            calendars.put(year, calendar);
        }
        return calendar;
    }

    static void start() throws IOException {
        var planner = new PlannerServer(Path.of("").toAbsolutePath());
        HttpServer server;
        try {
            server = HttpServer.create(new InetSocketAddress("127.0.0.1", PORT), 0);
        } catch (java.net.BindException exception) {
            throw new IOException("User Choices could not start on port " + PORT
                    + ". Stop any existing User Choices launch and try again.", exception);
        }
        String host = "127.0.0.1:" + server.getAddress().getPort();
        server.createContext("/", exchange -> planner.handle(exchange, host));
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
            if (!host.equals(exchange.getRequestHeaders().getFirst("Host"))) {
                exchange.sendResponseHeaders(404, -1);
                return;
            }
            String path = exchange.getRequestURI().getPath();
            var weekPath = WEEK_PATH.matcher(path);
            var yearPath = YEAR_PATH.matcher(path);
            int week = weekPath.matches() ? Integer.parseInt(weekPath.group(2)) : 0;
            int year = week > 0 ? Integer.parseInt(weekPath.group(1))
                    : yearPath.matches() ? Integer.parseInt(yearPath.group(1)) : YearCalendar.currentYear();
            var calendar = calendar(year);
            boolean calendarPage = "/".equals(path) || yearPath.matches();
            boolean weekPage = week > 0 && calendar.hasWeek(week);
            boolean shopping = weekPage && weekPath.group(3) != null;
            boolean catalog = "/recipe-book".equals(path) || "/supermarket".equals(path);
            switch (exchange.getRequestMethod()) {
                case "GET" -> {
                    if ("/platform.css".equals(path)) {
                        send(exchange, "text/css", "no-cache", Files.readAllBytes(Path.of("generated", "platform.css")));
                    } else if ("/model-revision".equals(path)) {
                        sendHtml(exchange, Long.toString(catalogRevision));
                    } else if (calendarPage || weekPage || catalog) {
                        showPage(exchange, path, calendar, calendarPage, week, shopping);
                    } else {
                        exchange.sendResponseHeaders(404, -1);
                    }
                }
                case "POST" -> {
                    if (!catalog && (!weekPage || shopping)) {
                        exchange.sendResponseHeaders(404, -1);
                        return;
                    }
                    var form = readForm(exchange);
                    if (form == null) {
                        return;
                    }
                    if (catalog) {
                        redirect(exchange, submitCatalog(path, form));
                        return;
                    }
                    calendar.page(week).update(form);
                    try {
                        calendar.saved(week);
                    } catch (IOException | RuntimeException exception) {
                        exception.printStackTrace();
                        calendar.page(week).warn("The week was saved, but the calendar could not be updated. "
                                + "See the Eclipse Console for details.");
                    }
                    redirect(exchange, path);
                }
                default -> exchange.sendResponseHeaders(405, -1);
            }
        } catch (IOException | RuntimeException exception) {
            exception.printStackTrace();
            throw exception;
        }
    }

    private void showPage(HttpExchange exchange, String path, YearCalendar calendar, boolean calendarPage,
            int week, boolean shopping) throws IOException {
        String html;
        try {
            if (calendarPage) {
                html = calendar.html();
            } else if (shopping) {
                html = calendar.page(week).shoppingListPage();
                if (html == null) {
                    redirect(exchange, path.replace("-shopping-list.html", ""));
                    return;
                }
                calendar.saved(week);
            } else if (week > 0) {
                html = calendar.page(week).page(catalogRevision);
            } else {
                var editor = new CatalogEditor(original, tokenField, path);
                html = editor.page(catalogMessage, editor.recipeToEdit(exchange.getRequestURI().getQuery()));
            }
        } catch (IOException | RuntimeException exception) {
            exception.printStackTrace();
            exchange.sendResponseHeaders(500, -1);
            return;
        }
        sendHtml(exchange, html);
    }

    // read a form and check its token, or answer with an error and return null
    private Map<String, List<String>> readForm(HttpExchange exchange) throws IOException {
        byte[] body = exchange.getRequestBody().readNBytes(65537);
        if (body.length > 65536) {
            exchange.sendResponseHeaders(413, -1);
            return null;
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
            return null;
        }
        if (!token.equals(UserChoices.value(form, "token"))) {
            exchange.sendResponseHeaders(403, -1);
            return null;
        }
        return form;
    }

    private String submitCatalog(String path, Map<String, List<String>> form) {
        var editor = new CatalogEditor(original, tokenField, path);
        boolean saved = updateCatalog(editor, form);
        String index = UserChoices.value(form, "recipeIndex");
        return !editor.supermarket() && index.matches("[0-9]{1,9}")
                ? (saved ? path : path + "?edit=" + index) + "#recipe-form" : path;
    }

    // recheck every planned week after a catalog edit
    private boolean updateCatalog(CatalogEditor editor, Map<String, List<String>> form) {
        try {
            var weeks = new LinkedHashMap<String, UserChoices>();
            for (int year : YearCalendar.savedYears(project)) {
                calendar(year).planned().forEach((number, week) -> weeks.put("Week " + number + " of " + year, week));
            }
            var totals = new LinkedHashMap<String, Double>();
            weeks.forEach((name, week) -> totals.put(name, week.pricedTotal()));
            long previousRevision = modelRevision[0];
            editor.submit(form);
            catalogMessage = "Saved.";
            if (modelRevision[0] != previousRevision) {
                catalogRevision++;
                String updated = editor.supermarket() ? "Supermarket updated." : "Recipe book updated.";
                var summary = new StringBuilder("Saved. ").append(updated);
                int affected = 0;
                for (var entry : weeks.entrySet()) {
                    String change = entry.getValue().recheck(updated, totals.get(entry.getKey()));
                    if (!change.isEmpty() && ++affected <= LISTED_WEEKS) {
                        summary.append(" ").append(entry.getKey()).append(":").append(change);
                    }
                }
                if (affected > LISTED_WEEKS) {
                    summary.append(" Other affected weeks: ").append(affected - LISTED_WEEKS).append(".");
                }
                catalogMessage = summary.toString();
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

    private static void redirect(HttpExchange exchange, String destination) throws IOException {
        exchange.getResponseHeaders().set("Location", destination);
        exchange.sendResponseHeaders(303, -1);
    }

    private static void sendHtml(HttpExchange exchange, String html) throws IOException {
        send(exchange, "text/html", "no-store", html.getBytes(StandardCharsets.UTF_8));
    }

    private static void send(HttpExchange exchange, String type, String cache, byte[] body) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", type + "; charset=UTF-8");
        exchange.getResponseHeaders().set("Cache-Control", cache);
        exchange.sendResponseHeaders(200, body.length);
        exchange.getResponseBody().write(body);
    }

    private static String decode(String value) {
        return URLDecoder.decode(value, StandardCharsets.UTF_8);
    }
}
