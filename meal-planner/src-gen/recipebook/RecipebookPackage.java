/**
 */
package recipebook;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see recipebook.RecipebookFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore"
 * @generated
 */
public interface RecipebookPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "recipebook";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.example.org/recipebook";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "recipebook";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	RecipebookPackage eINSTANCE = recipebook.impl.RecipebookPackageImpl.init();

	/**
	 * The meta object id for the '{@link recipebook.impl.RecipeImpl <em>Recipe</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see recipebook.impl.RecipeImpl
	 * @see recipebook.impl.RecipebookPackageImpl#getRecipe()
	 * @generated
	 */
	int RECIPE = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE__NAME = 0;

	/**
	 * The feature id for the '<em><b>Servings</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE__SERVINGS = 1;

	/**
	 * The feature id for the '<em><b>Time To Cook</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE__TIME_TO_COOK = 2;

	/**
	 * The feature id for the '<em><b>Instructions</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE__INSTRUCTIONS = 3;

	/**
	 * The feature id for the '<em><b>Ingredients</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE__INGREDIENTS = 4;

	/**
	 * The feature id for the '<em><b>Carbs</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE__CARBS = 5;

	/**
	 * The feature id for the '<em><b>Protein</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE__PROTEIN = 6;

	/**
	 * The feature id for the '<em><b>Fats</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE__FATS = 7;

	/**
	 * The feature id for the '<em><b>Kcal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE__KCAL = 8;

	/**
	 * The feature id for the '<em><b>Breakfast Suitability</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE__BREAKFAST_SUITABILITY = 9;

	/**
	 * The feature id for the '<em><b>Lunch Suitability</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE__LUNCH_SUITABILITY = 10;

	/**
	 * The feature id for the '<em><b>Dinner Suitability</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE__DINNER_SUITABILITY = 11;

	/**
	 * The feature id for the '<em><b>Vegetarian</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE__VEGETARIAN = 12;

	/**
	 * The number of structural features of the '<em>Recipe</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE_FEATURE_COUNT = 13;

	/**
	 * The operation id for the '<em>Positive Cooking Time</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE___POSITIVE_COOKING_TIME__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Has Ingredients</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE___HAS_INGREDIENTS__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>No Duplicate Ingredients</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE___NO_DUPLICATE_INGREDIENTS__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The operation id for the '<em>Positive Servings</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE___POSITIVE_SERVINGS__DIAGNOSTICCHAIN_MAP = 3;

	/**
	 * The operation id for the '<em>Name Not Empty</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = 4;

	/**
	 * The operation id for the '<em>Non Negative Nutrition</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE___NON_NEGATIVE_NUTRITION__DIAGNOSTICCHAIN_MAP = 5;

	/**
	 * The number of operations of the '<em>Recipe</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE_OPERATION_COUNT = 6;

	/**
	 * The meta object id for the '{@link recipebook.impl.IngredientImpl <em>Ingredient</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see recipebook.impl.IngredientImpl
	 * @see recipebook.impl.RecipebookPackageImpl#getIngredient()
	 * @generated
	 */
	int INGREDIENT = 1;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGREDIENT__NAME = 0;

	/**
	 * The feature id for the '<em><b>Category</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGREDIENT__CATEGORY = 1;

	/**
	 * The number of structural features of the '<em>Ingredient</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGREDIENT_FEATURE_COUNT = 2;

	/**
	 * The operation id for the '<em>Name Not Empty</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGREDIENT___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The number of operations of the '<em>Ingredient</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGREDIENT_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link recipebook.impl.RecipeIngredientImpl <em>Recipe Ingredient</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see recipebook.impl.RecipeIngredientImpl
	 * @see recipebook.impl.RecipebookPackageImpl#getRecipeIngredient()
	 * @generated
	 */
	int RECIPE_INGREDIENT = 2;

	/**
	 * The feature id for the '<em><b>Quantity</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE_INGREDIENT__QUANTITY = 0;

	/**
	 * The feature id for the '<em><b>Unit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE_INGREDIENT__UNIT = 1;

	/**
	 * The feature id for the '<em><b>Ingredient</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE_INGREDIENT__INGREDIENT = 2;

	/**
	 * The number of structural features of the '<em>Recipe Ingredient</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE_INGREDIENT_FEATURE_COUNT = 3;

	/**
	 * The operation id for the '<em>Positive Quantity</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE_INGREDIENT___POSITIVE_QUANTITY__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The number of operations of the '<em>Recipe Ingredient</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE_INGREDIENT_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link recipebook.impl.RecipeBookImpl <em>Recipe Book</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see recipebook.impl.RecipeBookImpl
	 * @see recipebook.impl.RecipebookPackageImpl#getRecipeBook()
	 * @generated
	 */
	int RECIPE_BOOK = 3;

	/**
	 * The feature id for the '<em><b>Recipes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE_BOOK__RECIPES = 0;

	/**
	 * The feature id for the '<em><b>Ingredients</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE_BOOK__INGREDIENTS = 1;

	/**
	 * The number of structural features of the '<em>Recipe Book</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE_BOOK_FEATURE_COUNT = 2;

	/**
	 * The operation id for the '<em>Unique Recipe Names</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE_BOOK___UNIQUE_RECIPE_NAMES__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Recipes Use Book Ingredients</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE_BOOK___RECIPES_USE_BOOK_INGREDIENTS__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Unique Ingredient Names</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE_BOOK___UNIQUE_INGREDIENT_NAMES__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The number of operations of the '<em>Recipe Book</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RECIPE_BOOK_OPERATION_COUNT = 3;

	/**
	 * The meta object id for the '{@link recipebook.Suitability <em>Suitability</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see recipebook.Suitability
	 * @see recipebook.impl.RecipebookPackageImpl#getSuitability()
	 * @generated
	 */
	int SUITABILITY = 4;

	/**
	 * Returns the meta object for class '{@link recipebook.Recipe <em>Recipe</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Recipe</em>'.
	 * @see recipebook.Recipe
	 * @generated
	 */
	EClass getRecipe();

	/**
	 * Returns the meta object for the attribute '{@link recipebook.Recipe#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see recipebook.Recipe#getName()
	 * @see #getRecipe()
	 * @generated
	 */
	EAttribute getRecipe_Name();

	/**
	 * Returns the meta object for the attribute '{@link recipebook.Recipe#getServings <em>Servings</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Servings</em>'.
	 * @see recipebook.Recipe#getServings()
	 * @see #getRecipe()
	 * @generated
	 */
	EAttribute getRecipe_Servings();

	/**
	 * Returns the meta object for the attribute '{@link recipebook.Recipe#getTimeToCook <em>Time To Cook</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Time To Cook</em>'.
	 * @see recipebook.Recipe#getTimeToCook()
	 * @see #getRecipe()
	 * @generated
	 */
	EAttribute getRecipe_TimeToCook();

	/**
	 * Returns the meta object for the attribute '{@link recipebook.Recipe#getInstructions <em>Instructions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Instructions</em>'.
	 * @see recipebook.Recipe#getInstructions()
	 * @see #getRecipe()
	 * @generated
	 */
	EAttribute getRecipe_Instructions();

	/**
	 * Returns the meta object for the containment reference list '{@link recipebook.Recipe#getIngredients <em>Ingredients</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Ingredients</em>'.
	 * @see recipebook.Recipe#getIngredients()
	 * @see #getRecipe()
	 * @generated
	 */
	EReference getRecipe_Ingredients();

	/**
	 * Returns the meta object for the attribute '{@link recipebook.Recipe#getCarbs <em>Carbs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Carbs</em>'.
	 * @see recipebook.Recipe#getCarbs()
	 * @see #getRecipe()
	 * @generated
	 */
	EAttribute getRecipe_Carbs();

	/**
	 * Returns the meta object for the attribute '{@link recipebook.Recipe#getProtein <em>Protein</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Protein</em>'.
	 * @see recipebook.Recipe#getProtein()
	 * @see #getRecipe()
	 * @generated
	 */
	EAttribute getRecipe_Protein();

	/**
	 * Returns the meta object for the attribute '{@link recipebook.Recipe#getFats <em>Fats</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Fats</em>'.
	 * @see recipebook.Recipe#getFats()
	 * @see #getRecipe()
	 * @generated
	 */
	EAttribute getRecipe_Fats();

	/**
	 * Returns the meta object for the attribute '{@link recipebook.Recipe#getKcal <em>Kcal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Kcal</em>'.
	 * @see recipebook.Recipe#getKcal()
	 * @see #getRecipe()
	 * @generated
	 */
	EAttribute getRecipe_Kcal();

	/**
	 * Returns the meta object for the attribute '{@link recipebook.Recipe#getBreakfastSuitability <em>Breakfast Suitability</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Breakfast Suitability</em>'.
	 * @see recipebook.Recipe#getBreakfastSuitability()
	 * @see #getRecipe()
	 * @generated
	 */
	EAttribute getRecipe_BreakfastSuitability();

	/**
	 * Returns the meta object for the attribute '{@link recipebook.Recipe#getLunchSuitability <em>Lunch Suitability</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Lunch Suitability</em>'.
	 * @see recipebook.Recipe#getLunchSuitability()
	 * @see #getRecipe()
	 * @generated
	 */
	EAttribute getRecipe_LunchSuitability();

	/**
	 * Returns the meta object for the attribute '{@link recipebook.Recipe#getDinnerSuitability <em>Dinner Suitability</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Dinner Suitability</em>'.
	 * @see recipebook.Recipe#getDinnerSuitability()
	 * @see #getRecipe()
	 * @generated
	 */
	EAttribute getRecipe_DinnerSuitability();

	/**
	 * Returns the meta object for the attribute '{@link recipebook.Recipe#isVegetarian <em>Vegetarian</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Vegetarian</em>'.
	 * @see recipebook.Recipe#isVegetarian()
	 * @see #getRecipe()
	 * @generated
	 */
	EAttribute getRecipe_Vegetarian();

	/**
	 * Returns the meta object for the '{@link recipebook.Recipe#PositiveCookingTime(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Positive Cooking Time</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Positive Cooking Time</em>' operation.
	 * @see recipebook.Recipe#PositiveCookingTime(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getRecipe__PositiveCookingTime__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link recipebook.Recipe#HasIngredients(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Has Ingredients</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Has Ingredients</em>' operation.
	 * @see recipebook.Recipe#HasIngredients(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getRecipe__HasIngredients__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link recipebook.Recipe#NoDuplicateIngredients(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>No Duplicate Ingredients</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>No Duplicate Ingredients</em>' operation.
	 * @see recipebook.Recipe#NoDuplicateIngredients(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getRecipe__NoDuplicateIngredients__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link recipebook.Recipe#PositiveServings(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Positive Servings</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Positive Servings</em>' operation.
	 * @see recipebook.Recipe#PositiveServings(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getRecipe__PositiveServings__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link recipebook.Recipe#NameNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Name Not Empty</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Name Not Empty</em>' operation.
	 * @see recipebook.Recipe#NameNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getRecipe__NameNotEmpty__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link recipebook.Recipe#NonNegativeNutrition(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Non Negative Nutrition</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Non Negative Nutrition</em>' operation.
	 * @see recipebook.Recipe#NonNegativeNutrition(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getRecipe__NonNegativeNutrition__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link recipebook.Ingredient <em>Ingredient</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Ingredient</em>'.
	 * @see recipebook.Ingredient
	 * @generated
	 */
	EClass getIngredient();

	/**
	 * Returns the meta object for the attribute '{@link recipebook.Ingredient#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see recipebook.Ingredient#getName()
	 * @see #getIngredient()
	 * @generated
	 */
	EAttribute getIngredient_Name();

	/**
	 * Returns the meta object for the attribute '{@link recipebook.Ingredient#getCategory <em>Category</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Category</em>'.
	 * @see recipebook.Ingredient#getCategory()
	 * @see #getIngredient()
	 * @generated
	 */
	EAttribute getIngredient_Category();

	/**
	 * Returns the meta object for the '{@link recipebook.Ingredient#NameNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Name Not Empty</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Name Not Empty</em>' operation.
	 * @see recipebook.Ingredient#NameNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getIngredient__NameNotEmpty__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link recipebook.RecipeIngredient <em>Recipe Ingredient</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Recipe Ingredient</em>'.
	 * @see recipebook.RecipeIngredient
	 * @generated
	 */
	EClass getRecipeIngredient();

	/**
	 * Returns the meta object for the attribute '{@link recipebook.RecipeIngredient#getQuantity <em>Quantity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Quantity</em>'.
	 * @see recipebook.RecipeIngredient#getQuantity()
	 * @see #getRecipeIngredient()
	 * @generated
	 */
	EAttribute getRecipeIngredient_Quantity();

	/**
	 * Returns the meta object for the attribute '{@link recipebook.RecipeIngredient#getUnit <em>Unit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Unit</em>'.
	 * @see recipebook.RecipeIngredient#getUnit()
	 * @see #getRecipeIngredient()
	 * @generated
	 */
	EAttribute getRecipeIngredient_Unit();

	/**
	 * Returns the meta object for the reference '{@link recipebook.RecipeIngredient#getIngredient <em>Ingredient</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Ingredient</em>'.
	 * @see recipebook.RecipeIngredient#getIngredient()
	 * @see #getRecipeIngredient()
	 * @generated
	 */
	EReference getRecipeIngredient_Ingredient();

	/**
	 * Returns the meta object for the '{@link recipebook.RecipeIngredient#PositiveQuantity(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Positive Quantity</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Positive Quantity</em>' operation.
	 * @see recipebook.RecipeIngredient#PositiveQuantity(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getRecipeIngredient__PositiveQuantity__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link recipebook.RecipeBook <em>Recipe Book</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Recipe Book</em>'.
	 * @see recipebook.RecipeBook
	 * @generated
	 */
	EClass getRecipeBook();

	/**
	 * Returns the meta object for the containment reference list '{@link recipebook.RecipeBook#getRecipes <em>Recipes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Recipes</em>'.
	 * @see recipebook.RecipeBook#getRecipes()
	 * @see #getRecipeBook()
	 * @generated
	 */
	EReference getRecipeBook_Recipes();

	/**
	 * Returns the meta object for the containment reference list '{@link recipebook.RecipeBook#getIngredients <em>Ingredients</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Ingredients</em>'.
	 * @see recipebook.RecipeBook#getIngredients()
	 * @see #getRecipeBook()
	 * @generated
	 */
	EReference getRecipeBook_Ingredients();

	/**
	 * Returns the meta object for the '{@link recipebook.RecipeBook#UniqueRecipeNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Unique Recipe Names</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Unique Recipe Names</em>' operation.
	 * @see recipebook.RecipeBook#UniqueRecipeNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getRecipeBook__UniqueRecipeNames__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link recipebook.RecipeBook#RecipesUseBookIngredients(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Recipes Use Book Ingredients</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Recipes Use Book Ingredients</em>' operation.
	 * @see recipebook.RecipeBook#RecipesUseBookIngredients(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getRecipeBook__RecipesUseBookIngredients__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link recipebook.RecipeBook#UniqueIngredientNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Unique Ingredient Names</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Unique Ingredient Names</em>' operation.
	 * @see recipebook.RecipeBook#UniqueIngredientNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getRecipeBook__UniqueIngredientNames__DiagnosticChain_Map();

	/**
	 * Returns the meta object for enum '{@link recipebook.Suitability <em>Suitability</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Suitability</em>'.
	 * @see recipebook.Suitability
	 * @generated
	 */
	EEnum getSuitability();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	RecipebookFactory getRecipebookFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link recipebook.impl.RecipeImpl <em>Recipe</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see recipebook.impl.RecipeImpl
		 * @see recipebook.impl.RecipebookPackageImpl#getRecipe()
		 * @generated
		 */
		EClass RECIPE = eINSTANCE.getRecipe();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RECIPE__NAME = eINSTANCE.getRecipe_Name();

		/**
		 * The meta object literal for the '<em><b>Servings</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RECIPE__SERVINGS = eINSTANCE.getRecipe_Servings();

		/**
		 * The meta object literal for the '<em><b>Time To Cook</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RECIPE__TIME_TO_COOK = eINSTANCE.getRecipe_TimeToCook();

		/**
		 * The meta object literal for the '<em><b>Instructions</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RECIPE__INSTRUCTIONS = eINSTANCE.getRecipe_Instructions();

		/**
		 * The meta object literal for the '<em><b>Ingredients</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RECIPE__INGREDIENTS = eINSTANCE.getRecipe_Ingredients();

		/**
		 * The meta object literal for the '<em><b>Carbs</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RECIPE__CARBS = eINSTANCE.getRecipe_Carbs();

		/**
		 * The meta object literal for the '<em><b>Protein</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RECIPE__PROTEIN = eINSTANCE.getRecipe_Protein();

		/**
		 * The meta object literal for the '<em><b>Fats</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RECIPE__FATS = eINSTANCE.getRecipe_Fats();

		/**
		 * The meta object literal for the '<em><b>Kcal</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RECIPE__KCAL = eINSTANCE.getRecipe_Kcal();

		/**
		 * The meta object literal for the '<em><b>Breakfast Suitability</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RECIPE__BREAKFAST_SUITABILITY = eINSTANCE.getRecipe_BreakfastSuitability();

		/**
		 * The meta object literal for the '<em><b>Lunch Suitability</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RECIPE__LUNCH_SUITABILITY = eINSTANCE.getRecipe_LunchSuitability();

		/**
		 * The meta object literal for the '<em><b>Dinner Suitability</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RECIPE__DINNER_SUITABILITY = eINSTANCE.getRecipe_DinnerSuitability();

		/**
		 * The meta object literal for the '<em><b>Vegetarian</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RECIPE__VEGETARIAN = eINSTANCE.getRecipe_Vegetarian();

		/**
		 * The meta object literal for the '<em><b>Positive Cooking Time</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation RECIPE___POSITIVE_COOKING_TIME__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getRecipe__PositiveCookingTime__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Has Ingredients</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation RECIPE___HAS_INGREDIENTS__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getRecipe__HasIngredients__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>No Duplicate Ingredients</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation RECIPE___NO_DUPLICATE_INGREDIENTS__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getRecipe__NoDuplicateIngredients__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Positive Servings</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation RECIPE___POSITIVE_SERVINGS__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getRecipe__PositiveServings__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Name Not Empty</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation RECIPE___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getRecipe__NameNotEmpty__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Non Negative Nutrition</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation RECIPE___NON_NEGATIVE_NUTRITION__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getRecipe__NonNegativeNutrition__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link recipebook.impl.IngredientImpl <em>Ingredient</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see recipebook.impl.IngredientImpl
		 * @see recipebook.impl.RecipebookPackageImpl#getIngredient()
		 * @generated
		 */
		EClass INGREDIENT = eINSTANCE.getIngredient();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INGREDIENT__NAME = eINSTANCE.getIngredient_Name();

		/**
		 * The meta object literal for the '<em><b>Category</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INGREDIENT__CATEGORY = eINSTANCE.getIngredient_Category();

		/**
		 * The meta object literal for the '<em><b>Name Not Empty</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation INGREDIENT___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getIngredient__NameNotEmpty__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link recipebook.impl.RecipeIngredientImpl <em>Recipe Ingredient</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see recipebook.impl.RecipeIngredientImpl
		 * @see recipebook.impl.RecipebookPackageImpl#getRecipeIngredient()
		 * @generated
		 */
		EClass RECIPE_INGREDIENT = eINSTANCE.getRecipeIngredient();

		/**
		 * The meta object literal for the '<em><b>Quantity</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RECIPE_INGREDIENT__QUANTITY = eINSTANCE.getRecipeIngredient_Quantity();

		/**
		 * The meta object literal for the '<em><b>Unit</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RECIPE_INGREDIENT__UNIT = eINSTANCE.getRecipeIngredient_Unit();

		/**
		 * The meta object literal for the '<em><b>Ingredient</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RECIPE_INGREDIENT__INGREDIENT = eINSTANCE.getRecipeIngredient_Ingredient();

		/**
		 * The meta object literal for the '<em><b>Positive Quantity</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation RECIPE_INGREDIENT___POSITIVE_QUANTITY__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getRecipeIngredient__PositiveQuantity__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link recipebook.impl.RecipeBookImpl <em>Recipe Book</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see recipebook.impl.RecipeBookImpl
		 * @see recipebook.impl.RecipebookPackageImpl#getRecipeBook()
		 * @generated
		 */
		EClass RECIPE_BOOK = eINSTANCE.getRecipeBook();

		/**
		 * The meta object literal for the '<em><b>Recipes</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RECIPE_BOOK__RECIPES = eINSTANCE.getRecipeBook_Recipes();

		/**
		 * The meta object literal for the '<em><b>Ingredients</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RECIPE_BOOK__INGREDIENTS = eINSTANCE.getRecipeBook_Ingredients();

		/**
		 * The meta object literal for the '<em><b>Unique Recipe Names</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation RECIPE_BOOK___UNIQUE_RECIPE_NAMES__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getRecipeBook__UniqueRecipeNames__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Recipes Use Book Ingredients</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation RECIPE_BOOK___RECIPES_USE_BOOK_INGREDIENTS__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getRecipeBook__RecipesUseBookIngredients__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Unique Ingredient Names</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation RECIPE_BOOK___UNIQUE_INGREDIENT_NAMES__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getRecipeBook__UniqueIngredientNames__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link recipebook.Suitability <em>Suitability</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see recipebook.Suitability
		 * @see recipebook.impl.RecipebookPackageImpl#getSuitability()
		 * @generated
		 */
		EEnum SUITABILITY = eINSTANCE.getSuitability();

	}

} //RecipebookPackage
