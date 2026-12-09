/**
 */
package mealSchedule.impl;

import java.util.Collection;

import mealSchedule.Meal;
import mealSchedule.MealSchedule;
import mealSchedule.MealSchedulePackage;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;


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
