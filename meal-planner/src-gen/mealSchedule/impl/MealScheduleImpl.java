/**
 */
package mealSchedule.impl;

import java.lang.reflect.InvocationTargetException;
import java.util.Collection;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mealSchedule.Meal;
import mealSchedule.MealSchedule;
import mealSchedule.MealSchedulePackage;

import mealSchedule.MealScheduleTables;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;
import org.eclipse.ocl.pivot.evaluation.Executor;
import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanEqualOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;
import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;
import org.eclipse.ocl.pivot.library.string.StringConcatOperation;
import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.OrderedSetValue;
import org.eclipse.ocl.pivot.values.SetValue.Accumulator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Meal Schedule</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link mealSchedule.impl.MealScheduleImpl#getWeek <em>Week</em>}</li>
 *   <li>{@link mealSchedule.impl.MealScheduleImpl#getMeals <em>Meals</em>}</li>
 * </ul>
 *
 * @generated
 */
public class MealScheduleImpl extends MinimalEObjectImpl.Container implements MealSchedule {
	/**
	 * The default value of the '{@link #getWeek() <em>Week</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWeek()
	 * @generated
	 * @ordered
	 */
	protected static final int WEEK_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getWeek() <em>Week</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWeek()
	 * @generated
	 * @ordered
	 */
	protected int week = WEEK_EDEFAULT;

	/**
	 * The cached value of the '{@link #getMeals() <em>Meals</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMeals()
	 * @generated
	 * @ordered
	 */
	protected EList<Meal> meals;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MealScheduleImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MealSchedulePackage.Literals.MEAL_SCHEDULE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getWeek() {
		return week;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setWeek(int newWeek) {
		int oldWeek = week;
		week = newWeek;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MealSchedulePackage.MEAL_SCHEDULE__WEEK, oldWeek,
					week));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Meal> getMeals() {
		if (meals == null) {
			meals = new EObjectContainmentEList<Meal>(Meal.class, this, MealSchedulePackage.MEAL_SCHEDULE__MEALS);
		}
		return meals;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean PositiveWeek(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "MealSchedule::PositiveWeek";
		try {
			/**
			 *
			 * inv PositiveWeek:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.week >= 1
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					MealSchedulePackage.Literals.MEAL_SCHEDULE___POSITIVE_WEEK__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, MealScheduleTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ int week = this.getWeek();
				final /*@NonInvalid*/ IntegerValue BOXED_week = ValueUtil.integerValueOf(week);
				final /*@NonInvalid*/ boolean result = OclComparableGreaterThanEqualOperation.INSTANCE
						.evaluate(executor, BOXED_week, MealScheduleTables.INT_1).booleanValue();
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, MealScheduleTables.INT_0)
						.booleanValue();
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
	public boolean NoDuplicateSlots(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "MealSchedule::NoDuplicateSlots";
		try {
			/**
			 *
			 * inv NoDuplicateSlots:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[1] = self.meals->isUnique(m |
			 *           m.day.concat('/')
			 *           .concat(m.mealType))
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					MealSchedulePackage.Literals.MEAL_SCHEDULE___NO_DUPLICATE_SLOTS__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, MealScheduleTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ List<Meal> meals = this.getMeals();
				final /*@NonInvalid*/ OrderedSetValue BOXED_meals = idResolver
						.createOrderedSetOfAll(MealScheduleTables.ORD_CLSSid_Meal, meals);
				/*@Thrown*/ Accumulator accumulator = ValueUtil
						.createSetAccumulatorValue(MealScheduleTables.ORD_CLSSid_Meal);
				Iterator<Object> ITERATOR_m = BOXED_meals.iterator();
				/*@NonInvalid*/ boolean result;
				while (true) {
					if (!ITERATOR_m.hasNext()) {
						result = true;
						break;
					}
					/*@NonInvalid*/ Meal m = (Meal) ITERATOR_m.next();
					/**
					 * m.day.concat('/').concat(m.mealType)
					 */
					final /*@NonInvalid*/ String day = m.getDay();
					final /*@NonInvalid*/ String concat = StringConcatOperation.INSTANCE.evaluate(day,
							MealScheduleTables.STR_quot);
					final /*@NonInvalid*/ String mealType = m.getMealType();
					final /*@NonInvalid*/ String concat_0 = StringConcatOperation.INSTANCE.evaluate(concat, mealType);
					//
					if (accumulator.includes(concat_0) == ValueUtil.TRUE_VALUE) {
						result = false;
						break; // Abort after second find
					} else {
						accumulator.add(concat_0);
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, MealScheduleTables.INT_0)
						.booleanValue();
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
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case MealSchedulePackage.MEAL_SCHEDULE__MEALS:
			return ((InternalEList<?>) getMeals()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case MealSchedulePackage.MEAL_SCHEDULE__WEEK:
			return getWeek();
		case MealSchedulePackage.MEAL_SCHEDULE__MEALS:
			return getMeals();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case MealSchedulePackage.MEAL_SCHEDULE__WEEK:
			setWeek((Integer) newValue);
			return;
		case MealSchedulePackage.MEAL_SCHEDULE__MEALS:
			getMeals().clear();
			getMeals().addAll((Collection<? extends Meal>) newValue);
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
		case MealSchedulePackage.MEAL_SCHEDULE__WEEK:
			setWeek(WEEK_EDEFAULT);
			return;
		case MealSchedulePackage.MEAL_SCHEDULE__MEALS:
			getMeals().clear();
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
		case MealSchedulePackage.MEAL_SCHEDULE__WEEK:
			return week != WEEK_EDEFAULT;
		case MealSchedulePackage.MEAL_SCHEDULE__MEALS:
			return meals != null && !meals.isEmpty();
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
		case MealSchedulePackage.MEAL_SCHEDULE___POSITIVE_WEEK__DIAGNOSTICCHAIN_MAP:
			return PositiveWeek((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case MealSchedulePackage.MEAL_SCHEDULE___NO_DUPLICATE_SLOTS__DIAGNOSTICCHAIN_MAP:
			return NoDuplicateSlots((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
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
		result.append(" (week: ");
		result.append(week);
		result.append(')');
		return result.toString();
	}

} //MealScheduleImpl
