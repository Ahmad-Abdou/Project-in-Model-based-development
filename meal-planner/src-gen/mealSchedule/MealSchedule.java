/**
 */
package mealSchedule;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Meal Schedule</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link mealSchedule.MealSchedule#getWeek <em>Week</em>}</li>
 *   <li>{@link mealSchedule.MealSchedule#getMeals <em>Meals</em>}</li>
 * </ul>
 *
 * @see mealSchedule.MealSchedulePackage#getMealSchedule()
 * @model
 * @generated
 */
public interface MealSchedule extends EObject {
	/**
	 * Returns the value of the '<em><b>Week</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Week</em>' attribute.
	 * @see #setWeek(int)
	 * @see mealSchedule.MealSchedulePackage#getMealSchedule_Week()
	 * @model required="true"
	 * @generated
	 */
	int getWeek();

	/**
	 * Sets the value of the '{@link mealSchedule.MealSchedule#getWeek <em>Week</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Week</em>' attribute.
	 * @see #getWeek()
	 * @generated
	 */
	void setWeek(int value);

	/**
	 * Returns the value of the '<em><b>Meals</b></em>' containment reference list.
	 * The list contents are of type {@link mealSchedule.Meal}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Meals</em>' containment reference list.
	 * @see mealSchedule.MealSchedulePackage#getMealSchedule_Meals()
	 * @model containment="true"
	 * @generated
	 */
	EList<Meal> getMeals();

} // MealSchedule
