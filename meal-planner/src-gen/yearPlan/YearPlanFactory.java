/**
 */
package yearPlan;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @see yearPlan.YearPlanPackage
 * @generated
 */
public interface YearPlanFactory extends EFactory {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	YearPlanFactory eINSTANCE = yearPlan.impl.YearPlanFactoryImpl.init();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	YearPlan createYearPlan();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	WeekPlan createWeekPlan();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	YearPlanPackage getYearPlanPackage();

} //YearPlanFactory
