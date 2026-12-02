/**
 */
package mealSchedule;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see mealSchedule.MealSchedulePackage
 * @generated
 */
public interface MealScheduleFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	MealScheduleFactory eINSTANCE = mealSchedule.impl.MealScheduleFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Meal Schedule</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Meal Schedule</em>'.
	 * @generated
	 */
	MealSchedule createMealSchedule();

	/**
	 * Returns a new object of class '<em>Meal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Meal</em>'.
	 * @generated
	 */
	Meal createMeal();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	MealSchedulePackage getMealSchedulePackage();

} //MealScheduleFactory
