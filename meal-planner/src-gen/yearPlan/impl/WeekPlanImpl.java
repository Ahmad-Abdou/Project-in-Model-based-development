/**
 */
package yearPlan.impl;

import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import mealSchedule.MealSchedule;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;
import org.eclipse.ocl.pivot.evaluation.Executor;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanEqualOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;
import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;
import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;
import shoppingList.ShoppingList;
import userPrefrences.UserPrefrences;
import yearPlan.WeekPlan;
import yearPlan.YearPlanPackage;
import yearPlan.YearPlanTables;

/**
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * An implementation of the model object '<em><b>WeekPlan</b></em>'.
 * @generated
 */
public class WeekPlanImpl extends MinimalEObjectImpl.Container implements WeekPlan {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int NUMBER_EDEFAULT = 0;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected int number = NUMBER_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected UserPrefrences preferences;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MealSchedule schedule;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ShoppingList shopping;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected WeekPlanImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return YearPlanPackage.Literals.WEEK_PLAN;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getNumber() {
		return number;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNumber(int newNumber) {
		int oldNumber = number;
		number = newNumber;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, YearPlanPackage.WEEK_PLAN__NUMBER, oldNumber, number));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public UserPrefrences getPreferences() {
		if (preferences != null && preferences.eIsProxy()) {
			InternalEObject oldPreferences = (InternalEObject) preferences;
			preferences = (UserPrefrences) eResolveProxy(oldPreferences);
			if (preferences != oldPreferences) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, YearPlanPackage.WEEK_PLAN__PREFERENCES, oldPreferences, preferences));
			}
		}
		return preferences;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public UserPrefrences basicGetPreferences() {
		return preferences;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPreferences(UserPrefrences newPreferences) {
		UserPrefrences oldPreferences = preferences;
		preferences = newPreferences;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, YearPlanPackage.WEEK_PLAN__PREFERENCES, oldPreferences, preferences));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MealSchedule getSchedule() {
		if (schedule != null && schedule.eIsProxy()) {
			InternalEObject oldSchedule = (InternalEObject) schedule;
			schedule = (MealSchedule) eResolveProxy(oldSchedule);
			if (schedule != oldSchedule) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, YearPlanPackage.WEEK_PLAN__SCHEDULE, oldSchedule, schedule));
			}
		}
		return schedule;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MealSchedule basicGetSchedule() {
		return schedule;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSchedule(MealSchedule newSchedule) {
		MealSchedule oldSchedule = schedule;
		schedule = newSchedule;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, YearPlanPackage.WEEK_PLAN__SCHEDULE, oldSchedule, schedule));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ShoppingList getShopping() {
		if (shopping != null && shopping.eIsProxy()) {
			InternalEObject oldShopping = (InternalEObject) shopping;
			shopping = (ShoppingList) eResolveProxy(oldShopping);
			if (shopping != oldShopping) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, YearPlanPackage.WEEK_PLAN__SHOPPING, oldShopping, shopping));
			}
		}
		return shopping;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ShoppingList basicGetShopping() {
		return shopping;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setShopping(ShoppingList newShopping) {
		ShoppingList oldShopping = shopping;
		shopping = newShopping;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, YearPlanPackage.WEEK_PLAN__SHOPPING, oldShopping, shopping));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean ValidWeekNumber(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "WeekPlan::ValidWeekNumber";
		try {
			/**
			 *
			 * inv ValidWeekNumber:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = self.number >= 1 and self.number <= 53
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, YearPlanPackage.Literals.WEEK_PLAN___VALID_WEEK_NUMBER__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, YearPlanTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ int number = this.getNumber();
				final /*@NonInvalid*/ IntegerValue BOXED_number = ValueUtil.integerValueOf(number);
				final /*@NonInvalid*/ boolean ge = OclComparableGreaterThanEqualOperation.INSTANCE.evaluate(executor, BOXED_number, YearPlanTables.INT_1).booleanValue();
				final /*@NonInvalid*/ Boolean result;
				if (!ge) {
					result = ValueUtil.FALSE_VALUE;
				} else {
					final /*@NonInvalid*/ boolean le_0 = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, BOXED_number, YearPlanTables.INT_53).booleanValue();
					if (!le_0) {
						result = ValueUtil.FALSE_VALUE;
					} else {
						result = ValueUtil.TRUE_VALUE;
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context, (Object) null, severity_0, result, YearPlanTables.INT_0).booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean ScheduleMatchesWeek(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "WeekPlan::ScheduleMatchesWeek";
		try {
			/**
			 *
			 * inv ScheduleMatchesWeek:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = self.schedule = null or self.schedule.week = self.number
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, YearPlanPackage.Literals.WEEK_PLAN___SCHEDULE_MATCHES_WEEK__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, YearPlanTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ MealSchedule schedule = this.getSchedule();
				final /*@NonInvalid*/ boolean eq = schedule == null;
				final /*@NonInvalid*/ Boolean result;
				if (eq) {
					result = ValueUtil.TRUE_VALUE;
				} else {
					final /*@NonInvalid*/ int week = schedule.getWeek();
					final /*@NonInvalid*/ IntegerValue BOXED_week = ValueUtil.integerValueOf(week);
					final /*@NonInvalid*/ int number = this.getNumber();
					final /*@NonInvalid*/ IntegerValue BOXED_number = ValueUtil.integerValueOf(number);
					final /*@NonInvalid*/ boolean eq_0 = BOXED_week.equals(BOXED_number);
					if (eq_0) {
						result = ValueUtil.TRUE_VALUE;
					} else {
						result = ValueUtil.FALSE_VALUE;
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context, (Object) null, severity_0, result, YearPlanTables.INT_0).booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean ShoppingMatchesWeek(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "WeekPlan::ShoppingMatchesWeek";
		try {
			/**
			 *
			 * inv ShoppingMatchesWeek:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = self.shopping = null or self.shopping.week = self.number
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, YearPlanPackage.Literals.WEEK_PLAN___SHOPPING_MATCHES_WEEK__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, YearPlanTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ ShoppingList shopping = this.getShopping();
				final /*@NonInvalid*/ boolean eq = shopping == null;
				final /*@NonInvalid*/ Boolean result;
				if (eq) {
					result = ValueUtil.TRUE_VALUE;
				} else {
					final /*@NonInvalid*/ int week = shopping.getWeek();
					final /*@NonInvalid*/ IntegerValue BOXED_week = ValueUtil.integerValueOf(week);
					final /*@NonInvalid*/ int number = this.getNumber();
					final /*@NonInvalid*/ IntegerValue BOXED_number = ValueUtil.integerValueOf(number);
					final /*@NonInvalid*/ boolean eq_0 = BOXED_week.equals(BOXED_number);
					if (eq_0) {
						result = ValueUtil.TRUE_VALUE;
					} else {
						result = ValueUtil.FALSE_VALUE;
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context, (Object) null, severity_0, result, YearPlanTables.INT_0).booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case YearPlanPackage.WEEK_PLAN__NUMBER:
			return getNumber();
			case YearPlanPackage.WEEK_PLAN__PREFERENCES:
			if (resolve)
				return getPreferences();
			return basicGetPreferences();
			case YearPlanPackage.WEEK_PLAN__SCHEDULE:
			if (resolve)
				return getSchedule();
			return basicGetSchedule();
			case YearPlanPackage.WEEK_PLAN__SHOPPING:
			if (resolve)
				return getShopping();
			return basicGetShopping();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case YearPlanPackage.WEEK_PLAN__NUMBER:
			setNumber((Integer) newValue);
			return;
			case YearPlanPackage.WEEK_PLAN__PREFERENCES:
			setPreferences((UserPrefrences) newValue);
			return;
			case YearPlanPackage.WEEK_PLAN__SCHEDULE:
			setSchedule((MealSchedule) newValue);
			return;
			case YearPlanPackage.WEEK_PLAN__SHOPPING:
			setShopping((ShoppingList) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case YearPlanPackage.WEEK_PLAN__NUMBER:
			setNumber(NUMBER_EDEFAULT);
			return;
			case YearPlanPackage.WEEK_PLAN__PREFERENCES:
			setPreferences((UserPrefrences) null);
			return;
			case YearPlanPackage.WEEK_PLAN__SCHEDULE:
			setSchedule((MealSchedule) null);
			return;
			case YearPlanPackage.WEEK_PLAN__SHOPPING:
			setShopping((ShoppingList) null);
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case YearPlanPackage.WEEK_PLAN__NUMBER:
			return number != NUMBER_EDEFAULT;
			case YearPlanPackage.WEEK_PLAN__PREFERENCES:
			return preferences != null;
			case YearPlanPackage.WEEK_PLAN__SCHEDULE:
			return schedule != null;
			case YearPlanPackage.WEEK_PLAN__SHOPPING:
			return shopping != null;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	@SuppressWarnings("unchecked")
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case YearPlanPackage.WEEK_PLAN___VALID_WEEK_NUMBER__DIAGNOSTICCHAIN_MAP:
			return ValidWeekNumber((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
			case YearPlanPackage.WEEK_PLAN___SCHEDULE_MATCHES_WEEK__DIAGNOSTICCHAIN_MAP:
			return ScheduleMatchesWeek((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
			case YearPlanPackage.WEEK_PLAN___SHOPPING_MATCHES_WEEK__DIAGNOSTICCHAIN_MAP:
			return ShoppingMatchesWeek((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		}
		return super.eInvoke(operationID, arguments);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (number: ");
		result.append(number);
		result.append(')');
		return result.toString();
	}

} //WeekPlanImpl
