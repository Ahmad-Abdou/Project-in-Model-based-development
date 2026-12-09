/**
 */
package recipebook.util;

import java.util.Map;

import org.eclipse.emf.common.util.Diagnostic;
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
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 0;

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
			result &= validateRecipe_positiveServings(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipe_positiveCookTime(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipe_hasName(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipe_hasIngredients(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipe_noDuplicateIngredients(recipe, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipe_nonNegativeNutrition(recipe, diagnostics, context);
		return result;
	}

	/**
	 * The cached validation expression for the positiveServings constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String RECIPE__POSITIVE_SERVINGS__EEXPRESSION = "servings > 0";

	/**
	 * Validates the nonNegativeNutrition constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipe_nonNegativeNutrition(Recipe recipe, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate(RecipebookPackage.Literals.RECIPE, recipe, diagnostics, context,
				"http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot", "nonNegativeNutrition",
				RECIPE__NON_NEGATIVE_NUTRITION__EEXPRESSION, Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0);
	}

	/**
	 * Validates the hasName constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipe_hasName(Recipe recipe, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate(RecipebookPackage.Literals.RECIPE, recipe, diagnostics, context,
				"http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot", "hasName", RECIPE__HAS_NAME__EEXPRESSION,
				Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0);
	}

	/**
	 * The cached validation expression for the hasIngredients constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String RECIPE__HAS_INGREDIENTS__EEXPRESSION = "ingredients->notEmpty()";

	/**
	 * Validates the positiveServings constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipe_positiveServings(Recipe recipe, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate(RecipebookPackage.Literals.RECIPE, recipe, diagnostics, context,
				"http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot", "positiveServings",
				RECIPE__POSITIVE_SERVINGS__EEXPRESSION, Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0);
	}

	/**
	 * The cached validation expression for the positiveCookTime constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String RECIPE__POSITIVE_COOK_TIME__EEXPRESSION = "timeToCook > 0";

	/**
	 * Validates the noDuplicateIngredients constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipe_noDuplicateIngredients(Recipe recipe, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate(RecipebookPackage.Literals.RECIPE, recipe, diagnostics, context,
				"http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot", "noDuplicateIngredients",
				RECIPE__NO_DUPLICATE_INGREDIENTS__EEXPRESSION, Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0);
	}

	/**
	 * The cached validation expression for the nonNegativeNutrition constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String RECIPE__NON_NEGATIVE_NUTRITION__EEXPRESSION = "\n"
			+ "\t\t\t(carbs.oclIsUndefined() or carbs >= 0) and\n"
			+ "\t\t\t(protein.oclIsUndefined() or protein >= 0) and\n"
			+ "\t\t\t(fats.oclIsUndefined() or fats >= 0) and\n" + "\t\t\t(kcal.oclIsUndefined() or kcal >= 0)";

	/**
	 * Validates the positiveCookTime constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipe_positiveCookTime(Recipe recipe, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate(RecipebookPackage.Literals.RECIPE, recipe, diagnostics, context,
				"http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot", "positiveCookTime",
				RECIPE__POSITIVE_COOK_TIME__EEXPRESSION, Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0);
	}

	/**
	 * The cached validation expression for the hasName constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String RECIPE__HAS_NAME__EEXPRESSION = "name.size() > 0";

	/**
	 * Validates the hasIngredients constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipe_hasIngredients(Recipe recipe, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate(RecipebookPackage.Literals.RECIPE, recipe, diagnostics, context,
				"http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot", "hasIngredients",
				RECIPE__HAS_INGREDIENTS__EEXPRESSION, Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0);
	}

	/**
	 * The cached validation expression for the noDuplicateIngredients constraint of '<em>Recipe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String RECIPE__NO_DUPLICATE_INGREDIENTS__EEXPRESSION = "ingredients->isUnique(ingredient)";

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
			result &= validateIngredient_hasName(ingredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateIngredient_hasCategory(ingredient, diagnostics, context);
		return result;
	}

	/**
	 * The cached validation expression for the hasName constraint of '<em>Ingredient</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String INGREDIENT__HAS_NAME__EEXPRESSION = "name.size() > 0";

	/**
	 * Validates the hasName constraint of '<em>Ingredient</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateIngredient_hasName(Ingredient ingredient, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate(RecipebookPackage.Literals.INGREDIENT, ingredient, diagnostics, context,
				"http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot", "hasName", INGREDIENT__HAS_NAME__EEXPRESSION,
				Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0);
	}

	/**
	 * The cached validation expression for the hasCategory constraint of '<em>Ingredient</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String INGREDIENT__HAS_CATEGORY__EEXPRESSION = "category.size() > 0";

	/**
	 * Validates the hasCategory constraint of '<em>Ingredient</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateIngredient_hasCategory(Ingredient ingredient, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate(RecipebookPackage.Literals.INGREDIENT, ingredient, diagnostics, context,
				"http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot", "hasCategory", INGREDIENT__HAS_CATEGORY__EEXPRESSION,
				Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0);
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
			result &= validateRecipeIngredient_positiveQuantity(recipeIngredient, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipeIngredient_hasUnit(recipeIngredient, diagnostics, context);
		return result;
	}

	/**
	 * The cached validation expression for the positiveQuantity constraint of '<em>Recipe Ingredient</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String RECIPE_INGREDIENT__POSITIVE_QUANTITY__EEXPRESSION = "quantity > 0";

	/**
	 * Validates the positiveQuantity constraint of '<em>Recipe Ingredient</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipeIngredient_positiveQuantity(RecipeIngredient recipeIngredient,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate(RecipebookPackage.Literals.RECIPE_INGREDIENT, recipeIngredient, diagnostics, context,
				"http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot", "positiveQuantity",
				RECIPE_INGREDIENT__POSITIVE_QUANTITY__EEXPRESSION, Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0);
	}

	/**
	 * The cached validation expression for the hasUnit constraint of '<em>Recipe Ingredient</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String RECIPE_INGREDIENT__HAS_UNIT__EEXPRESSION = "unit.size() > 0";

	/**
	 * Validates the hasUnit constraint of '<em>Recipe Ingredient</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipeIngredient_hasUnit(RecipeIngredient recipeIngredient, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate(RecipebookPackage.Literals.RECIPE_INGREDIENT, recipeIngredient, diagnostics, context,
				"http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot", "hasUnit", RECIPE_INGREDIENT__HAS_UNIT__EEXPRESSION,
				Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0);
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
			result &= validateRecipeBook_uniqueRecipeNames(recipeBook, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipeBook_uniqueIngredientNames(recipeBook, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateRecipeBook_ingredientsInCatalog(recipeBook, diagnostics, context);
		return result;
	}

	/**
	 * The cached validation expression for the uniqueRecipeNames constraint of '<em>Recipe Book</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String RECIPE_BOOK__UNIQUE_RECIPE_NAMES__EEXPRESSION = "recipes->isUnique(name)";

	/**
	 * Validates the uniqueIngredientNames constraint of '<em>Recipe Book</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipeBook_uniqueIngredientNames(RecipeBook recipeBook, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate(RecipebookPackage.Literals.RECIPE_BOOK, recipeBook, diagnostics, context,
				"http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot", "uniqueIngredientNames",
				RECIPE_BOOK__UNIQUE_INGREDIENT_NAMES__EEXPRESSION, Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0);
	}

	/**
	 * The cached validation expression for the ingredientsInCatalog constraint of '<em>Recipe Book</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String RECIPE_BOOK__INGREDIENTS_IN_CATALOG__EEXPRESSION = "\n"
			+ "\t\t\trecipes.ingredients.ingredient->asSet()->forAll(i | ingredients->includes(i))";

	/**
	 * Validates the uniqueRecipeNames constraint of '<em>Recipe Book</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipeBook_uniqueRecipeNames(RecipeBook recipeBook, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate(RecipebookPackage.Literals.RECIPE_BOOK, recipeBook, diagnostics, context,
				"http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot", "uniqueRecipeNames",
				RECIPE_BOOK__UNIQUE_RECIPE_NAMES__EEXPRESSION, Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0);
	}

	/**
	 * The cached validation expression for the uniqueIngredientNames constraint of '<em>Recipe Book</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final String RECIPE_BOOK__UNIQUE_INGREDIENT_NAMES__EEXPRESSION = "ingredients->isUnique(name)";

	/**
	 * Validates the ingredientsInCatalog constraint of '<em>Recipe Book</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRecipeBook_ingredientsInCatalog(RecipeBook recipeBook, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate(RecipebookPackage.Literals.RECIPE_BOOK, recipeBook, diagnostics, context,
				"http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot", "ingredientsInCatalog",
				RECIPE_BOOK__INGREDIENTS_IN_CATALOG__EEXPRESSION, Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0);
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
