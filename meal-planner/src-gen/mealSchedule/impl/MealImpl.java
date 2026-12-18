/**
 */
package mealSchedule.impl;

import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import mealSchedule.Meal;
import mealSchedule.MealSchedulePackage;

import mealSchedule.MealScheduleTables;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.ocl.pivot.evaluation.Executor;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;
import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;
import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;
import recipebook.Recipe;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Meal</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link mealSchedule.impl.MealImpl#getDay <em>Day</em>}</li>
 *   <li>{@link mealSchedule.impl.MealImpl#getMealType <em>Meal Type</em>}</li>
 *   <li>{@link mealSchedule.impl.MealImpl#getServings <em>Servings</em>}</li>
 *   <li>{@link mealSchedule.impl.MealImpl#getRecipe <em>Recipe</em>}</li>
 * </ul>
 *
 * @generated
 */
public class MealImpl extends MinimalEObjectImpl.Container implements Meal {
	/**
	 * The default value of the '{@link #getDay() <em>Day</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDay()
	 * @generated
	 * @ordered
	 */
	protected static final String DAY_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getDay() <em>Day</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDay()
	 * @generated
	 * @ordered
	 */
	protected String day = DAY_EDEFAULT;

	/**
	 * The default value of the '{@link #getMealType() <em>Meal Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMealType()
	 * @generated
	 * @ordered
	 */
	protected static final String MEAL_TYPE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getMealType() <em>Meal Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMealType()
	 * @generated
	 * @ordered
	 */
	protected String mealType = MEAL_TYPE_EDEFAULT;

	/**
	 * The default value of the '{@link #getServings() <em>Servings</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getServings()
	 * @generated
	 * @ordered
	 */
	protected static final int SERVINGS_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getServings() <em>Servings</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getServings()
	 * @generated
	 * @ordered
	 */
	protected int servings = SERVINGS_EDEFAULT;

	/**
	 * The cached value of the '{@link #getRecipe() <em>Recipe</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRecipe()
	 * @generated
	 * @ordered
	 */
	protected Recipe recipe;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MealImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MealSchedulePackage.Literals.MEAL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getDay() {
		return day;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDay(String newDay) {
		String oldDay = day;
		day = newDay;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MealSchedulePackage.MEAL__DAY, oldDay, day));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getMealType() {
		return mealType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMealType(String newMealType) {
		String oldMealType = mealType;
		mealType = newMealType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MealSchedulePackage.MEAL__MEAL_TYPE, oldMealType,
					mealType));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getServings() {
		return servings;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setServings(int newServings) {
		int oldServings = servings;
		servings = newServings;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MealSchedulePackage.MEAL__SERVINGS, oldServings,
					servings));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Recipe getRecipe() {
		if (recipe != null && recipe.eIsProxy()) {
			InternalEObject oldRecipe = (InternalEObject) recipe;
			recipe = (Recipe) eResolveProxy(oldRecipe);
			if (recipe != oldRecipe) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, MealSchedulePackage.MEAL__RECIPE,
							oldRecipe, recipe));
			}
		}
		return recipe;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Recipe basicGetRecipe() {
		return recipe;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRecipe(Recipe newRecipe) {
		Recipe oldRecipe = recipe;
		recipe = newRecipe;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MealSchedulePackage.MEAL__RECIPE, oldRecipe, recipe));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean ValidDay(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Meal::ValidDay";
		try {
			/**
			 *
			 * inv ValidDay:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = self.day = 'Monday' or self.day = 'Tuesday' or self.day = 'Wednesday' or self.day = 'Thursday' or self.day = 'Friday' or self.day = 'Saturday' or self.day = 'Sunday'
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					MealSchedulePackage.Literals.MEAL___VALID_DAY__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, MealScheduleTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ String day_5 = this.getDay();
					/*@Caught*/ Object CAUGHT_or_3;
					try {
						/*@Caught*/ Object CAUGHT_or_2;
						try {
							/*@Caught*/ Object CAUGHT_or_1;
							try {
								/*@Caught*/ Object CAUGHT_or_0;
								try {
									final /*@NonInvalid*/ boolean eq = day_5.equals(MealScheduleTables.STR_Monday);
									final /*@NonInvalid*/ Boolean or;
									if (eq) {
										or = ValueUtil.TRUE_VALUE;
									} else {
										final /*@NonInvalid*/ boolean eq_0 = day_5
												.equals(MealScheduleTables.STR_Tuesday);
										if (eq_0) {
											or = ValueUtil.TRUE_VALUE;
										} else {
											or = ValueUtil.FALSE_VALUE;
										}
									}
									final /*@Thrown*/ Boolean or_0;
									if (or == ValueUtil.TRUE_VALUE) {
										or_0 = ValueUtil.TRUE_VALUE;
									} else {
										final /*@NonInvalid*/ boolean eq_1 = day_5
												.equals(MealScheduleTables.STR_Wednesday);
										if (eq_1) {
											or_0 = ValueUtil.TRUE_VALUE;
										} else {
											if (or == null) {
												or_0 = null;
											} else {
												or_0 = ValueUtil.FALSE_VALUE;
											}
										}
									}
									CAUGHT_or_0 = or_0;
								} catch (Exception e) {
									CAUGHT_or_0 = ValueUtil.createInvalidValue(e);
								}
								final /*@Thrown*/ Boolean or_1;
								if (CAUGHT_or_0 == ValueUtil.TRUE_VALUE) {
									or_1 = ValueUtil.TRUE_VALUE;
								} else {
									final /*@NonInvalid*/ boolean eq_2 = day_5.equals(MealScheduleTables.STR_Thursday);
									if (eq_2) {
										or_1 = ValueUtil.TRUE_VALUE;
									} else {
										if (CAUGHT_or_0 instanceof InvalidValueException) {
											throw (InvalidValueException) CAUGHT_or_0;
										}
										if (CAUGHT_or_0 == null) {
											or_1 = null;
										} else {
											or_1 = ValueUtil.FALSE_VALUE;
										}
									}
								}
								CAUGHT_or_1 = or_1;
							} catch (Exception e) {
								CAUGHT_or_1 = ValueUtil.createInvalidValue(e);
							}
							final /*@Thrown*/ Boolean or_2;
							if (CAUGHT_or_1 == ValueUtil.TRUE_VALUE) {
								or_2 = ValueUtil.TRUE_VALUE;
							} else {
								final /*@NonInvalid*/ boolean eq_3 = day_5.equals(MealScheduleTables.STR_Friday);
								if (eq_3) {
									or_2 = ValueUtil.TRUE_VALUE;
								} else {
									if (CAUGHT_or_1 instanceof InvalidValueException) {
										throw (InvalidValueException) CAUGHT_or_1;
									}
									if (CAUGHT_or_1 == null) {
										or_2 = null;
									} else {
										or_2 = ValueUtil.FALSE_VALUE;
									}
								}
							}
							CAUGHT_or_2 = or_2;
						} catch (Exception e) {
							CAUGHT_or_2 = ValueUtil.createInvalidValue(e);
						}
						final /*@Thrown*/ Boolean or_3;
						if (CAUGHT_or_2 == ValueUtil.TRUE_VALUE) {
							or_3 = ValueUtil.TRUE_VALUE;
						} else {
							final /*@NonInvalid*/ boolean eq_4 = day_5.equals(MealScheduleTables.STR_Saturday);
							if (eq_4) {
								or_3 = ValueUtil.TRUE_VALUE;
							} else {
								if (CAUGHT_or_2 instanceof InvalidValueException) {
									throw (InvalidValueException) CAUGHT_or_2;
								}
								if (CAUGHT_or_2 == null) {
									or_3 = null;
								} else {
									or_3 = ValueUtil.FALSE_VALUE;
								}
							}
						}
						CAUGHT_or_3 = or_3;
					} catch (Exception e) {
						CAUGHT_or_3 = ValueUtil.createInvalidValue(e);
					}
					final /*@Thrown*/ Boolean result;
					if (CAUGHT_or_3 == ValueUtil.TRUE_VALUE) {
						result = ValueUtil.TRUE_VALUE;
					} else {
						final /*@NonInvalid*/ boolean eq_5 = day_5.equals(MealScheduleTables.STR_Sunday);
						if (eq_5) {
							result = ValueUtil.TRUE_VALUE;
						} else {
							if (CAUGHT_or_3 instanceof InvalidValueException) {
								throw (InvalidValueException) CAUGHT_or_3;
							}
							if (CAUGHT_or_3 == null) {
								result = null;
							} else {
								result = ValueUtil.FALSE_VALUE;
							}
						}
					}
					CAUGHT_result = result;
				} catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, CAUGHT_result, MealScheduleTables.INT_0)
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
	public boolean PositiveServings(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Meal::PositiveServings";
		try {
			/**
			 *
			 * inv PositiveServings:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.servings > 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					MealSchedulePackage.Literals.MEAL___POSITIVE_SERVINGS__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, MealScheduleTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ int servings = this.getServings();
				final /*@NonInvalid*/ IntegerValue BOXED_servings = ValueUtil.integerValueOf(servings);
				final /*@NonInvalid*/ boolean result = OclComparableGreaterThanOperation.INSTANCE
						.evaluate(executor, BOXED_servings, MealScheduleTables.INT_0).booleanValue();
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
	public boolean ValidMealType(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Meal::ValidMealType";
		try {
			/**
			 *
			 * inv ValidMealType:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = self.mealType = 'Breakfast' or self.mealType = 'Lunch' or self.mealType = 'Dinner'
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					MealSchedulePackage.Literals.MEAL___VALID_MEAL_TYPE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, MealScheduleTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ String mealType_1 = this.getMealType();
					final /*@NonInvalid*/ boolean eq = mealType_1.equals(MealScheduleTables.STR_Breakfast);
					final /*@NonInvalid*/ Boolean or;
					if (eq) {
						or = ValueUtil.TRUE_VALUE;
					} else {
						final /*@NonInvalid*/ boolean eq_0 = mealType_1.equals(MealScheduleTables.STR_Lunch);
						if (eq_0) {
							or = ValueUtil.TRUE_VALUE;
						} else {
							or = ValueUtil.FALSE_VALUE;
						}
					}
					final /*@Thrown*/ Boolean result;
					if (or == ValueUtil.TRUE_VALUE) {
						result = ValueUtil.TRUE_VALUE;
					} else {
						final /*@NonInvalid*/ boolean eq_1 = mealType_1.equals(MealScheduleTables.STR_Dinner);
						if (eq_1) {
							result = ValueUtil.TRUE_VALUE;
						} else {
							if (or == null) {
								result = null;
							} else {
								result = ValueUtil.FALSE_VALUE;
							}
						}
					}
					CAUGHT_result = result;
				} catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, CAUGHT_result, MealScheduleTables.INT_0)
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
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case MealSchedulePackage.MEAL__DAY:
			return getDay();
		case MealSchedulePackage.MEAL__MEAL_TYPE:
			return getMealType();
		case MealSchedulePackage.MEAL__SERVINGS:
			return getServings();
		case MealSchedulePackage.MEAL__RECIPE:
			if (resolve)
				return getRecipe();
			return basicGetRecipe();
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
		case MealSchedulePackage.MEAL__DAY:
			setDay((String) newValue);
			return;
		case MealSchedulePackage.MEAL__MEAL_TYPE:
			setMealType((String) newValue);
			return;
		case MealSchedulePackage.MEAL__SERVINGS:
			setServings((Integer) newValue);
			return;
		case MealSchedulePackage.MEAL__RECIPE:
			setRecipe((Recipe) newValue);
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
		case MealSchedulePackage.MEAL__DAY:
			setDay(DAY_EDEFAULT);
			return;
		case MealSchedulePackage.MEAL__MEAL_TYPE:
			setMealType(MEAL_TYPE_EDEFAULT);
			return;
		case MealSchedulePackage.MEAL__SERVINGS:
			setServings(SERVINGS_EDEFAULT);
			return;
		case MealSchedulePackage.MEAL__RECIPE:
			setRecipe((Recipe) null);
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
		case MealSchedulePackage.MEAL__DAY:
			return DAY_EDEFAULT == null ? day != null : !DAY_EDEFAULT.equals(day);
		case MealSchedulePackage.MEAL__MEAL_TYPE:
			return MEAL_TYPE_EDEFAULT == null ? mealType != null : !MEAL_TYPE_EDEFAULT.equals(mealType);
		case MealSchedulePackage.MEAL__SERVINGS:
			return servings != SERVINGS_EDEFAULT;
		case MealSchedulePackage.MEAL__RECIPE:
			return recipe != null;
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
		case MealSchedulePackage.MEAL___VALID_DAY__DIAGNOSTICCHAIN_MAP:
			return ValidDay((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case MealSchedulePackage.MEAL___POSITIVE_SERVINGS__DIAGNOSTICCHAIN_MAP:
			return PositiveServings((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case MealSchedulePackage.MEAL___VALID_MEAL_TYPE__DIAGNOSTICCHAIN_MAP:
			return ValidMealType((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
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
		result.append(" (day: ");
		result.append(day);
		result.append(", mealType: ");
		result.append(mealType);
		result.append(", servings: ");
		result.append(servings);
		result.append(')');
		return result.toString();
	}

} //MealImpl
