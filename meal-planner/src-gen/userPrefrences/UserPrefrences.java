/**
 */
package userPrefrences;

import java.util.Map;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

import recipebook.Ingredient;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>User Prefrences</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link userPrefrences.UserPrefrences#getNumberOfPeople <em>Number Of People</em>}</li>
 *   <li>{@link userPrefrences.UserPrefrences#getWeeklyBudget <em>Weekly Budget</em>}</li>
 *   <li>{@link userPrefrences.UserPrefrences#getMaxCookingTime <em>Max Cooking Time</em>}</li>
 *   <li>{@link userPrefrences.UserPrefrences#getMaxKcal <em>Max Kcal</em>}</li>
 *   <li>{@link userPrefrences.UserPrefrences#getDaysPerWeek <em>Days Per Week</em>}</li>
 *   <li>{@link userPrefrences.UserPrefrences#getExcludeIngredients <em>Exclude Ingredients</em>}</li>
 *   <li>{@link userPrefrences.UserPrefrences#isVegetarianOnly <em>Vegetarian Only</em>}</li>
 * </ul>
 *
 * @see userPrefrences.UserPrefrencesPackage#getUserPrefrences()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='ValidDaysPerWeek'"
 * @generated
 */
public interface UserPrefrences extends EObject {
	/**
	 * Returns the value of the '<em><b>Number Of People</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Number Of People</em>' attribute.
	 * @see #setNumberOfPeople(int)
	 * @see userPrefrences.UserPrefrencesPackage#getUserPrefrences_NumberOfPeople()
	 * @model required="true"
	 * @generated
	 */
	int getNumberOfPeople();

	/**
	 * Sets the value of the '{@link userPrefrences.UserPrefrences#getNumberOfPeople <em>Number Of People</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Number Of People</em>' attribute.
	 * @see #getNumberOfPeople()
	 * @generated
	 */
	void setNumberOfPeople(int value);

	/**
	 * Returns the value of the '<em><b>Weekly Budget</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Weekly Budget</em>' attribute.
	 * @see #setWeeklyBudget(double)
	 * @see userPrefrences.UserPrefrencesPackage#getUserPrefrences_WeeklyBudget()
	 * @model required="true"
	 * @generated
	 */
	double getWeeklyBudget();

	/**
	 * Sets the value of the '{@link userPrefrences.UserPrefrences#getWeeklyBudget <em>Weekly Budget</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Weekly Budget</em>' attribute.
	 * @see #getWeeklyBudget()
	 * @generated
	 */
	void setWeeklyBudget(double value);

	/**
	 * Returns the value of the '<em><b>Max Cooking Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Max Cooking Time</em>' attribute.
	 * @see #setMaxCookingTime(int)
	 * @see userPrefrences.UserPrefrencesPackage#getUserPrefrences_MaxCookingTime()
	 * @model required="true"
	 * @generated
	 */
	int getMaxCookingTime();

	/**
	 * Sets the value of the '{@link userPrefrences.UserPrefrences#getMaxCookingTime <em>Max Cooking Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max Cooking Time</em>' attribute.
	 * @see #getMaxCookingTime()
	 * @generated
	 */
	void setMaxCookingTime(int value);

	/**
	 * Returns the value of the '<em><b>Max Kcal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Max Kcal</em>' attribute.
	 * @see #setMaxKcal(Double)
	 * @see userPrefrences.UserPrefrencesPackage#getUserPrefrences_MaxKcal()
	 * @model
	 * @generated
	 */
	Double getMaxKcal();

	/**
	 * Sets the value of the '{@link userPrefrences.UserPrefrences#getMaxKcal <em>Max Kcal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max Kcal</em>' attribute.
	 * @see #getMaxKcal()
	 * @generated
	 */
	void setMaxKcal(Double value);

	/**
	 * Returns the value of the '<em><b>Days Per Week</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Days Per Week</em>' attribute.
	 * @see #setDaysPerWeek(int)
	 * @see userPrefrences.UserPrefrencesPackage#getUserPrefrences_DaysPerWeek()
	 * @model required="true"
	 * @generated
	 */
	int getDaysPerWeek();

	/**
	 * Sets the value of the '{@link userPrefrences.UserPrefrences#getDaysPerWeek <em>Days Per Week</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Days Per Week</em>' attribute.
	 * @see #getDaysPerWeek()
	 * @generated
	 */
	void setDaysPerWeek(int value);

	/**
	 * Returns the value of the '<em><b>Exclude Ingredients</b></em>' reference list.
	 * The list contents are of type {@link recipebook.Ingredient}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Exclude Ingredients</em>' reference list.
	 * @see userPrefrences.UserPrefrencesPackage#getUserPrefrences_ExcludeIngredients()
	 * @model
	 * @generated
	 */
	EList<Ingredient> getExcludeIngredients();

	/**
	 * Returns the value of the '<em><b>Vegetarian Only</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Vegetarian Only</em>' attribute.
	 * @see #setVegetarianOnly(boolean)
	 * @see userPrefrences.UserPrefrencesPackage#getUserPrefrences_VegetarianOnly()
	 * @model required="true"
	 * @generated
	 */
	boolean isVegetarianOnly();

	/**
	 * Sets the value of the '{@link userPrefrences.UserPrefrences#isVegetarianOnly <em>Vegetarian Only</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Vegetarian Only</em>' attribute.
	 * @see #isVegetarianOnly()
	 * @generated
	 */
	void setVegetarianOnly(boolean value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.maxCookingTime &gt;= 0'"
	 * @generated
	 */
	boolean ValidCookingTime(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.numberOfPeople &gt; 0'"
	 * @generated
	 */
	boolean PositiveNumberOfPeople(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.maxKcal = null or self.maxKcal &gt;= 0'"
	 * @generated
	 */
	boolean ValidCalories(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.weeklyBudget &gt;= 0'"
	 * @generated
	 */
	boolean ValidWeeklyBudget(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.daysPerWeek &gt;= 1 and self.daysPerWeek &lt;= 7'"
	 * @generated
	 */
	boolean ValidDaysPerWeek(DiagnosticChain diagnostics, Map<Object, Object> context);

} // UserPrefrences
