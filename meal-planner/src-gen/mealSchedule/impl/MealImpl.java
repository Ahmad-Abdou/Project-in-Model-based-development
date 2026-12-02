/**
 */
package mealSchedule.impl;

import mealSchedule.Meal;
import mealSchedule.MealSchedulePackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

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
