/**
 */
package userPrefrences.impl;

import java.lang.reflect.InvocationTargetException;
import java.util.Collection;

import java.util.Map;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectResolvingEList;

import org.eclipse.ocl.pivot.evaluation.Executor;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanEqualOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;
import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;
import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;
import org.eclipse.ocl.pivot.values.RealValue;
import recipebook.Ingredient;

import userPrefrences.UserPrefrences;
import userPrefrences.UserPrefrencesPackage;
import userPrefrences.UserPrefrencesTables;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>User Prefrences</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link userPrefrences.impl.UserPrefrencesImpl#getNumberOfPeople <em>Number Of People</em>}</li>
 *   <li>{@link userPrefrences.impl.UserPrefrencesImpl#getWeeklyBudget <em>Weekly Budget</em>}</li>
 *   <li>{@link userPrefrences.impl.UserPrefrencesImpl#getMaxCookingTime <em>Max Cooking Time</em>}</li>
 *   <li>{@link userPrefrences.impl.UserPrefrencesImpl#getMaxKcal <em>Max Kcal</em>}</li>
 *   <li>{@link userPrefrences.impl.UserPrefrencesImpl#getDaysPerWeek <em>Days Per Week</em>}</li>
 *   <li>{@link userPrefrences.impl.UserPrefrencesImpl#getExcludeIngredients <em>Exclude Ingredients</em>}</li>
 *   <li>{@link userPrefrences.impl.UserPrefrencesImpl#isVegetarianOnly <em>Vegetarian Only</em>}</li>
 * </ul>
 *
 * @generated
 */
public class UserPrefrencesImpl extends MinimalEObjectImpl.Container implements UserPrefrences {
	/**
	 * The default value of the '{@link #getNumberOfPeople() <em>Number Of People</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNumberOfPeople()
	 * @generated
	 * @ordered
	 */
	protected static final int NUMBER_OF_PEOPLE_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getNumberOfPeople() <em>Number Of People</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNumberOfPeople()
	 * @generated
	 * @ordered
	 */
	protected int numberOfPeople = NUMBER_OF_PEOPLE_EDEFAULT;

	/**
	 * The default value of the '{@link #getWeeklyBudget() <em>Weekly Budget</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWeeklyBudget()
	 * @generated
	 * @ordered
	 */
	protected static final double WEEKLY_BUDGET_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getWeeklyBudget() <em>Weekly Budget</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWeeklyBudget()
	 * @generated
	 * @ordered
	 */
	protected double weeklyBudget = WEEKLY_BUDGET_EDEFAULT;

	/**
	 * The default value of the '{@link #getMaxCookingTime() <em>Max Cooking Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxCookingTime()
	 * @generated
	 * @ordered
	 */
	protected static final int MAX_COOKING_TIME_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getMaxCookingTime() <em>Max Cooking Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxCookingTime()
	 * @generated
	 * @ordered
	 */
	protected int maxCookingTime = MAX_COOKING_TIME_EDEFAULT;

	/**
	 * The default value of the '{@link #getMaxKcal() <em>Max Kcal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxKcal()
	 * @generated
	 * @ordered
	 */
	protected static final Double MAX_KCAL_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getMaxKcal() <em>Max Kcal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxKcal()
	 * @generated
	 * @ordered
	 */
	protected Double maxKcal = MAX_KCAL_EDEFAULT;

	/**
	 * The default value of the '{@link #getDaysPerWeek() <em>Days Per Week</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDaysPerWeek()
	 * @generated
	 * @ordered
	 */
	protected static final int DAYS_PER_WEEK_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getDaysPerWeek() <em>Days Per Week</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDaysPerWeek()
	 * @generated
	 * @ordered
	 */
	protected int daysPerWeek = DAYS_PER_WEEK_EDEFAULT;

	/**
	 * The cached value of the '{@link #getExcludeIngredients() <em>Exclude Ingredients</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getExcludeIngredients()
	 * @generated
	 * @ordered
	 */
	protected EList<Ingredient> excludeIngredients;

	/**
	 * The default value of the '{@link #isVegetarianOnly() <em>Vegetarian Only</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isVegetarianOnly()
	 * @generated
	 * @ordered
	 */
	protected static final boolean VEGETARIAN_ONLY_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isVegetarianOnly() <em>Vegetarian Only</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isVegetarianOnly()
	 * @generated
	 * @ordered
	 */
	protected boolean vegetarianOnly = VEGETARIAN_ONLY_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected UserPrefrencesImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return UserPrefrencesPackage.Literals.USER_PREFRENCES;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getNumberOfPeople() {
		return numberOfPeople;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNumberOfPeople(int newNumberOfPeople) {
		int oldNumberOfPeople = numberOfPeople;
		numberOfPeople = newNumberOfPeople;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					UserPrefrencesPackage.USER_PREFRENCES__NUMBER_OF_PEOPLE, oldNumberOfPeople, numberOfPeople));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getWeeklyBudget() {
		return weeklyBudget;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setWeeklyBudget(double newWeeklyBudget) {
		double oldWeeklyBudget = weeklyBudget;
		weeklyBudget = newWeeklyBudget;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, UserPrefrencesPackage.USER_PREFRENCES__WEEKLY_BUDGET,
					oldWeeklyBudget, weeklyBudget));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getMaxCookingTime() {
		return maxCookingTime;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMaxCookingTime(int newMaxCookingTime) {
		int oldMaxCookingTime = maxCookingTime;
		maxCookingTime = newMaxCookingTime;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					UserPrefrencesPackage.USER_PREFRENCES__MAX_COOKING_TIME, oldMaxCookingTime, maxCookingTime));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Double getMaxKcal() {
		return maxKcal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMaxKcal(Double newMaxKcal) {
		Double oldMaxKcal = maxKcal;
		maxKcal = newMaxKcal;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, UserPrefrencesPackage.USER_PREFRENCES__MAX_KCAL,
					oldMaxKcal, maxKcal));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getDaysPerWeek() {
		return daysPerWeek;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDaysPerWeek(int newDaysPerWeek) {
		int oldDaysPerWeek = daysPerWeek;
		daysPerWeek = newDaysPerWeek;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, UserPrefrencesPackage.USER_PREFRENCES__DAYS_PER_WEEK,
					oldDaysPerWeek, daysPerWeek));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Ingredient> getExcludeIngredients() {
		if (excludeIngredients == null) {
			excludeIngredients = new EObjectResolvingEList<Ingredient>(Ingredient.class, this,
					UserPrefrencesPackage.USER_PREFRENCES__EXCLUDE_INGREDIENTS);
		}
		return excludeIngredients;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isVegetarianOnly() {
		return vegetarianOnly;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setVegetarianOnly(boolean newVegetarianOnly) {
		boolean oldVegetarianOnly = vegetarianOnly;
		vegetarianOnly = newVegetarianOnly;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET,
					UserPrefrencesPackage.USER_PREFRENCES__VEGETARIAN_ONLY, oldVegetarianOnly, vegetarianOnly));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean ValidCookingTime(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "UserPrefrences::ValidCookingTime";
		try {
			/**
			 *
			 * inv ValidCookingTime:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.maxCookingTime >= 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					UserPrefrencesPackage.Literals.USER_PREFRENCES___VALID_COOKING_TIME__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, UserPrefrencesTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ int maxCookingTime = this.getMaxCookingTime();
				final /*@NonInvalid*/ IntegerValue BOXED_maxCookingTime = ValueUtil.integerValueOf(maxCookingTime);
				final /*@NonInvalid*/ boolean result = OclComparableGreaterThanEqualOperation.INSTANCE
						.evaluate(executor, BOXED_maxCookingTime, UserPrefrencesTables.INT_0).booleanValue();
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, UserPrefrencesTables.INT_0)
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
	public boolean PositiveNumberOfPeople(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "UserPrefrences::PositiveNumberOfPeople";
		try {
			/**
			 *
			 * inv PositiveNumberOfPeople:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.numberOfPeople > 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					UserPrefrencesPackage.Literals.USER_PREFRENCES___POSITIVE_NUMBER_OF_PEOPLE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, UserPrefrencesTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ int numberOfPeople = this.getNumberOfPeople();
				final /*@NonInvalid*/ IntegerValue BOXED_numberOfPeople = ValueUtil.integerValueOf(numberOfPeople);
				final /*@NonInvalid*/ boolean result = OclComparableGreaterThanOperation.INSTANCE
						.evaluate(executor, BOXED_numberOfPeople, UserPrefrencesTables.INT_0).booleanValue();
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, UserPrefrencesTables.INT_0)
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
	public boolean ValidCalories(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "UserPrefrences::ValidCalories";
		try {
			/**
			 *
			 * inv ValidCalories:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = self.maxKcal = null or self.maxKcal >= 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					UserPrefrencesPackage.Literals.USER_PREFRENCES___VALID_CALORIES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, UserPrefrencesTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ Double maxKcal = this.getMaxKcal();
					final /*@NonInvalid*/ RealValue BOXED_maxKcal = maxKcal == null ? null
							: ValueUtil.realValueOf(maxKcal);
					final /*@NonInvalid*/ boolean eq = BOXED_maxKcal == null;
					final /*@Thrown*/ Boolean result;
					if (eq) {
						result = ValueUtil.TRUE_VALUE;
					} else {
						/*@Caught*/ Object CAUGHT_ge;
						try {
							if (maxKcal == null) {
								throw new InvalidValueException(
										"Null \'\'OclComparable\'\' rather than \'\'OclVoid\'\' value required");
							}
							final /*@Thrown*/ RealValue BOXED_maxKcal_0 = ValueUtil.realValueOf(maxKcal);
							final /*@Thrown*/ boolean ge = OclComparableGreaterThanEqualOperation.INSTANCE
									.evaluate(executor, BOXED_maxKcal_0, UserPrefrencesTables.INT_0).booleanValue();
							CAUGHT_ge = ge;
						} catch (Exception e) {
							CAUGHT_ge = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_ge == ValueUtil.TRUE_VALUE) {
							result = ValueUtil.TRUE_VALUE;
						} else {
							if (CAUGHT_ge instanceof InvalidValueException) {
								throw (InvalidValueException) CAUGHT_ge;
							}
							result = ValueUtil.FALSE_VALUE;
						}
					}
					CAUGHT_result = result;
				} catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, CAUGHT_result, UserPrefrencesTables.INT_0)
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
	public boolean ValidWeeklyBudget(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "UserPrefrences::ValidWeeklyBudget";
		try {
			/**
			 *
			 * inv ValidWeeklyBudget:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.weeklyBudget >= 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					UserPrefrencesPackage.Literals.USER_PREFRENCES___VALID_WEEKLY_BUDGET__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, UserPrefrencesTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ double weeklyBudget = this.getWeeklyBudget();
				final /*@NonInvalid*/ RealValue BOXED_weeklyBudget = ValueUtil.realValueOf(weeklyBudget);
				final /*@NonInvalid*/ boolean result = OclComparableGreaterThanEqualOperation.INSTANCE
						.evaluate(executor, BOXED_weeklyBudget, UserPrefrencesTables.INT_0).booleanValue();
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, UserPrefrencesTables.INT_0)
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
	public boolean ValidDaysPerWeek(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "UserPrefrences::ValidDaysPerWeek";
		try {
			/**
			 *
			 * inv ValidDaysPerWeek:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = self.daysPerWeek >= 1 and self.daysPerWeek <= 7
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					UserPrefrencesPackage.Literals.USER_PREFRENCES___VALID_DAYS_PER_WEEK__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, UserPrefrencesTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ int daysPerWeek_0 = this.getDaysPerWeek();
				final /*@NonInvalid*/ IntegerValue BOXED_daysPerWeek_0 = ValueUtil.integerValueOf(daysPerWeek_0);
				final /*@NonInvalid*/ boolean ge = OclComparableGreaterThanEqualOperation.INSTANCE
						.evaluate(executor, BOXED_daysPerWeek_0, UserPrefrencesTables.INT_1).booleanValue();
				final /*@NonInvalid*/ Boolean result;
				if (!ge) {
					result = ValueUtil.FALSE_VALUE;
				} else {
					final /*@NonInvalid*/ boolean le_0 = OclComparableLessThanEqualOperation.INSTANCE
							.evaluate(executor, BOXED_daysPerWeek_0, UserPrefrencesTables.INT_7).booleanValue();
					if (!le_0) {
						result = ValueUtil.FALSE_VALUE;
					} else {
						result = ValueUtil.TRUE_VALUE;
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, UserPrefrencesTables.INT_0)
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
		case UserPrefrencesPackage.USER_PREFRENCES__NUMBER_OF_PEOPLE:
			return getNumberOfPeople();
		case UserPrefrencesPackage.USER_PREFRENCES__WEEKLY_BUDGET:
			return getWeeklyBudget();
		case UserPrefrencesPackage.USER_PREFRENCES__MAX_COOKING_TIME:
			return getMaxCookingTime();
		case UserPrefrencesPackage.USER_PREFRENCES__MAX_KCAL:
			return getMaxKcal();
		case UserPrefrencesPackage.USER_PREFRENCES__DAYS_PER_WEEK:
			return getDaysPerWeek();
		case UserPrefrencesPackage.USER_PREFRENCES__EXCLUDE_INGREDIENTS:
			return getExcludeIngredients();
		case UserPrefrencesPackage.USER_PREFRENCES__VEGETARIAN_ONLY:
			return isVegetarianOnly();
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
		case UserPrefrencesPackage.USER_PREFRENCES__NUMBER_OF_PEOPLE:
			setNumberOfPeople((Integer) newValue);
			return;
		case UserPrefrencesPackage.USER_PREFRENCES__WEEKLY_BUDGET:
			setWeeklyBudget((Double) newValue);
			return;
		case UserPrefrencesPackage.USER_PREFRENCES__MAX_COOKING_TIME:
			setMaxCookingTime((Integer) newValue);
			return;
		case UserPrefrencesPackage.USER_PREFRENCES__MAX_KCAL:
			setMaxKcal((Double) newValue);
			return;
		case UserPrefrencesPackage.USER_PREFRENCES__DAYS_PER_WEEK:
			setDaysPerWeek((Integer) newValue);
			return;
		case UserPrefrencesPackage.USER_PREFRENCES__EXCLUDE_INGREDIENTS:
			getExcludeIngredients().clear();
			getExcludeIngredients().addAll((Collection<? extends Ingredient>) newValue);
			return;
		case UserPrefrencesPackage.USER_PREFRENCES__VEGETARIAN_ONLY:
			setVegetarianOnly((Boolean) newValue);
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
		case UserPrefrencesPackage.USER_PREFRENCES__NUMBER_OF_PEOPLE:
			setNumberOfPeople(NUMBER_OF_PEOPLE_EDEFAULT);
			return;
		case UserPrefrencesPackage.USER_PREFRENCES__WEEKLY_BUDGET:
			setWeeklyBudget(WEEKLY_BUDGET_EDEFAULT);
			return;
		case UserPrefrencesPackage.USER_PREFRENCES__MAX_COOKING_TIME:
			setMaxCookingTime(MAX_COOKING_TIME_EDEFAULT);
			return;
		case UserPrefrencesPackage.USER_PREFRENCES__MAX_KCAL:
			setMaxKcal(MAX_KCAL_EDEFAULT);
			return;
		case UserPrefrencesPackage.USER_PREFRENCES__DAYS_PER_WEEK:
			setDaysPerWeek(DAYS_PER_WEEK_EDEFAULT);
			return;
		case UserPrefrencesPackage.USER_PREFRENCES__EXCLUDE_INGREDIENTS:
			getExcludeIngredients().clear();
			return;
		case UserPrefrencesPackage.USER_PREFRENCES__VEGETARIAN_ONLY:
			setVegetarianOnly(VEGETARIAN_ONLY_EDEFAULT);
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
		case UserPrefrencesPackage.USER_PREFRENCES__NUMBER_OF_PEOPLE:
			return numberOfPeople != NUMBER_OF_PEOPLE_EDEFAULT;
		case UserPrefrencesPackage.USER_PREFRENCES__WEEKLY_BUDGET:
			return weeklyBudget != WEEKLY_BUDGET_EDEFAULT;
		case UserPrefrencesPackage.USER_PREFRENCES__MAX_COOKING_TIME:
			return maxCookingTime != MAX_COOKING_TIME_EDEFAULT;
		case UserPrefrencesPackage.USER_PREFRENCES__MAX_KCAL:
			return MAX_KCAL_EDEFAULT == null ? maxKcal != null : !MAX_KCAL_EDEFAULT.equals(maxKcal);
		case UserPrefrencesPackage.USER_PREFRENCES__DAYS_PER_WEEK:
			return daysPerWeek != DAYS_PER_WEEK_EDEFAULT;
		case UserPrefrencesPackage.USER_PREFRENCES__EXCLUDE_INGREDIENTS:
			return excludeIngredients != null && !excludeIngredients.isEmpty();
		case UserPrefrencesPackage.USER_PREFRENCES__VEGETARIAN_ONLY:
			return vegetarianOnly != VEGETARIAN_ONLY_EDEFAULT;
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
		case UserPrefrencesPackage.USER_PREFRENCES___VALID_COOKING_TIME__DIAGNOSTICCHAIN_MAP:
			return ValidCookingTime((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case UserPrefrencesPackage.USER_PREFRENCES___POSITIVE_NUMBER_OF_PEOPLE__DIAGNOSTICCHAIN_MAP:
			return PositiveNumberOfPeople((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case UserPrefrencesPackage.USER_PREFRENCES___VALID_CALORIES__DIAGNOSTICCHAIN_MAP:
			return ValidCalories((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case UserPrefrencesPackage.USER_PREFRENCES___VALID_WEEKLY_BUDGET__DIAGNOSTICCHAIN_MAP:
			return ValidWeeklyBudget((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case UserPrefrencesPackage.USER_PREFRENCES___VALID_DAYS_PER_WEEK__DIAGNOSTICCHAIN_MAP:
			return ValidDaysPerWeek((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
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
		result.append(" (numberOfPeople: ");
		result.append(numberOfPeople);
		result.append(", weeklyBudget: ");
		result.append(weeklyBudget);
		result.append(", maxCookingTime: ");
		result.append(maxCookingTime);
		result.append(", maxKcal: ");
		result.append(maxKcal);
		result.append(", daysPerWeek: ");
		result.append(daysPerWeek);
		result.append(", vegetarianOnly: ");
		result.append(vegetarianOnly);
		result.append(')');
		return result.toString();
	}

} //UserPrefrencesImpl
