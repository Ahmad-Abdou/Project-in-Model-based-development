/**
 */
package recipebook.util;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

import recipebook.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see recipebook.RecipebookPackage
 * @generated
 */
public class RecipebookValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final RecipebookValidator INSTANCE = new RecipebookValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "recipebook";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Positive Cooking Time' of 'Recipe'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int RECIPE__POSITIVE_COOKING_TIME = 1;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Has Ingredients' of 'Recipe'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int RECIPE__HAS_INGREDIENTS = 2;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'No Duplicate Ingredients' of 'Recipe'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int RECIPE__NO_DUPLICATE_INGREDIENTS = 3;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Positive Servings' of 'Recipe'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int RECIPE__POSITIVE_SERVINGS = 4;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Not Empty' of 'Recipe'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int RECIPE__NAME_NOT_EMPTY = 5;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Non Negative Nutrition' of 'Recipe'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int RECIPE__NON_NEGATIVE_NUTRITION = 6;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Not Empty' of 'Ingredient'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int INGREDIENT__NAME_NOT_EMPTY = 7;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Positive Quantity' of 'Recipe Ingredient'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int RECIPE_INGREDIENT__POSITIVE_QUANTITY = 8;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Recipe Names' of 'Recipe Book'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int RECIPE_BOOK__UNIQUE_RECIPE_NAMES = 9;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Recipes Use Book Ingredients' of 'Recipe Book'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int RECIPE_BOOK__RECIPES_USE_BOOK_INGREDIENTS = 10;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Ingredient Names' of 'Recipe Book'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int RECIPE_BOOK__UNIQUE_INGREDIENT_NAMES = 11;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 11;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RecipebookValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
		return RecipebookPackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		switch (classifierID) {
		case RecipebookPackage.RECIPE:
			return validateRecipe((Recipe) value, diagnostics, context);
		case RecipebookPackage.INGREDIENT:
			return validateIngredient((Ingredient) value, diagnostics, context);
		case RecipebookPackage.RECIPE_INGREDIENT:
			return validateRecipeIngredient((RecipeIngredient) value, diagnostics, context);
		case RecipebookPackage.RECIPE_BOOK:
			return validateRecipeBook((RecipeBook) value, diagnostics, context);
		case RecipebookPackage.SUITABILITY:
			return validateSuitability((Suitability) value, diagnostics, context);
		default:
			return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipe(Recipe recipe, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(recipe, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipe_NonNegativeNutrition(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipe_PositiveCookingTime(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipe_HasIngredients(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipe_NoDuplicateIngredients(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipe_PositiveServings(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipe_NameNotEmpty(recipe, diagnostics, context);
		return result;
	}

	/**
	 * Validates the NonNegativeNutrition constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipe_NonNegativeNutrition(Recipe recipe, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return recipe.NonNegativeNutrition(diagnostics, context);
	}

	/**
	 * Validates the PositiveCookingTime constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipe_PositiveCookingTime(Recipe recipe, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return recipe.PositiveCookingTime(diagnostics, context);
	}

	/**
	 * Validates the HasIngredients constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipe_HasIngredients(Recipe recipe, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return recipe.HasIngredients(diagnostics, context);
	}

	/**
	 * Validates the NoDuplicateIngredients constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipe_NoDuplicateIngredients(Recipe recipe, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return recipe.NoDuplicateIngredients(diagnostics, context);
	}

	/**
	 * Validates the PositiveServings constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipe_PositiveServings(Recipe recipe, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return recipe.PositiveServings(diagnostics, context);
	}

	/**
	 * Validates the NameNotEmpty constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipe_NameNotEmpty(Recipe recipe, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return recipe.NameNotEmpty(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateIngredient(Ingredient ingredient, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(ingredient, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(ingredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(ingredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(ingredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(ingredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(ingredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(ingredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(ingredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(ingredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateIngredient_NameNotEmpty(ingredient, diagnostics, context);
		return result;
	}

	/**
	 * Validates the NameNotEmpty constraint of '<em>Ingredient</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateIngredient_NameNotEmpty(Ingredient ingredient, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return ingredient.NameNotEmpty(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipeIngredient(RecipeIngredient recipeIngredient, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(recipeIngredient, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(recipeIngredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(recipeIngredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(recipeIngredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(recipeIngredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(recipeIngredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(recipeIngredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(recipeIngredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(recipeIngredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipeIngredient_PositiveQuantity(recipeIngredient, diagnostics, context);
		return result;
	}

	/**
	 * Validates the PositiveQuantity constraint of '<em>Recipe Ingredient</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipeIngredient_PositiveQuantity(RecipeIngredient recipeIngredient,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return recipeIngredient.PositiveQuantity(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipeBook(RecipeBook recipeBook, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(recipeBook, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(recipeBook, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(recipeBook, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(recipeBook, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(recipeBook, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(recipeBook, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(recipeBook, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(recipeBook, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(recipeBook, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipeBook_UniqueIngredientNames(recipeBook, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipeBook_UniqueRecipeNames(recipeBook, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipeBook_RecipesUseBookIngredients(recipeBook, diagnostics, context);
		return result;
	}

	/**
	 * Validates the UniqueIngredientNames constraint of '<em>Recipe Book</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipeBook_UniqueIngredientNames(RecipeBook recipeBook, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return recipeBook.UniqueIngredientNames(diagnostics, context);
	}

	/**
	 * Validates the UniqueRecipeNames constraint of '<em>Recipe Book</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipeBook_UniqueRecipeNames(RecipeBook recipeBook, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return recipeBook.UniqueRecipeNames(diagnostics, context);
	}

	/**
	 * Validates the RecipesUseBookIngredients constraint of '<em>Recipe Book</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipeBook_RecipesUseBookIngredients(RecipeBook recipeBook, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return recipeBook.RecipesUseBookIngredients(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSuitability(Suitability suitability, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return true;
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //RecipebookValidator
