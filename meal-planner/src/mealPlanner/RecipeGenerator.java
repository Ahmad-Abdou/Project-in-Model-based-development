package mealPlanner;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import recipebook.Recipe;
import recipebook.RecipebookFactory;
import recipebook.Suitability;
import supermarket.Product;

// Models to text (RecipePrompt.mtl), text to Gemini, and the reply back to a Recipe model.
final class RecipeGenerator {
    private static final Path SAMPLE = Path.of("models/recipe-book/sample-ai-recipe.json");
    private static final String ENDPOINT = System.getProperty("gemini.endpoint",
            "https://generativelanguage.googleapis.com/v1beta/models/");
    private static final int MAX_WISH = 300;
    // fast model first; the others are tried when it is busy or slow
    private static final List<String> MODELS = List.of("gemini-3.5-flash-lite", "gemini-3.6-flash", "gemini-3.8-flash");
    private static final Duration PATIENCE = Duration.ofSeconds(Integer.getInteger("gemini.timeout", 25));

    // a draft that is not part of the recipe book yet
    record Draft(Recipe recipe, String message) {}

    private final WeeklyPlan plan;
    // read by the page while a request is running
    private volatile String step = "";
    private volatile long stepStart;
    private final HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

    RecipeGenerator(WeeklyPlan plan) {
        this.plan = plan;
    }

    String progress() {
        String current = step;
        return current.isEmpty() ? "" : current + " (" + (System.nanoTime() - stepStart) / 1_000_000_000 + " s)";
    }

    private void report(String text) {
        stepStart = System.nanoTime();
        step = text;
        System.out.println("AI recipe generator: " + text);
    }

    Draft generate(String wish) throws IOException {
        try {
            return create(wish);
        } finally {
            step = "";
        }
    }

    private Draft create(String wish) throws IOException {
        if (stock().isEmpty()) {
            throw new IllegalArgumentException("No ingredients are in stock, so no recipe can be generated.");
        }
        String problem;
        try {
            return new Draft(ask(wish), "AI draft, not saved yet. Check the values, especially Calories and Vegetarian,"
                    + " then press Add recipe.");
        } catch (IOException | IllegalArgumentException exception) {
            problem = exception.getMessage();
            System.err.println("AI recipe generator: " + exception);
        }
        // the sample goes through the same text to model step
        try {
            return new Draft(toRecipe(Files.readString(SAMPLE)),
                    "This is a saved sample recipe, not an AI result. " + problem);
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException(problem + " The sample recipe cannot be used either. "
                    + exception.getMessage());
        }
    }

    // give the model one chance to correct a reply that breaks the rules
    private Recipe ask(String wish) throws IOException {
        report("Turning the models into a prompt");
        // the exact prompt can be read in generated/recipe-prompt.txt
        String shortWish = wish.strip().replaceAll("[\\s\"]+", " ");
        String prompt = GenerateHtml.renderToGenerated("RecipePrompt", "renderPrompt", "recipe-prompt.txt",
                Map.of("book", plan.recipeBook(), "store", plan.store(),
                        "wish", shortWish.substring(0, Math.min(shortWish.length(), MAX_WISH))));
        String key = System.getenv("GEMINI_API_KEY");
        if (key == null || key.isBlank()) {
            throw new IOException("The environment variable GEMINI_API_KEY is not set.");
        }
        String reply = send(prompt, key.strip());
        try {
            return toRecipe(reply);
        } catch (IllegalArgumentException exception) {
            report("Reply rejected, asking for a correction. " + exception.getMessage());
            return toRecipe(send(prompt + "\n\nYour previous reply was:\n" + reply
                    + "\n\nIt was rejected: " + exception.getMessage() + "\nReturn a corrected JSON object.", key.strip()));
        }
    }

    // move on to the next model when one is busy, slow or not available
    private String send(String prompt, String key) throws IOException {
        var models = new LinkedHashSet<String>();
        String preferred = System.getenv("GEMINI_MODEL");
        if (preferred != null && !preferred.isBlank()) {
            models.add(preferred.strip());
        }
        models.addAll(MODELS);
        BusyException busy = null;
        for (String model : models) {
            report("Waiting for " + model);
            try {
                String reply = send(model, prompt, key);
                report(model + " answered after " + (System.nanoTime() - stepStart) / 1_000_000_000 + " s, checking the recipe");
                // the raw reply can be read in generated/recipe-reply.json
                Files.writeString(Path.of("generated", "recipe-reply.json"), reply);
                return reply;
            } catch (BusyException exception) {
                System.out.println("AI recipe generator: " + model + ": " + exception.getMessage());
                busy = exception;
            }
        }
        throw new IOException("None of the Gemini models could answer. Last problem: " + busy.getMessage(), busy);
    }

