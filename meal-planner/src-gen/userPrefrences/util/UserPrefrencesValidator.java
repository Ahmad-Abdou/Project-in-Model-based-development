/**
 */
package userPrefrences.util;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

import userPrefrences.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see userPrefrences.UserPrefrencesPackage
 * @generated
 */
public class UserPrefrencesValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final UserPrefrencesValidator INSTANCE = new UserPrefrencesValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "userPrefrences";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Valid Cooking Time' of 'User Prefrences'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int USER_PREFRENCES__VALID_COOKING_TIME = 1;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Positive Number Of People' of 'User Prefrences'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int USER_PREFRENCES__POSITIVE_NUMBER_OF_PEOPLE = 2;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Valid Calories' of 'User Prefrences'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int USER_PREFRENCES__VALID_CALORIES = 3;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Valid Weekly Budget' of 'User Prefrences'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int USER_PREFRENCES__VALID_WEEKLY_BUDGET = 4;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Valid Days Per Week' of 'User Prefrences'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int USER_PREFRENCES__VALID_DAYS_PER_WEEK = 5;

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
	public UserPrefrencesValidator() {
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
		return UserPrefrencesPackage.eINSTANCE;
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
		case UserPrefrencesPackage.USER_PREFRENCES:
			return validateUserPrefrences((UserPrefrences) value, diagnostics, context);
		default:
			return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateUserPrefrences(UserPrefrences userPrefrences, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(userPrefrences, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(userPrefrences, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(userPrefrences, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(userPrefrences, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(userPrefrences, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(userPrefrences, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(userPrefrences, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(userPrefrences, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(userPrefrences, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateUserPrefrences_ValidDaysPerWeek(userPrefrences, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateUserPrefrences_ValidCookingTime(userPrefrences, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateUserPrefrences_PositiveNumberOfPeople(userPrefrences, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateUserPrefrences_ValidCalories(userPrefrences, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateUserPrefrences_ValidWeeklyBudget(userPrefrences, diagnostics, context);
		return result;
	}

	/**
	 * Validates the ValidDaysPerWeek constraint of '<em>User Prefrences</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateUserPrefrences_ValidDaysPerWeek(UserPrefrences userPrefrences, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return userPrefrences.ValidDaysPerWeek(diagnostics, context);
	}

	/**
	 * Validates the ValidCookingTime constraint of '<em>User Prefrences</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateUserPrefrences_ValidCookingTime(UserPrefrences userPrefrences, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return userPrefrences.ValidCookingTime(diagnostics, context);
	}

	/**
	 * Validates the PositiveNumberOfPeople constraint of '<em>User Prefrences</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateUserPrefrences_PositiveNumberOfPeople(UserPrefrences userPrefrences,
			DiagnosticChain diagnostics, Map<Object, Object> context) {
		return userPrefrences.PositiveNumberOfPeople(diagnostics, context);
	}

	/**
	 * Validates the ValidCalories constraint of '<em>User Prefrences</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateUserPrefrences_ValidCalories(UserPrefrences userPrefrences, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return userPrefrences.ValidCalories(diagnostics, context);
	}

	/**
	 * Validates the ValidWeeklyBudget constraint of '<em>User Prefrences</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateUserPrefrences_ValidWeeklyBudget(UserPrefrences userPrefrences, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return userPrefrences.ValidWeeklyBudget(diagnostics, context);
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

} //UserPrefrencesValidator
