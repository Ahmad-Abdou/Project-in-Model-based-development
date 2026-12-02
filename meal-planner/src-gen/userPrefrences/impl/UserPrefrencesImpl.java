/**
 */
package userPrefrences.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectResolvingEList;

import recipebook.Ingredient;

import userPrefrences.UserPrefrences;
import userPrefrences.UserPrefrencesPackage;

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