    private static final class BusyException extends IOException {
        BusyException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    private String send(String model, String prompt, String key) throws IOException {
        String body = Json.write(Map.of(
                "contents", List.of(Map.of("role", "user", "parts", List.of(Map.of("text", prompt)))),
                "generationConfig", Map.of("responseMimeType", "application/json", "responseSchema", schema())));
        HttpResponse<String> response;
        try {
            response = client.send(HttpRequest.newBuilder(URI.create(ENDPOINT + model + ":generateContent"))
                    .timeout(PATIENCE)
                    .header("Content-Type", "application/json")
                    .header("x-goog-api-key", key)
                    .POST(HttpRequest.BodyPublishers.ofString(body)).build(), HttpResponse.BodyHandlers.ofString());
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IOException("The request to Gemini was interrupted.", exception);
        } catch (java.net.http.HttpTimeoutException exception) {
            throw new BusyException("No answer within " + PATIENCE.toSeconds() + " seconds.", exception);
        } catch (java.net.ConnectException exception) {
            throw new IOException("Gemini could not be reached. Check the internet connection.", exception);
        } catch (IOException exception) {
            throw new BusyException("The connection was interrupted (" + exception + ").", exception);
        }
        if (response.statusCode() == 429) {
            throw new BusyException("The Gemini usage limit was reached. Wait a little and try again.", null);
        }
        if (response.statusCode() == 404 || response.statusCode() >= 500) {
            throw new BusyException("Error " + response.statusCode() + ". " + errorText(response.body()), null);
        }
        if (response.statusCode() != 200) {
            throw new IOException("Gemini answered with error " + response.statusCode() + ". " + errorText(response.body()));
        }
        return replyText(Json.parse(response.body()));
    }

    private static String errorText(String body) {
        try {
            return Json.parse(body) instanceof Map<?, ?> root && root.get("error") instanceof Map<?, ?> error
                    && error.get("message") instanceof String message ? message : "";
        } catch (IllegalArgumentException exception) {
            return "";
        }
    }

    // join the answer parts and leave out the reasoning
    private static String replyText(Object response) {
        var text = new StringBuilder();
        if (response instanceof Map<?, ?> root && root.get("candidates") instanceof List<?> candidates
                && !candidates.isEmpty() && candidates.getFirst() instanceof Map<?, ?> candidate
                && candidate.get("content") instanceof Map<?, ?> content
                && content.get("parts") instanceof List<?> parts) {
            for (Object part : parts) {
                if (part instanceof Map<?, ?> entry && entry.get("text") instanceof String piece
                        && !Boolean.TRUE.equals(entry.get("thought"))) {
                    text.append(piece);
                }
            }
        }
        if (text.isEmpty()) {
            throw new IllegalArgumentException("Gemini returned an empty reply.");
        }
        return text.toString();
    }

    private List<Product> stock() {
        return plan.store().getProducts().stream()
                .filter(product -> product.isAvailable() && product.getPackageQuantity() > 0 && product.getPrice() >= 0
                        && plan.ingredients().contains(product.getIngredient())).toList();
    }

    private Map<String, Object> schema() {
        var suitability = text(List.of("APPROPRIATE", "SO_SO", "INAPPROPRIATE"));
        var names = stock().stream().map(product -> product.getIngredient().getName()).distinct().toList();
        var units = stock().stream().map(Product::getUnit).distinct().toList();
        var ingredient = Map.of("type", "OBJECT", "properties", Map.of("name", text(names),
                "quantity", Map.of("type", "NUMBER"), "unit", text(units)),
                "required", List.of("name", "quantity", "unit"));
        // the reply follows this order, so everything that depends on the ingredients comes after them
        var fields = new LinkedHashMap<String, Object>();
        fields.put("name", Map.of("type", "STRING"));
        fields.put("servings", Map.of("type", "INTEGER"));
        fields.put("ingredients", Map.of("type", "ARRAY", "items", ingredient));
        fields.put("instructions", Map.of("type", "STRING"));
        fields.put("timeToCook", Map.of("type", "INTEGER"));
        fields.put("vegetarian", Map.of("type", "BOOLEAN"));
        // only helps the ai to calculate; it is not part of the recipe model
        fields.put("kcalCalculation", Map.of("type", "STRING"));
        fields.put("kcal", Map.of("type", "NUMBER"));
        fields.put("breakfast", suitability);
        fields.put("lunch", suitability);
        fields.put("dinner", suitability);
        return Map.of("type", "OBJECT", "properties", fields, "required", List.copyOf(fields.keySet()));
    }

