/**
 */
package yearPlan.util;

import java.util.Map;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.util.EObjectValidator;
import yearPlan.*;

/**
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @see yearPlan.YearPlanPackage
 * @generated
 */
public class YearPlanValidator extends EObjectValidator {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final YearPlanValidator INSTANCE = new YearPlanValidator();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "yearPlan";

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int YEAR_PLAN__POSITIVE_YEAR = 1;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int YEAR_PLAN__UNIQUE_WEEK_NUMBERS = 2;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int WEEK_PLAN__VALID_WEEK_NUMBER = 3;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int WEEK_PLAN__SCHEDULE_MATCHES_WEEK = 4;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int WEEK_PLAN__SHOPPING_MATCHES_WEEK = 5;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 5;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public YearPlanValidator() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
		return YearPlanPackage.eINSTANCE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics, Map<Object, Object> context) {
		switch (classifierID) {
			case YearPlanPackage.YEAR_PLAN:
			return validateYearPlan((YearPlan) value, diagnostics, context);
			case YearPlanPackage.WEEK_PLAN:
			return validateWeekPlan((WeekPlan) value, diagnostics, context);
			default:
			return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateYearPlan(YearPlan yearPlan, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(yearPlan, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(yearPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(yearPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(yearPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(yearPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(yearPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(yearPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(yearPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(yearPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateYearPlan_PositiveYear(yearPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateYearPlan_UniqueWeekNumbers(yearPlan, diagnostics, context);
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateYearPlan_PositiveYear(YearPlan yearPlan, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return yearPlan.PositiveYear(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateYearPlan_UniqueWeekNumbers(YearPlan yearPlan, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return yearPlan.UniqueWeekNumbers(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateWeekPlan(WeekPlan weekPlan, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(weekPlan, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(weekPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(weekPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(weekPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(weekPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(weekPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(weekPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(weekPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(weekPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateWeekPlan_ValidWeekNumber(weekPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateWeekPlan_ScheduleMatchesWeek(weekPlan, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateWeekPlan_ShoppingMatchesWeek(weekPlan, diagnostics, context);
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateWeekPlan_ValidWeekNumber(WeekPlan weekPlan, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return weekPlan.ValidWeekNumber(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateWeekPlan_ScheduleMatchesWeek(WeekPlan weekPlan, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return weekPlan.ScheduleMatchesWeek(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateWeekPlan_ShoppingMatchesWeek(WeekPlan weekPlan, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return weekPlan.ShoppingMatchesWeek(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		return super.getResourceLocator();
	}

} //YearPlanValidator
