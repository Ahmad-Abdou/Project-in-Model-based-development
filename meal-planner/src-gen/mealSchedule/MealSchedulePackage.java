/**
 */
package mealSchedule;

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
 * @see mealSchedule.MealScheduleFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore"
 * @generated
 */
public interface MealSchedulePackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "mealSchedule";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.example.org/mealSchedule";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "mealSchedule";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	MealSchedulePackage eINSTANCE = mealSchedule.impl.MealSchedulePackageImpl.init();

	/**
	 * The meta object id for the '{@link mealSchedule.impl.MealScheduleImpl <em>Meal Schedule</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mealSchedule.impl.MealScheduleImpl
	 * @see mealSchedule.impl.MealSchedulePackageImpl#getMealSchedule()
	 * @generated
	 */
	int MEAL_SCHEDULE = 0;

	/**
	 * The feature id for the '<em><b>Week</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEAL_SCHEDULE__WEEK = 0;

	/**
	 * The feature id for the '<em><b>Meals</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEAL_SCHEDULE__MEALS = 1;

	/**
	 * The number of structural features of the '<em>Meal Schedule</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEAL_SCHEDULE_FEATURE_COUNT = 2;

	/**
	 * The operation id for the '<em>Positive Week</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEAL_SCHEDULE___POSITIVE_WEEK__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>No Duplicate Slots</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEAL_SCHEDULE___NO_DUPLICATE_SLOTS__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The number of operations of the '<em>Meal Schedule</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEAL_SCHEDULE_OPERATION_COUNT = 2;

	/**
	 * The meta object id for the '{@link mealSchedule.impl.MealImpl <em>Meal</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see mealSchedule.impl.MealImpl
	 * @see mealSchedule.impl.MealSchedulePackageImpl#getMeal()
	 * @generated
	 */
	int MEAL = 1;

	/**
	 * The feature id for the '<em><b>Day</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEAL__DAY = 0;

	/**
	 * The feature id for the '<em><b>Meal Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEAL__MEAL_TYPE = 1;

	/**
	 * The feature id for the '<em><b>Servings</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEAL__SERVINGS = 2;

	/**
	 * The feature id for the '<em><b>Recipe</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEAL__RECIPE = 3;

	/**
	 * The number of structural features of the '<em>Meal</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEAL_FEATURE_COUNT = 4;

	/**
	 * The operation id for the '<em>Valid Day</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEAL___VALID_DAY__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Positive Servings</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEAL___POSITIVE_SERVINGS__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Valid Meal Type</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEAL___VALID_MEAL_TYPE__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The number of operations of the '<em>Meal</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MEAL_OPERATION_COUNT = 3;

	/**
	 * Returns the meta object for class '{@link mealSchedule.MealSchedule <em>Meal Schedule</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Meal Schedule</em>'.
	 * @see mealSchedule.MealSchedule
	 * @generated
	 */
	EClass getMealSchedule();

	/**
	 * Returns the meta object for the attribute '{@link mealSchedule.MealSchedule#getWeek <em>Week</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Week</em>'.
	 * @see mealSchedule.MealSchedule#getWeek()
	 * @see #getMealSchedule()
	 * @generated
	 */
	EAttribute getMealSchedule_Week();

	/**
	 * Returns the meta object for the containment reference list '{@link mealSchedule.MealSchedule#getMeals <em>Meals</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Meals</em>'.
	 * @see mealSchedule.MealSchedule#getMeals()
	 * @see #getMealSchedule()
	 * @generated
	 */
	EReference getMealSchedule_Meals();

	/**
	 * Returns the meta object for the '{@link mealSchedule.MealSchedule#PositiveWeek(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Positive Week</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Positive Week</em>' operation.
	 * @see mealSchedule.MealSchedule#PositiveWeek(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMealSchedule__PositiveWeek__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mealSchedule.MealSchedule#NoDuplicateSlots(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>No Duplicate Slots</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>No Duplicate Slots</em>' operation.
	 * @see mealSchedule.MealSchedule#NoDuplicateSlots(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMealSchedule__NoDuplicateSlots__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link mealSchedule.Meal <em>Meal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Meal</em>'.
	 * @see mealSchedule.Meal
	 * @generated
	 */
	EClass getMeal();

	/**
	 * Returns the meta object for the attribute '{@link mealSchedule.Meal#getDay <em>Day</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Day</em>'.
	 * @see mealSchedule.Meal#getDay()
	 * @see #getMeal()
	 * @generated
	 */
	EAttribute getMeal_Day();

	/**
	 * Returns the meta object for the attribute '{@link mealSchedule.Meal#getMealType <em>Meal Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Meal Type</em>'.
	 * @see mealSchedule.Meal#getMealType()
	 * @see #getMeal()
	 * @generated
	 */
	EAttribute getMeal_MealType();

	/**
	 * Returns the meta object for the attribute '{@link mealSchedule.Meal#getServings <em>Servings</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Servings</em>'.
	 * @see mealSchedule.Meal#getServings()
	 * @see #getMeal()
	 * @generated
	 */
	EAttribute getMeal_Servings();

	/**
	 * Returns the meta object for the reference '{@link mealSchedule.Meal#getRecipe <em>Recipe</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Recipe</em>'.
	 * @see mealSchedule.Meal#getRecipe()
	 * @see #getMeal()
	 * @generated
	 */
	EReference getMeal_Recipe();

	/**
	 * Returns the meta object for the '{@link mealSchedule.Meal#ValidDay(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Valid Day</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Valid Day</em>' operation.
	 * @see mealSchedule.Meal#ValidDay(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMeal__ValidDay__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mealSchedule.Meal#PositiveServings(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Positive Servings</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Positive Servings</em>' operation.
	 * @see mealSchedule.Meal#PositiveServings(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMeal__PositiveServings__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link mealSchedule.Meal#ValidMealType(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Valid Meal Type</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Valid Meal Type</em>' operation.
	 * @see mealSchedule.Meal#ValidMealType(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getMeal__ValidMealType__DiagnosticChain_Map();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	MealScheduleFactory getMealScheduleFactory();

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
		 * The meta object literal for the '{@link mealSchedule.impl.MealScheduleImpl <em>Meal Schedule</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mealSchedule.impl.MealScheduleImpl
		 * @see mealSchedule.impl.MealSchedulePackageImpl#getMealSchedule()
		 * @generated
		 */
		EClass MEAL_SCHEDULE = eINSTANCE.getMealSchedule();

		/**
		 * The meta object literal for the '<em><b>Week</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MEAL_SCHEDULE__WEEK = eINSTANCE.getMealSchedule_Week();

		/**
		 * The meta object literal for the '<em><b>Meals</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MEAL_SCHEDULE__MEALS = eINSTANCE.getMealSchedule_Meals();

		/**
		 * The meta object literal for the '<em><b>Positive Week</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MEAL_SCHEDULE___POSITIVE_WEEK__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getMealSchedule__PositiveWeek__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>No Duplicate Slots</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MEAL_SCHEDULE___NO_DUPLICATE_SLOTS__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getMealSchedule__NoDuplicateSlots__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link mealSchedule.impl.MealImpl <em>Meal</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see mealSchedule.impl.MealImpl
		 * @see mealSchedule.impl.MealSchedulePackageImpl#getMeal()
		 * @generated
		 */
		EClass MEAL = eINSTANCE.getMeal();

		/**
		 * The meta object literal for the '<em><b>Day</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MEAL__DAY = eINSTANCE.getMeal_Day();

		/**
		 * The meta object literal for the '<em><b>Meal Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MEAL__MEAL_TYPE = eINSTANCE.getMeal_MealType();

		/**
		 * The meta object literal for the '<em><b>Servings</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MEAL__SERVINGS = eINSTANCE.getMeal_Servings();

		/**
		 * The meta object literal for the '<em><b>Recipe</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MEAL__RECIPE = eINSTANCE.getMeal_Recipe();

		/**
		 * The meta object literal for the '<em><b>Valid Day</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MEAL___VALID_DAY__DIAGNOSTICCHAIN_MAP = eINSTANCE.getMeal__ValidDay__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Positive Servings</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MEAL___POSITIVE_SERVINGS__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getMeal__PositiveServings__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Valid Meal Type</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation MEAL___VALID_MEAL_TYPE__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getMeal__ValidMealType__DiagnosticChain_Map();

	}

} //MealSchedulePackage
