/**
 */
package yearPlan;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @see yearPlan.YearPlanFactory
 * @model kind="package"
 * @generated
 */
public interface YearPlanPackage extends EPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "yearPlan";

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.example.org/yearPlan";

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "yearPlan";

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	YearPlanPackage eINSTANCE = yearPlan.impl.YearPlanPackageImpl.init();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	int YEAR_PLAN = 0;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	int YEAR_PLAN__YEAR = 0;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	int YEAR_PLAN__WEEKS = 1;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	int YEAR_PLAN_FEATURE_COUNT = 2;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	int YEAR_PLAN___POSITIVE_YEAR__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	int YEAR_PLAN___UNIQUE_WEEK_NUMBERS__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	int YEAR_PLAN_OPERATION_COUNT = 2;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	int WEEK_PLAN = 1;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	int WEEK_PLAN__NUMBER = 0;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	int WEEK_PLAN__PREFERENCES = 1;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	int WEEK_PLAN__SCHEDULE = 2;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	int WEEK_PLAN__SHOPPING = 3;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	int WEEK_PLAN_FEATURE_COUNT = 4;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	int WEEK_PLAN___VALID_WEEK_NUMBER__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	int WEEK_PLAN___SCHEDULE_MATCHES_WEEK__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	int WEEK_PLAN___SHOPPING_MATCHES_WEEK__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	int WEEK_PLAN_OPERATION_COUNT = 3;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	EClass getYearPlan();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	EAttribute getYearPlan_Year();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	EReference getYearPlan_Weeks();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	EOperation getYearPlan__PositiveYear__DiagnosticChain_Map();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	EOperation getYearPlan__UniqueWeekNumbers__DiagnosticChain_Map();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	EClass getWeekPlan();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	EAttribute getWeekPlan_Number();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	EReference getWeekPlan_Preferences();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	EReference getWeekPlan_Schedule();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	EReference getWeekPlan_Shopping();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	EOperation getWeekPlan__ValidWeekNumber__DiagnosticChain_Map();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	EOperation getWeekPlan__ScheduleMatchesWeek__DiagnosticChain_Map();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	EOperation getWeekPlan__ShoppingMatchesWeek__DiagnosticChain_Map();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	YearPlanFactory getYearPlanFactory();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EClass YEAR_PLAN = eINSTANCE.getYearPlan();

		/**
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute YEAR_PLAN__YEAR = eINSTANCE.getYearPlan_Year();

		/**
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference YEAR_PLAN__WEEKS = eINSTANCE.getYearPlan_Weeks();

		/**
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation YEAR_PLAN___POSITIVE_YEAR__DIAGNOSTICCHAIN_MAP = eINSTANCE.getYearPlan__PositiveYear__DiagnosticChain_Map();

		/**
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation YEAR_PLAN___UNIQUE_WEEK_NUMBERS__DIAGNOSTICCHAIN_MAP = eINSTANCE.getYearPlan__UniqueWeekNumbers__DiagnosticChain_Map();

		/**
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EClass WEEK_PLAN = eINSTANCE.getWeekPlan();

		/**
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute WEEK_PLAN__NUMBER = eINSTANCE.getWeekPlan_Number();

		/**
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference WEEK_PLAN__PREFERENCES = eINSTANCE.getWeekPlan_Preferences();

		/**
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference WEEK_PLAN__SCHEDULE = eINSTANCE.getWeekPlan_Schedule();

		/**
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference WEEK_PLAN__SHOPPING = eINSTANCE.getWeekPlan_Shopping();

		/**
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation WEEK_PLAN___VALID_WEEK_NUMBER__DIAGNOSTICCHAIN_MAP = eINSTANCE.getWeekPlan__ValidWeekNumber__DiagnosticChain_Map();

		/**
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation WEEK_PLAN___SCHEDULE_MATCHES_WEEK__DIAGNOSTICCHAIN_MAP = eINSTANCE.getWeekPlan__ScheduleMatchesWeek__DiagnosticChain_Map();

		/**
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation WEEK_PLAN___SHOPPING_MATCHES_WEEK__DIAGNOSTICCHAIN_MAP = eINSTANCE.getWeekPlan__ShoppingMatchesWeek__DiagnosticChain_Map();

	}

} //YearPlanPackage
