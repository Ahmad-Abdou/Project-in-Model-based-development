/**
 */
package shoppingList.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import shoppingList.Aisle;
import shoppingList.ShoppingList;
import shoppingList.ShoppingListPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Shopping List</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link shoppingList.impl.ShoppingListImpl#getWeek <em>Week</em>}</li>
 *   <li>{@link shoppingList.impl.ShoppingListImpl#getAisles <em>Aisles</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ShoppingListImpl extends MinimalEObjectImpl.Container implements ShoppingList {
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
	 * The cached value of the '{@link #getAisles() <em>Aisles</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAisles()
	 * @generated
	 * @ordered
	 */
	protected EList<Aisle> aisles;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ShoppingListImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ShoppingListPackage.Literals.SHOPPING_LIST;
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
			eNotify(new ENotificationImpl(this, Notification.SET, ShoppingListPackage.SHOPPING_LIST__WEEK, oldWeek,
					week));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Aisle> getAisles() {
		if (aisles == null) {
			aisles = new EObjectContainmentEList<Aisle>(Aisle.class, this, ShoppingListPackage.SHOPPING_LIST__AISLES);
		}
		return aisles;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case ShoppingListPackage.SHOPPING_LIST__AISLES:
			return ((InternalEList<?>) getAisles()).basicRemove(otherEnd, msgs);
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
		case ShoppingListPackage.SHOPPING_LIST__WEEK:
			return getWeek();
		case ShoppingListPackage.SHOPPING_LIST__AISLES:
			return getAisles();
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
		case ShoppingListPackage.SHOPPING_LIST__WEEK:
			setWeek((Integer) newValue);
			return;
		case ShoppingListPackage.SHOPPING_LIST__AISLES:
			getAisles().clear();
			getAisles().addAll((Collection<? extends Aisle>) newValue);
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
		case ShoppingListPackage.SHOPPING_LIST__WEEK:
			setWeek(WEEK_EDEFAULT);
			return;
		case ShoppingListPackage.SHOPPING_LIST__AISLES:
			getAisles().clear();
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
		case ShoppingListPackage.SHOPPING_LIST__WEEK:
			return week != WEEK_EDEFAULT;
		case ShoppingListPackage.SHOPPING_LIST__AISLES:
			return aisles != null && !aisles.isEmpty();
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

} //ShoppingListImpl
