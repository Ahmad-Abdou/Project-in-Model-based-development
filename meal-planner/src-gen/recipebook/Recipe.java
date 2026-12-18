/**
 */
package recipebook;

import java.util.Map;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Recipe</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link recipebook.Recipe#getName <em>Name</em>}</li>
 *   <li>{@link recipebook.Recipe#getServings <em>Servings</em>}</li>
 *   <li>{@link recipebook.Recipe#getTimeToCook <em>Time To Cook</em>}</li>
 *   <li>{@link recipebook.Recipe#getInstructions <em>Instructions</em>}</li>
 *   <li>{@link recipebook.Recipe#getIngredients <em>Ingredients</em>}</li>
 *   <li>{@link recipebook.Recipe#getCarbs <em>Carbs</em>}</li>
 *   <li>{@link recipebook.Recipe#getProtein <em>Protein</em>}</li>
 *   <li>{@link recipebook.Recipe#getFats <em>Fats</em>}</li>
 *   <li>{@link recipebook.Recipe#getKcal <em>Kcal</em>}</li>
 *   <li>{@link recipebook.Recipe#getBreakfastSuitability <em>Breakfast Suitability</em>}</li>
 *   <li>{@link recipebook.Recipe#getLunchSuitability <em>Lunch Suitability</em>}</li>
 *   <li>{@link recipebook.Recipe#getDinnerSuitability <em>Dinner Suitability</em>}</li>
 *   <li>{@link recipebook.Recipe#isVegetarian <em>Vegetarian</em>}</li>
 * </ul>
 *
 * @see recipebook.RecipebookPackage#getRecipe()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='NonNegativeNutrition'"
 * @generated
 */
public interface Recipe extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see recipebook.RecipebookPackage#getRecipe_Name()
	 * @model required="true"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link recipebook.Recipe#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Servings</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Servings</em>' attribute.
	 * @see #setServings(int)
	 * @see recipebook.RecipebookPackage#getRecipe_Servings()
	 * @model required="true"
	 * @generated
	 */
	int getServings();

	/**
	 * Sets the value of the '{@link recipebook.Recipe#getServings <em>Servings</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Servings</em>' attribute.
	 * @see #getServings()
	 * @generated
	 */
	void setServings(int value);

	/**
	 * Returns the value of the '<em><b>Time To Cook</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Time To Cook</em>' attribute.
	 * @see #setTimeToCook(int)
	 * @see recipebook.RecipebookPackage#getRecipe_TimeToCook()
	 * @model required="true"
	 * @generated
	 */
	int getTimeToCook();

	/**
	 * Sets the value of the '{@link recipebook.Recipe#getTimeToCook <em>Time To Cook</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Time To Cook</em>' attribute.
	 * @see #getTimeToCook()
	 * @generated
	 */
	void setTimeToCook(int value);

	/**
	 * Returns the value of the '<em><b>Instructions</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Instructions</em>' attribute.
	 * @see #setInstructions(String)
	 * @see recipebook.RecipebookPackage#getRecipe_Instructions()
	 * @model required="true"
	 * @generated
	 */
	String getInstructions();

	/**
	 * Sets the value of the '{@link recipebook.Recipe#getInstructions <em>Instructions</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Instructions</em>' attribute.
	 * @see #getInstructions()
	 * @generated
	 */
	void setInstructions(String value);

	/**
	 * Returns the value of the '<em><b>Ingredients</b></em>' containment reference list.
	 * The list contents are of type {@link recipebook.RecipeIngredient}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ingredients</em>' containment reference list.
	 * @see recipebook.RecipebookPackage#getRecipe_Ingredients()
	 * @model containment="true"
	 * @generated
	 */
	EList<RecipeIngredient> getIngredients();

	/**
	 * Returns the value of the '<em><b>Carbs</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Carbs</em>' attribute.
	 * @see #setCarbs(Double)
	 * @see recipebook.RecipebookPackage#getRecipe_Carbs()
	 * @model
	 * @generated
	 */
	Double getCarbs();

	/**
	 * Sets the value of the '{@link recipebook.Recipe#getCarbs <em>Carbs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Carbs</em>' attribute.
	 * @see #getCarbs()
	 * @generated
	 */
	void setCarbs(Double value);

	/**
	 * Returns the value of the '<em><b>Protein</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Protein</em>' attribute.
	 * @see #setProtein(Double)
	 * @see recipebook.RecipebookPackage#getRecipe_Protein()
	 * @model
	 * @generated
	 */
	Double getProtein();

	/**
	 * Sets the value of the '{@link recipebook.Recipe#getProtein <em>Protein</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Protein</em>' attribute.
	 * @see #getProtein()
	 * @generated
	 */
	void setProtein(Double value);

	/**
	 * Returns the value of the '<em><b>Fats</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Fats</em>' attribute.
	 * @see #setFats(Double)
	 * @see recipebook.RecipebookPackage#getRecipe_Fats()
	 * @model
	 * @generated
	 */
	Double getFats();

	/**
	 * Sets the value of the '{@link recipebook.Recipe#getFats <em>Fats</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Fats</em>' attribute.
	 * @see #getFats()
	 * @generated
	 */
	void setFats(Double value);

	/**
	 * Returns the value of the '<em><b>Kcal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Kcal</em>' attribute.
	 * @see #setKcal(Double)
	 * @see recipebook.RecipebookPackage#getRecipe_Kcal()
	 * @model
	 * @generated
	 */
	Double getKcal();

	/**
	 * Sets the value of the '{@link recipebook.Recipe#getKcal <em>Kcal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Kcal</em>' attribute.
	 * @see #getKcal()
	 * @generated
	 */
	void setKcal(Double value);

	/**
	 * Returns the value of the '<em><b>Breakfast Suitability</b></em>' attribute.
	 * The default value is <code>"SO_SO"</code>.
	 * The literals are from the enumeration {@link recipebook.Suitability}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Breakfast Suitability</em>' attribute.
	 * @see recipebook.Suitability
	 * @see #setBreakfastSuitability(Suitability)
	 * @see recipebook.RecipebookPackage#getRecipe_BreakfastSuitability()
	 * @model default="SO_SO"
	 * @generated
	 */
	Suitability getBreakfastSuitability();

	/**
	 * Sets the value of the '{@link recipebook.Recipe#getBreakfastSuitability <em>Breakfast Suitability</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Breakfast Suitability</em>' attribute.
	 * @see recipebook.Suitability
	 * @see #getBreakfastSuitability()
	 * @generated
	 */
	void setBreakfastSuitability(Suitability value);

	/**
	 * Returns the value of the '<em><b>Lunch Suitability</b></em>' attribute.
	 * The default value is <code>"SO_SO"</code>.
	 * The literals are from the enumeration {@link recipebook.Suitability}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Lunch Suitability</em>' attribute.
	 * @see recipebook.Suitability
	 * @see #setLunchSuitability(Suitability)
	 * @see recipebook.RecipebookPackage#getRecipe_LunchSuitability()
	 * @model default="SO_SO"
	 * @generated
	 */
	Suitability getLunchSuitability();

	/**
	 * Sets the value of the '{@link recipebook.Recipe#getLunchSuitability <em>Lunch Suitability</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Lunch Suitability</em>' attribute.
	 * @see recipebook.Suitability
	 * @see #getLunchSuitability()
	 * @generated
	 */
	void setLunchSuitability(Suitability value);

	/**
	 * Returns the value of the '<em><b>Dinner Suitability</b></em>' attribute.
	 * The default value is <code>"SO_SO"</code>.
	 * The literals are from the enumeration {@link recipebook.Suitability}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Dinner Suitability</em>' attribute.
	 * @see recipebook.Suitability
	 * @see #setDinnerSuitability(Suitability)
	 * @see recipebook.RecipebookPackage#getRecipe_DinnerSuitability()
	 * @model default="SO_SO"
	 * @generated
	 */
	Suitability getDinnerSuitability();

	/**
	 * Sets the value of the '{@link recipebook.Recipe#getDinnerSuitability <em>Dinner Suitability</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Dinner Suitability</em>' attribute.
	 * @see recipebook.Suitability
	 * @see #getDinnerSuitability()
	 * @generated
	 */
	void setDinnerSuitability(Suitability value);

	/**
	 * Returns the value of the '<em><b>Vegetarian</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Vegetarian</em>' attribute.
	 * @see #setVegetarian(boolean)
	 * @see recipebook.RecipebookPackage#getRecipe_Vegetarian()
	 * @model
	 * @generated
	 */
	boolean isVegetarian();

	/**
	 * Sets the value of the '{@link recipebook.Recipe#isVegetarian <em>Vegetarian</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Vegetarian</em>' attribute.
	 * @see #isVegetarian()
	 * @generated
	 */
	void setVegetarian(boolean value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.timeToCook &gt; 0'"
	 * @generated
	 */
	boolean PositiveCookingTime(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.ingredients-&gt;notEmpty()'"
	 * @generated
	 */
	boolean HasIngredients(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.ingredients-&gt;isUnique(ingredient)'"
	 * @generated
	 */
	boolean NoDuplicateIngredients(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.servings &gt; 0'"
	 * @generated
	 */
	boolean PositiveServings(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.name.size() &gt; 0'"
	 * @generated
	 */
	boolean NameNotEmpty(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='(self.carbs = null or self.carbs &gt;= 0) and (self.protein = null or self.protein &gt;= 0) and (self.fats = null or self.fats &gt;= 0) and (self.kcal = null or self.kcal &gt;= 0)'"
	 * @generated
	 */
	boolean NonNegativeNutrition(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Recipe
