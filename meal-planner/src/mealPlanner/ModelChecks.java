package mealPlanner;

import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.util.Diagnostician;

// Runs the OCL rules from the ecore models and turns violated rule names into readable messages.
final class ModelChecks {

    // matches: The 'Meal::PositiveServings' constraint is violated ...  (also without "Meal::")
    private static final Pattern RULE = Pattern.compile("'(?:\\w+::)?(\\w+)' constraint");

    // rule name (as written in the ecore) -> message shown to the user
    private static final Map<String, String> MESSAGES = Map.ofEntries(
            // user preferences
            Map.entry("PositiveNumberOfPeople", "People must be at least 1."),
            Map.entry("ValidWeeklyBudget", "The weekly budget cannot be negative."),
            Map.entry("ValidCookingTime", "The cooking time cannot be negative."),
            Map.entry("ValidCalories", "Max calories cannot be negative."),
            Map.entry("ValidDaysPerWeek", "Choose between 1 and 7 days."),
            Map.entry("NoDuplicateExcludedIngredients", "An ingredient is excluded twice."),
            // recipe book
            Map.entry("PositiveServings", "Enter at least one serving."),
            Map.entry("PositiveCookingTime", "Enter a cooking time greater than 0 minutes."),
            Map.entry("HasIngredients", "Add at least one ingredient."),
            Map.entry("NoDuplicateIngredients", "An ingredient appears twice in this recipe."),
            Map.entry("NonNegativeNutrition", "Nutrition values cannot be negative."),
            Map.entry("PositiveQuantity", "Quantities must be more than 0."),
            Map.entry("NameNotEmpty", "The name cannot be empty."),
            Map.entry("UniqueRecipeNames", "Another recipe already has that name."),
            Map.entry("UniqueIngredientNames", "That ingredient already exists."),
            Map.entry("RecipesUseBookIngredients", "A recipe uses an ingredient that is not in the book."),
            // meal schedule
            Map.entry("PositiveWeek", "The week number must be at least 1."),
            Map.entry("NoDuplicateSlots", "Two meals share the same day and meal type."),
            Map.entry("ValidDay", "The day must be Monday to Sunday."),
            Map.entry("ValidMealType", "The meal type must be Breakfast, Lunch or Dinner."),
            // supermarket
            Map.entry("UniqueAisles", "An aisle is listed twice."),
            Map.entry("UniqueProducts", "Two products have the same name and pack size."),
            Map.entry("ProductsInKnownAisles", "A product belongs to an aisle that does not exist."),
            Map.entry("NonNegativePrice", "Prices cannot be negative."),
            Map.entry("PositivePackageQuantity", "The pack quantity must be more than 0."),
            Map.entry("ValidUnit", "The unit must be gr, ml or pcs."),
            // shopping list
            Map.entry("UniqueAisleNames", "Two shopping aisles have the same name."),
            Map.entry("UniqueItemNames", "An item appears twice in an aisle."),
            Map.entry("BuyQuantityCoversNeed", "The quantity to buy is less than the quantity needed."),
            // candidate recipes
            Map.entry("NoDuplicateRecipes", "A recipe is listed twice."));

    private ModelChecks() {
    }

    // throws IllegalArgumentException with readable text if the object breaks any OCL rule
    static void require(EObject object) {
        Diagnostic diagnostic = Diagnostician.INSTANCE.validate(object);
        if (diagnostic.getSeverity() < Diagnostic.ERROR) {
            return;
        }
        Set<String> messages = new LinkedHashSet<>();
        collect(diagnostic, messages);
        throw new IllegalArgumentException(String.join(" ", messages));
    }

    private static void collect(Diagnostic diagnostic, Set<String> messages) {
        for (Diagnostic child : diagnostic.getChildren()) {
            if (!child.getChildren().isEmpty()) {
                collect(child, messages);
                continue;
            }
            var matcher = RULE.matcher(child.getMessage());
            messages.add(matcher.find()
                    ? MESSAGES.getOrDefault(matcher.group(1), "A rule is violated: " + matcher.group(1) + ".")
                    : child.getMessage());
        }
    }
}