    private static Map<String, Object> text(List<String> values) {
        return Map.of("type", "STRING", "enum", values);
    }

    // text to model: accept only what fits the recipe book, the stock and the OCL rules
    Recipe toRecipe(String text) {
        if (!(Json.parse(text) instanceof Map<?, ?> source)) {
            throw new IllegalArgumentException("The reply is not a recipe.");
        }
        var recipe = RecipebookFactory.eINSTANCE.createRecipe();
        recipe.setName(uniqueName(string(source, "name")));
        recipe.setInstructions(string(source, "instructions"));
        recipe.setServings(whole(source, "servings"));
        recipe.setTimeToCook(whole(source, "timeToCook"));
        recipe.setKcal(number(source, "kcal"));
        if (!(source.get("vegetarian") instanceof Boolean vegetarian)) {
            throw new IllegalArgumentException("The field vegetarian must be true or false.");
        }
        recipe.setVegetarian(vegetarian);
        recipe.setBreakfastSuitability(suitability(source, "breakfast"));
        recipe.setLunchSuitability(suitability(source, "lunch"));
        recipe.setDinnerSuitability(suitability(source, "dinner"));
        if (!(source.get("ingredients") instanceof List<?> ingredients)) {
            throw new IllegalArgumentException("The recipe has no ingredients.");
        }
        var used = new LinkedHashSet<String>();
        for (Object item : ingredients) {
            if (!(item instanceof Map<?, ?> row)) {
                throw new IllegalArgumentException("An ingredient is not valid.");
            }
            String name = string(row, "name");
            String unit = string(row, "unit");
            var product = stock().stream().filter(candidate -> candidate.getUnit().equals(unit)
                    && candidate.getIngredient().getName().equalsIgnoreCase(name)).findFirst()
                    .orElseThrow(() -> new IllegalArgumentException(name + " in " + unit + " is not in stock. Use one of: "
                            + stock().stream().map(entry -> entry.getIngredient().getName() + " in " + entry.getUnit())
                                    .distinct().collect(Collectors.joining(", ")) + "."));
            if (!used.add(product.getIngredient().getName())) {
                throw new IllegalArgumentException(name + " is listed twice.");
            }
            var entry = RecipebookFactory.eINSTANCE.createRecipeIngredient();
            entry.setIngredient(product.getIngredient());
            entry.setQuantity(number(row, "quantity"));
            entry.setUnit(unit);
            recipe.getIngredients().add(entry);
        }
        OclCheck.check(recipe);
        return recipe;
    }

    private String uniqueName(String name) {
        String unique = name;
        for (int i = 2; isTaken(unique); i++) {
            unique = name + " " + i;
        }
        return unique;
    }

    private boolean isTaken(String name) {
        return plan.recipeBook().getRecipes().stream().anyMatch(recipe -> name.equalsIgnoreCase(recipe.getName()));
    }

    private static String string(Map<?, ?> source, String field) {
        if (source.get(field) instanceof String value && !value.isBlank()) {
            return value.strip();
        }
        throw new IllegalArgumentException("The field " + field + " is missing.");
    }

    private static double number(Map<?, ?> source, String field) {
        if (source.get(field) instanceof Double value && Double.isFinite(value) && value >= 0) {
            return value;
        }
        throw new IllegalArgumentException("The field " + field + " must be a number.");
    }

    private static int whole(Map<?, ?> source, String field) {
        double value = number(source, field);
        if (value != Math.rint(value) || value < 1 || value > 10000) {
            throw new IllegalArgumentException("The field " + field + " must be a whole number, at least 1.");
        }
        return (int) value;
    }

    private static Suitability suitability(Map<?, ?> source, String meal) {
        var level = Suitability.getByName(string(source, meal));
        if (level == null) {
            throw new IllegalArgumentException("The field " + meal + " must be APPROPRIATE, SO_SO or INAPPROPRIATE.");
        }
        return level;
    }
}
