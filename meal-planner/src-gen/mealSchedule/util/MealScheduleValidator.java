/**
 */
package mealSchedule.util;

import java.util.Map;

import mealSchedule.*;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see mealSchedule.MealSchedulePackage
 * @generated
 */
public class MealScheduleValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final MealScheduleValidator INSTANCE = new MealScheduleValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "mealSchedule";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Positive Week' of 'Meal Schedule'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MEAL_SCHEDULE__POSITIVE_WEEK = 1;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'No Duplicate Slots' of 'Meal Schedule'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MEAL_SCHEDULE__NO_DUPLICATE_SLOTS = 2;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Valid Day' of 'Meal'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MEAL__VALID_DAY = 3;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Positive Servings' of 'Meal'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MEAL__POSITIVE_SERVINGS = 4;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Valid Meal Type' of 'Meal'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int MEAL__VALID_MEAL_TYPE = 5;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 5;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MealScheduleValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
		return MealSchedulePackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		switch (classifierID) {
		case MealSchedulePackage.MEAL_SCHEDULE:
			return validateMealSchedule((MealSchedule) value, diagnostics, context);
		case MealSchedulePackage.MEAL:
			return validateMeal((Meal) value, diagnostics, context);
		default:
			return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMealSchedule(MealSchedule mealSchedule, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(mealSchedule, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(mealSchedule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(mealSchedule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(mealSchedule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(mealSchedule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(mealSchedule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(mealSchedule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(mealSchedule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(mealSchedule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateMealSchedule_NoDuplicateSlots(mealSchedule, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateMealSchedule_PositiveWeek(mealSchedule, diagnostics, context);
		return result;
	}

	/**
	 * Validates the NoDuplicateSlots constraint of '<em>Meal Schedule</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMealSchedule_NoDuplicateSlots(MealSchedule mealSchedule, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return mealSchedule.NoDuplicateSlots(diagnostics, context);
	}

	/**
	 * Validates the PositiveWeek constraint of '<em>Meal Schedule</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMealSchedule_PositiveWeek(MealSchedule mealSchedule, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return mealSchedule.PositiveWeek(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMeal(Meal meal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(meal, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(meal, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(meal, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(meal, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(meal, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(meal, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(meal, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(meal, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(meal, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateMeal_ValidMealType(meal, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateMeal_ValidDay(meal, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateMeal_PositiveServings(meal, diagnostics, context);
		return result;
	}

	/**
	 * Validates the ValidMealType constraint of '<em>Meal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMeal_ValidMealType(Meal meal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return meal.ValidMealType(diagnostics, context);
	}

	/**
	 * Validates the ValidDay constraint of '<em>Meal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMeal_ValidDay(Meal meal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return meal.ValidDay(diagnostics, context);
	}

	/**
	 * Validates the PositiveServings constraint of '<em>Meal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMeal_PositiveServings(Meal meal, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return meal.PositiveServings(diagnostics, context);
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //MealScheduleValidator
