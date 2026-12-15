/**
 */
package userPrefrences;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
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
 * @see userPrefrences.UserPrefrencesFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore"
 * @generated
 */
public interface UserPrefrencesPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "userPrefrences";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.example.org/userPrefrences";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "userPrefrences";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	UserPrefrencesPackage eINSTANCE = userPrefrences.impl.UserPrefrencesPackageImpl.init();

	/**
	 * The meta object id for the '{@link userPrefrences.impl.UserPrefrencesImpl <em>User Prefrences</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see userPrefrences.impl.UserPrefrencesImpl
	 * @see userPrefrences.impl.UserPrefrencesPackageImpl#getUserPrefrences()
	 * @generated
	 */
	int USER_PREFRENCES = 0;

	/**
	 * The feature id for the '<em><b>Number Of People</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_PREFRENCES__NUMBER_OF_PEOPLE = 0;

	/**
	 * The feature id for the '<em><b>Weekly Budget</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_PREFRENCES__WEEKLY_BUDGET = 1;

	/**
	 * The feature id for the '<em><b>Max Cooking Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_PREFRENCES__MAX_COOKING_TIME = 2;

	/**
	 * The feature id for the '<em><b>Max Kcal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_PREFRENCES__MAX_KCAL = 3;

	/**
	 * The feature id for the '<em><b>Days Per Week</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_PREFRENCES__DAYS_PER_WEEK = 4;

	/**
	 * The feature id for the '<em><b>Exclude Ingredients</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_PREFRENCES__EXCLUDE_INGREDIENTS = 5;

	/**
	 * The feature id for the '<em><b>Vegetarian Only</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_PREFRENCES__VEGETARIAN_ONLY = 6;

	/**
	 * The number of structural features of the '<em>User Prefrences</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_PREFRENCES_FEATURE_COUNT = 7;

	/**
	 * The operation id for the '<em>Valid Cooking Time</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_PREFRENCES___VALID_COOKING_TIME__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Positive Number Of People</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_PREFRENCES___POSITIVE_NUMBER_OF_PEOPLE__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Valid Calories</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_PREFRENCES___VALID_CALORIES__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The operation id for the '<em>Valid Weekly Budget</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_PREFRENCES___VALID_WEEKLY_BUDGET__DIAGNOSTICCHAIN_MAP = 3;

	/**
	 * The operation id for the '<em>Valid Days Per Week</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_PREFRENCES___VALID_DAYS_PER_WEEK__DIAGNOSTICCHAIN_MAP = 4;

	/**
	 * The number of operations of the '<em>User Prefrences</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USER_PREFRENCES_OPERATION_COUNT = 5;

	/**
	 * Returns the meta object for class '{@link userPrefrences.UserPrefrences <em>User Prefrences</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>User Prefrences</em>'.
	 * @see userPrefrences.UserPrefrences
	 * @generated
	 */
	EClass getUserPrefrences();

	/**
	 * Returns the meta object for the attribute '{@link userPrefrences.UserPrefrences#getNumberOfPeople <em>Number Of People</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Number Of People</em>'.
	 * @see userPrefrences.UserPrefrences#getNumberOfPeople()
	 * @see #getUserPrefrences()
	 * @generated
	 */
	EAttribute getUserPrefrences_NumberOfPeople();

	/**
	 * Returns the meta object for the attribute '{@link userPrefrences.UserPrefrences#getWeeklyBudget <em>Weekly Budget</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Weekly Budget</em>'.
	 * @see userPrefrences.UserPrefrences#getWeeklyBudget()
	 * @see #getUserPrefrences()
	 * @generated
	 */
	EAttribute getUserPrefrences_WeeklyBudget();

	/**
	 * Returns the meta object for the attribute '{@link userPrefrences.UserPrefrences#getMaxCookingTime <em>Max Cooking Time</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Cooking Time</em>'.
	 * @see userPrefrences.UserPrefrences#getMaxCookingTime()
	 * @see #getUserPrefrences()
	 * @generated
	 */
	EAttribute getUserPrefrences_MaxCookingTime();

	/**
	 * Returns the meta object for the attribute '{@link userPrefrences.UserPrefrences#getMaxKcal <em>Max Kcal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Kcal</em>'.
	 * @see userPrefrences.UserPrefrences#getMaxKcal()
	 * @see #getUserPrefrences()
	 * @generated
	 */
	EAttribute getUserPrefrences_MaxKcal();

	/**
	 * Returns the meta object for the attribute '{@link userPrefrences.UserPrefrences#getDaysPerWeek <em>Days Per Week</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Days Per Week</em>'.
	 * @see userPrefrences.UserPrefrences#getDaysPerWeek()
	 * @see #getUserPrefrences()
	 * @generated
	 */
	EAttribute getUserPrefrences_DaysPerWeek();

	/**
	 * Returns the meta object for the reference list '{@link userPrefrences.UserPrefrences#getExcludeIngredients <em>Exclude Ingredients</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Exclude Ingredients</em>'.
	 * @see userPrefrences.UserPrefrences#getExcludeIngredients()
	 * @see #getUserPrefrences()
	 * @generated
	 */
	EReference getUserPrefrences_ExcludeIngredients();

	/**
	 * Returns the meta object for the attribute '{@link userPrefrences.UserPrefrences#isVegetarianOnly <em>Vegetarian Only</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Vegetarian Only</em>'.
	 * @see userPrefrences.UserPrefrences#isVegetarianOnly()
	 * @see #getUserPrefrences()
	 * @generated
	 */
	EAttribute getUserPrefrences_VegetarianOnly();

	/**
	 * Returns the meta object for the '{@link userPrefrences.UserPrefrences#ValidCookingTime(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Valid Cooking Time</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Valid Cooking Time</em>' operation.
	 * @see userPrefrences.UserPrefrences#ValidCookingTime(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getUserPrefrences__ValidCookingTime__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link userPrefrences.UserPrefrences#PositiveNumberOfPeople(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Positive Number Of People</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Positive Number Of People</em>' operation.
	 * @see userPrefrences.UserPrefrences#PositiveNumberOfPeople(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getUserPrefrences__PositiveNumberOfPeople__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link userPrefrences.UserPrefrences#ValidCalories(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Valid Calories</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Valid Calories</em>' operation.
	 * @see userPrefrences.UserPrefrences#ValidCalories(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getUserPrefrences__ValidCalories__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link userPrefrences.UserPrefrences#ValidWeeklyBudget(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Valid Weekly Budget</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Valid Weekly Budget</em>' operation.
	 * @see userPrefrences.UserPrefrences#ValidWeeklyBudget(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getUserPrefrences__ValidWeeklyBudget__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link userPrefrences.UserPrefrences#ValidDaysPerWeek(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Valid Days Per Week</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Valid Days Per Week</em>' operation.
	 * @see userPrefrences.UserPrefrences#ValidDaysPerWeek(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getUserPrefrences__ValidDaysPerWeek__DiagnosticChain_Map();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	UserPrefrencesFactory getUserPrefrencesFactory();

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
		 * The meta object literal for the '{@link userPrefrences.impl.UserPrefrencesImpl <em>User Prefrences</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see userPrefrences.impl.UserPrefrencesImpl
		 * @see userPrefrences.impl.UserPrefrencesPackageImpl#getUserPrefrences()
		 * @generated
		 */
		EClass USER_PREFRENCES = eINSTANCE.getUserPrefrences();

		/**
		 * The meta object literal for the '<em><b>Number Of People</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute USER_PREFRENCES__NUMBER_OF_PEOPLE = eINSTANCE.getUserPrefrences_NumberOfPeople();

		/**
		 * The meta object literal for the '<em><b>Weekly Budget</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute USER_PREFRENCES__WEEKLY_BUDGET = eINSTANCE.getUserPrefrences_WeeklyBudget();

		/**
		 * The meta object literal for the '<em><b>Max Cooking Time</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute USER_PREFRENCES__MAX_COOKING_TIME = eINSTANCE.getUserPrefrences_MaxCookingTime();

		/**
		 * The meta object literal for the '<em><b>Max Kcal</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute USER_PREFRENCES__MAX_KCAL = eINSTANCE.getUserPrefrences_MaxKcal();

		/**
		 * The meta object literal for the '<em><b>Days Per Week</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute USER_PREFRENCES__DAYS_PER_WEEK = eINSTANCE.getUserPrefrences_DaysPerWeek();

		/**
		 * The meta object literal for the '<em><b>Exclude Ingredients</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference USER_PREFRENCES__EXCLUDE_INGREDIENTS = eINSTANCE.getUserPrefrences_ExcludeIngredients();

		/**
		 * The meta object literal for the '<em><b>Vegetarian Only</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute USER_PREFRENCES__VEGETARIAN_ONLY = eINSTANCE.getUserPrefrences_VegetarianOnly();

		/**
		 * The meta object literal for the '<em><b>Valid Cooking Time</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation USER_PREFRENCES___VALID_COOKING_TIME__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getUserPrefrences__ValidCookingTime__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Positive Number Of People</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation USER_PREFRENCES___POSITIVE_NUMBER_OF_PEOPLE__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getUserPrefrences__PositiveNumberOfPeople__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Valid Calories</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation USER_PREFRENCES___VALID_CALORIES__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getUserPrefrences__ValidCalories__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Valid Weekly Budget</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation USER_PREFRENCES___VALID_WEEKLY_BUDGET__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getUserPrefrences__ValidWeeklyBudget__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Valid Days Per Week</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation USER_PREFRENCES___VALID_DAYS_PER_WEEK__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getUserPrefrences__ValidDaysPerWeek__DiagnosticChain_Map();

	}

} //UserPrefrencesPackage
