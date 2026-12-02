/**
 */
package supermarket.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import recipebook.Ingredient;

import supermarket.Product;
import supermarket.SupermarketPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Product</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link supermarket.impl.ProductImpl#getName <em>Name</em>}</li>
 *   <li>{@link supermarket.impl.ProductImpl#getPrice <em>Price</em>}</li>
 *   <li>{@link supermarket.impl.ProductImpl#getPackageQuantity <em>Package Quantity</em>}</li>
 *   <li>{@link supermarket.impl.ProductImpl#getUnit <em>Unit</em>}</li>
 *   <li>{@link supermarket.impl.ProductImpl#isAvailable <em>Available</em>}</li>
 *   <li>{@link supermarket.impl.ProductImpl#getIngredient <em>Ingredient</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ProductImpl extends MinimalEObjectImpl.Container implements Product {
	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The default value of the '{@link #getPrice() <em>Price</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPrice()
	 * @generated
	 * @ordered
	 */
	protected static final double PRICE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getPrice() <em>Price</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPrice()
	 * @generated
	 * @ordered
	 */
	protected double price = PRICE_EDEFAULT;

	/**
	 * The default value of the '{@link #getPackageQuantity() <em>Package Quantity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPackageQuantity()
	 * @generated
	 * @ordered
	 */
	protected static final double PACKAGE_QUANTITY_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getPackageQuantity() <em>Package Quantity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPackageQuantity()
	 * @generated
	 * @ordered
	 */
	protected double packageQuantity = PACKAGE_QUANTITY_EDEFAULT;

	/**
	 * The default value of the '{@link #getUnit() <em>Unit</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getUnit()
	 * @generated
	 * @ordered
	 */
	protected static final String UNIT_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getUnit() <em>Unit</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getUnit()
	 * @generated
	 * @ordered
	 */
	protected String unit = UNIT_EDEFAULT;

	/**
	 * The default value of the '{@link #isAvailable() <em>Available</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isAvailable()
	 * @generated
	 * @ordered
	 */
	protected static final boolean AVAILABLE_EDEFAULT = true;

	/**
	 * The cached value of the '{@link #isAvailable() <em>Available</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isAvailable()
	 * @generated
	 * @ordered
	 */
	protected boolean available = AVAILABLE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getIngredient() <em>Ingredient</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIngredient()
	 * @generated
	 * @ordered
	 */
	protected Ingredient ingredient;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ProductImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return SupermarketPackage.Literals.PRODUCT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SupermarketPackage.PRODUCT__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getPrice() {
		return price;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPrice(double newPrice) {
		double oldPrice = price;
		price = newPrice;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SupermarketPackage.PRODUCT__PRICE, oldPrice, price));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getPackageQuantity() {
		return packageQuantity;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPackageQuantity(double newPackageQuantity) {
		double oldPackageQuantity = packageQuantity;
		packageQuantity = newPackageQuantity;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SupermarketPackage.PRODUCT__PACKAGE_QUANTITY, oldPackageQuantity, packageQuantity));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getUnit() {
		return unit;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setUnit(String newUnit) {
		String oldUnit = unit;
		unit = newUnit;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SupermarketPackage.PRODUCT__UNIT, oldUnit, unit));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isAvailable() {
		return available;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAvailable(boolean newAvailable) {
		boolean oldAvailable = available;
		available = newAvailable;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SupermarketPackage.PRODUCT__AVAILABLE, oldAvailable, available));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Ingredient getIngredient() {
		if (ingredient != null && ingredient.eIsProxy()) {
			InternalEObject oldIngredient = (InternalEObject)ingredient;
			ingredient = (Ingredient)eResolveProxy(oldIngredient);
			if (ingredient != oldIngredient) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, SupermarketPackage.PRODUCT__INGREDIENT, oldIngredient, ingredient));
			}
		}
		return ingredient;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Ingredient basicGetIngredient() {
		return ingredient;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setIngredient(Ingredient newIngredient) {
		Ingredient oldIngredient = ingredient;
		ingredient = newIngredient;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, SupermarketPackage.PRODUCT__INGREDIENT, oldIngredient, ingredient));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case SupermarketPackage.PRODUCT__NAME:
				return getName();
			case SupermarketPackage.PRODUCT__PRICE:
				return getPrice();
			case SupermarketPackage.PRODUCT__PACKAGE_QUANTITY:
				return getPackageQuantity();
			case SupermarketPackage.PRODUCT__UNIT:
				return getUnit();
			case SupermarketPackage.PRODUCT__AVAILABLE:
				return isAvailable();
			case SupermarketPackage.PRODUCT__INGREDIENT:
				if (resolve) return getIngredient();
				return basicGetIngredient();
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
			case SupermarketPackage.PRODUCT__NAME:
				setName((String)newValue);
				return;
			case SupermarketPackage.PRODUCT__PRICE:
				setPrice((Double)newValue);
				return;
			case SupermarketPackage.PRODUCT__PACKAGE_QUANTITY:
				setPackageQuantity((Double)newValue);
				return;
			case SupermarketPackage.PRODUCT__UNIT:
				setUnit((String)newValue);
				return;
			case SupermarketPackage.PRODUCT__AVAILABLE:
				setAvailable((Boolean)newValue);
				return;
			case SupermarketPackage.PRODUCT__INGREDIENT:
				setIngredient((Ingredient)newValue);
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
			case SupermarketPackage.PRODUCT__NAME:
				setName(NAME_EDEFAULT);
				return;
			case SupermarketPackage.PRODUCT__PRICE:
				setPrice(PRICE_EDEFAULT);
				return;
			case SupermarketPackage.PRODUCT__PACKAGE_QUANTITY:
				setPackageQuantity(PACKAGE_QUANTITY_EDEFAULT);
				return;
			case SupermarketPackage.PRODUCT__UNIT:
				setUnit(UNIT_EDEFAULT);
				return;
			case SupermarketPackage.PRODUCT__AVAILABLE:
				setAvailable(AVAILABLE_EDEFAULT);
				return;
			case SupermarketPackage.PRODUCT__INGREDIENT:
				setIngredient((Ingredient)null);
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
			case SupermarketPackage.PRODUCT__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case SupermarketPackage.PRODUCT__PRICE:
				return price != PRICE_EDEFAULT;
			case SupermarketPackage.PRODUCT__PACKAGE_QUANTITY:
				return packageQuantity != PACKAGE_QUANTITY_EDEFAULT;
			case SupermarketPackage.PRODUCT__UNIT:
				return UNIT_EDEFAULT == null ? unit != null : !UNIT_EDEFAULT.equals(unit);
			case SupermarketPackage.PRODUCT__AVAILABLE:
				return available != AVAILABLE_EDEFAULT;
			case SupermarketPackage.PRODUCT__INGREDIENT:
				return ingredient != null;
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
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (name: ");
		result.append(name);
		result.append(", price: ");
		result.append(price);
		result.append(", packageQuantity: ");
		result.append(packageQuantity);
		result.append(", unit: ");
		result.append(unit);
		result.append(", available: ");
		result.append(available);
		result.append(')');
		return result.toString();
	}

} //ProductImpl
