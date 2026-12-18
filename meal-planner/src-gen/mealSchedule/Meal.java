/**
 */
package mealSchedule;

import java.util.Map;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.ecore.EObject;

import recipebook.Recipe;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Meal</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link mealSchedule.Meal#getDay <em>Day</em>}</li>
 *   <li>{@link mealSchedule.Meal#getMealType <em>Meal Type</em>}</li>
 *   <li>{@link mealSchedule.Meal#getServings <em>Servings</em>}</li>
 *   <li>{@link mealSchedule.Meal#getRecipe <em>Recipe</em>}</li>
 * </ul>
 *
 * @see mealSchedule.MealSchedulePackage#getMeal()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='ValidMealType'"
 * @generated
 */
public interface Meal extends EObject {
	/**
	 * Returns the value of the '<em><b>Day</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Day</em>' attribute.
	 * @see #setDay(String)
	 * @see mealSchedule.MealSchedulePackage#getMeal_Day()
	 * @model required="true"
	 * @generated
	 */
	String getDay();

	/**
	 * Sets the value of the '{@link mealSchedule.Meal#getDay <em>Day</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Day</em>' attribute.
	 * @see #getDay()
	 * @generated
	 */
	void setDay(String value);

	/**
	 * Returns the value of the '<em><b>Meal Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Meal Type</em>' attribute.
	 * @see #setMealType(String)
	 * @see mealSchedule.MealSchedulePackage#getMeal_MealType()
	 * @model required="true"
	 * @generated
	 */
	String getMealType();

	/**
	 * Sets the value of the '{@link mealSchedule.Meal#getMealType <em>Meal Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Meal Type</em>' attribute.
	 * @see #getMealType()
	 * @generated
	 */
	void setMealType(String value);

	/**
	 * Returns the value of the '<em><b>Servings</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Servings</em>' attribute.
	 * @see #setServings(int)
	 * @see mealSchedule.MealSchedulePackage#getMeal_Servings()
	 * @model required="true"
	 * @generated
	 */
	int getServings();

	/**
	 * Sets the value of the '{@link mealSchedule.Meal#getServings <em>Servings</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Servings</em>' attribute.
	 * @see #getServings()
	 * @generated
	 */
	void setServings(int value);

	/**
	 * Returns the value of the '<em><b>Recipe</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Recipe</em>' reference.
	 * @see #setRecipe(Recipe)
	 * @see mealSchedule.MealSchedulePackage#getMeal_Recipe()
	 * @model
	 * @generated
	 */
	Recipe getRecipe();

	/**
	 * Sets the value of the '{@link mealSchedule.Meal#getRecipe <em>Recipe</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Recipe</em>' reference.
	 * @see #getRecipe()
	 * @generated
	 */
	void setRecipe(Recipe value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.day = \'Monday\' or self.day = \'Tuesday\' or self.day = \'Wednesday\' or self.day = \'Thursday\' or self.day = \'Friday\' or self.day = \'Saturday\' or self.day = \'Sunday\''"
	 * @generated
	 */
	boolean ValidDay(DiagnosticChain diagnostics, Map<Object, Object> context);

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
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.mealType = \'Breakfast\' or self.mealType = \'Lunch\' or self.mealType = \'Dinner\''"
	 * @generated
	 */
	boolean ValidMealType(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Meal
