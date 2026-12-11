package mealPlanner;

import java.io.IOException;
import java.util.List;
import java.util.Map;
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
    
    // turn all supermarket products into CSV text
    String supermarketCsv() {
        var csv = new StringBuilder("Name,Ingredient,PackQuantity,Unit,Price,Available\n");
        for (var product : plan.store().getProducts()) {
            String ingredient = product.getIngredient() == null ? "" : product.getIngredient().getName();
            csv.append(product.getName()).append(",")
               .append(ingredient).append(",")
               .append(product.getPackageQuantity()).append(",")
               .append(product.getUnit()).append(",")
               .append(product.getPrice()).append(",")
               .append(product.isAvailable()).append("\n");
        }
        return csv.toString();
    }
    
    // read the CSV text and add one product per line (line 1 is the header)
    private void importCsv(String text) {
        var newProducts = new java.util.ArrayList<supermarket.Product>();
        String[] lines = text.strip().split("\\R");
        for (int i = 1; i < lines.length; i++) {
            if (lines[i].isBlank()) continue;
            String[] cells = lines[i].split("[,;]", -1);
            if (cells.length < 6) {
                throw new IllegalArgumentException("Line " + (i + 1) + " needs 6 values: Name,Ingredient,PackQuantity,Unit,Price,Available");
            }
            var product = SupermarketFactory.eINSTANCE.createProduct();
            product.setName(cells[0].strip());
            product.setIngredient(findIngredient(cells[1].strip(), i + 1));
            product.setPackageQuantity(Double.parseDouble(cells[2].strip()));
            product.setUnit(cells[3].strip());
            product.setPrice(Double.parseDouble(cells[4].strip()));
            product.setAvailable(Boolean.parseBoolean(cells[5].strip()));
            newProducts.add(product);
        }
        if (newProducts.isEmpty()) throw new IllegalArgumentException("The CSV file has no products.");
        plan.store().getProducts().addAll(newProducts);
    }
    
    // turn all recipes into CSV text (ingredients look like Eggs:2.0:pcs|Onion:25.0:gr)
    String recipesCsv() {
        var csv = new StringBuilder("Name,Servings,Minutes,Kcal,Vegetarian,Breakfast,Lunch,Dinner,Ingredients,Instructions\n");
        for (var recipe : plan.recipeBook().getRecipes()) {
            var parts = new java.util.ArrayList<String>();
            for (var entry : recipe.getIngredients()) {
                String name = entry.getIngredient() == null ? "" : entry.getIngredient().getName();
                parts.add(name + ":" + entry.getQuantity() + ":" + entry.getUnit());
            }
            String instructions = recipe.getInstructions() == null ? "" : recipe.getInstructions().replaceAll("\\R", " ");
            csv.append(recipe.getName()).append(",")
               .append(recipe.getServings()).append(",")
               .append(recipe.getTimeToCook()).append(",")
               .append(recipe.getKcal() == null ? "" : recipe.getKcal()).append(",")
               .append(recipe.isVegetarian()).append(",")
               .append(suitabilityNumber(recipe.getBreakfastSuitability())).append(",")
               .append(suitabilityNumber(recipe.getLunchSuitability())).append(",")
               .append(suitabilityNumber(recipe.getDinnerSuitability())).append(",")
               .append(String.join("|", parts)).append(",")
               .append(instructions).append("\n");
        }
        return csv.toString();
    }

    // read recipe CSV text and add one recipe per line (line 1 is the header)
    private void importRecipesCsv(String text) {
        var factory = RecipebookFactory.eINSTANCE;
        var newRecipes = new java.util.ArrayList<Recipe>();
        String[] lines = text.strip().split("\\R");
        for (int i = 1; i < lines.length; i++) {
            if (lines[i].isBlank()) continue;
            String[] cells = lines[i].split(",", 10);
            if (cells.length < 10) {
                throw new IllegalArgumentException("Line " + (i + 1) + " needs 10 values: Name,Servings,Minutes,Kcal,Vegetarian,Breakfast,Lunch,Dinner,Ingredients,Instructions");
            }
            var recipe = factory.createRecipe();
            recipe.setName(cells[0].strip());
            recipe.setServings(Integer.parseInt(cells[1].strip()));
            recipe.setTimeToCook(Integer.parseInt(cells[2].strip()));
            if (!cells[3].isBlank()) recipe.setKcal(Double.parseDouble(cells[3].strip()));
            recipe.setVegetarian(Boolean.parseBoolean(cells[4].strip()));
            recipe.setBreakfastSuitability(suitabilityFromNumber(cells[5].strip(), i + 1));
            recipe.setLunchSuitability(suitabilityFromNumber(cells[6].strip(), i + 1));
            recipe.setDinnerSuitability(suitabilityFromNumber(cells[7].strip(), i + 1));
            for (String part : cells[8].split("\\|")) {
                String[] bits = part.split(":");
                if (bits.length != 3) {
                    throw new IllegalArgumentException("Line " + (i + 1) + ": write ingredients like Eggs:2:pcs|Onion:25:gr");
                }
                var entry = factory.createRecipeIngredient();
                entry.setIngredient(findIngredient(bits[0].strip(), i + 1));
                entry.setQuantity(Double.parseDouble(bits[1].strip()));
                entry.setUnit(bits[2].strip());
                recipe.getIngredients().add(entry);
            }
            recipe.setInstructions(cells[9].strip());
            newRecipes.add(recipe);
        }
        if (newRecipes.isEmpty()) throw new IllegalArgumentException("The CSV file has no recipes.");
        plan.recipeBook().getRecipes().addAll(newRecipes);
    }

    // 2 = very suitable, 1 = so-so, 0 = unsuitable (same numbers as the recipe form)
    private static int suitabilityNumber(Suitability suitability) {
        if (suitability == Suitability.APPROPRIATE) return 2;
        if (suitability == Suitability.INAPPROPRIATE) return 0;
        return 1;
    }

    private static Suitability suitabilityFromNumber(String number, int line) {
        return switch (number) {
            case "2" -> Suitability.APPROPRIATE;
            case "1" -> Suitability.SO_SO;
            case "0" -> Suitability.INAPPROPRIATE;
            default -> throw new IllegalArgumentException("Line " + line + ": suitability must be 0, 1 or 2.");
        };
    }
    

    // find an existing ingredient by name, or stop with a clear message
    private recipebook.Ingredient findIngredient(String name, int line) {
        return plan.ingredients().stream()
                .filter(ingredient -> name.equalsIgnoreCase(ingredient.getName()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Line " + line + ": unknown ingredient " + name + "."));
    }
    
	 // form on the supermarket page to upload a CSV file with many products  
	 private String importForm() {
	 return """                
	 <section><h2>Import CSV</h2>
	 <form method="post" onsubmit="event.preventDefault(); document.querySelector('#csv-file').files[0].text().then(text => { this.elements.csv.value = text; this.submit(); });">%s                 
	 <input type="hidden" name="action" value="import">                 
	 <textarea name="csv" hidden></textarea>                 
	 <label>CSV file <input type="file" id="csv-file" accept=".csv" required></label>                 
	 <button>Import</button></form></section>                
	 """.formatted(tokenField);  
	 }

    // apply the form action and save the edited catalog
    void submit(Map<String, List<String>> form) throws IOException {
        if (supermarket()) {
        	if ("import".equals(value(form, "action"))) { importCsv(required(form, "csv")); } else 
        	if ("aisle".equals(value(form, "action"))) {
                String name = required(form, "name");
                if (plan.store().getAisles().stream().anyMatch(name::equalsIgnoreCase)) {
                    throw new IllegalArgumentException("That aisle already exists.");
                }
                plan.store().getAisles().add(name);
            } else {
                product(form);
            }
        } else if ("import".equals(value(form, "action"))) { importRecipesCsv(required(form, "csv")); } else if ("ingredient".equals(value(form, "action"))) {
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
            if ("new".equals(selection)) {
                var ingredient = newIngredient(required(form, "ingredientName"), required(form, "category"));
                plan.recipeBook().getIngredients().add(ingredient);
                try {
                    plan.saveCatalog(false);
                } catch (IOException exception) {
                    plan.recipeBook().getIngredients().remove(ingredient);
                    throw exception;
                }
                product.setIngredient(ingredient);
            } else {
                product.setIngredient(at(plan.ingredients(), selection));
            }
            plan.store().getProducts().add(product);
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
                "content", supermarket() ? importForm() + products() :importForm() + recipes(editing));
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
                <section><h2>Aisles</h2><p>%s</p><form method="post">%s
                <label>Name <input name="name" required></label>
                <button name="action" value="aisle">Add aisle</button></form></section>
                <section>%s</section>
                """.formatted(tokenField,
                        ingredientOptions().replace("</select>", "<option value=\"new\">Create new ingredient</option></select>"),
                        aisleOptions(), aisleNames, tokenField, rows);
    }

    Recipe recipeToEdit(String query) {
        if (supermarket() || query == null || !query.matches("edit=[0-9]{1,9}")) return null;
        int index = Integer.parseInt(query.substring(5));
        var recipes = plan.recipeBook().getRecipes();
        return index < recipes.size() ? recipes.get(index) : null;
    }

    private String recipes(Recipe editing) {
        var list = new StringBuilder("<h2>Recipes</h2><div class=\"recipes\">");
        var recipes = plan.recipeBook().getRecipes();
        for (int i = 0; i < recipes.size(); i++) {
            var recipe = recipes.get(i);
            list.append("""
                    <article class="recipe-card%s"><h3>%s</h3><p>%d min, %d %s%s</p>%s</article>
                    """.formatted(recipe == editing ? " is-editing" : "", html(recipe.getName()), recipe.getTimeToCook(), recipe.getServings(),
                            recipe.getServings() == 1 ? "serving" : "servings",
                            recipe.isVegetarian() ? ", Vegetarian" : "",
                            recipe == editing ? "<strong>Editing</strong>" : "<a href=\"?edit=" + i + "#recipe-form\">Edit</a>"));
        }
        var rows = new StringBuilder();
        if (editing != null) {
            for (var entry : editing.getIngredients()) {
                rows.append(ingredientRow(plan.ingredients().indexOf(entry.getIngredient()),
                        Double.toString(entry.getQuantity()), entry.getUnit()));
            }
        }
        return list + """
                </div><section id="recipe-form"><h2>Recipe Wizard</h2><form method="post" action="/recipe-book">%s
                <input type="hidden" name="recipeIndex" value="%s">
                <label>Name <input name="name" required value="%s"></label>
                <label>Servings <input name="servings" type="number" min="1" value="%s" required></label>
                <label>Cooking time (min) <input name="minutes" type="number" min="0" required value="%s"></label>
                <label>Calories <input name="kcal" type="number" min="0" step="any" value="%s"></label>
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
                """.formatted(tokenField, editing == null ? "" : recipes.indexOf(editing),
                        editing == null ? "" : html(editing.getName()), editing == null ? "" : editing.getServings(),
                        editing == null ? "" : editing.getTimeToCook(),
                        editing == null || editing.getKcal() == null ? "" : editing.getKcal(),
                        editing != null && editing.isVegetarian() ? " checked" : "",
                        suitabilitySelect("Breakfast", editing == null ? Suitability.SO_SO : editing.getBreakfastSuitability()),
                        suitabilitySelect("Lunch", editing == null ? Suitability.SO_SO : editing.getLunchSuitability()),
                        suitabilitySelect("Dinner", editing == null ? Suitability.SO_SO : editing.getDinnerSuitability()),
                        editing == null ? "" : html(editing.getInstructions()), rows,
                        editing == null ? "Add recipe" : "Save changes",
                        editing == null ? "" : "<a href=\"/recipe-book#recipe-form\">Cancel edit</a>",
                        ingredientRow(-1, "", "gr"), tokenField, aisleOptions());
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
