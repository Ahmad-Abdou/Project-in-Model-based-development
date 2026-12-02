/**
 */
package supermarket;

import org.eclipse.emf.ecore.EObject;

import recipebook.Ingredient;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Product</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link supermarket.Product#getName <em>Name</em>}</li>
 *   <li>{@link supermarket.Product#getPrice <em>Price</em>}</li>
 *   <li>{@link supermarket.Product#getPackageQuantity <em>Package Quantity</em>}</li>
 *   <li>{@link supermarket.Product#getUnit <em>Unit</em>}</li>
 *   <li>{@link supermarket.Product#isAvailable <em>Available</em>}</li>
 *   <li>{@link supermarket.Product#getIngredient <em>Ingredient</em>}</li>
 * </ul>
 *
 * @see supermarket.SupermarketPackage#getProduct()
 * @model
 * @generated
 */
public interface Product extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see supermarket.SupermarketPackage#getProduct_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link supermarket.Product#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Price</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Price</em>' attribute.
	 * @see #setPrice(double)
	 * @see supermarket.SupermarketPackage#getProduct_Price()
	 * @model
	 * @generated
	 */
	double getPrice();

	/**
	 * Sets the value of the '{@link supermarket.Product#getPrice <em>Price</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Price</em>' attribute.
	 * @see #getPrice()
	 * @generated
	 */
	void setPrice(double value);

	/**
	 * Returns the value of the '<em><b>Package Quantity</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Package Quantity</em>' attribute.
	 * @see #setPackageQuantity(double)
	 * @see supermarket.SupermarketPackage#getProduct_PackageQuantity()
	 * @model
	 * @generated
	 */
	double getPackageQuantity();

	/**
	 * Sets the value of the '{@link supermarket.Product#getPackageQuantity <em>Package Quantity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Package Quantity</em>' attribute.
	 * @see #getPackageQuantity()
	 * @generated
	 */
	void setPackageQuantity(double value);

	/**
	 * Returns the value of the '<em><b>Unit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Unit</em>' attribute.
	 * @see #setUnit(String)
	 * @see supermarket.SupermarketPackage#getProduct_Unit()
	 * @model
	 * @generated
	 */
	String getUnit();

	/**
	 * Sets the value of the '{@link supermarket.Product#getUnit <em>Unit</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Unit</em>' attribute.
	 * @see #getUnit()
	 * @generated
	 */
	void setUnit(String value);

	/**
	 * Returns the value of the '<em><b>Available</b></em>' attribute.
	 * The default value is <code>"true"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Available</em>' attribute.
	 * @see #setAvailable(boolean)
	 * @see supermarket.SupermarketPackage#getProduct_Available()
	 * @model default="true"
	 * @generated
	 */
	boolean isAvailable();

	/**
	 * Sets the value of the '{@link supermarket.Product#isAvailable <em>Available</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Available</em>' attribute.
	 * @see #isAvailable()
	 * @generated
	 */
	void setAvailable(boolean value);

	/**
	 * Returns the value of the '<em><b>Ingredient</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ingredient</em>' reference.
	 * @see #setIngredient(Ingredient)
	 * @see supermarket.SupermarketPackage#getProduct_Ingredient()
	 * @model
	 * @generated
	 */
	Ingredient getIngredient();

	/**
	 * Sets the value of the '{@link supermarket.Product#getIngredient <em>Ingredient</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Ingredient</em>' reference.
	 * @see #getIngredient()
	 * @generated
	 */
	void setIngredient(Ingredient value);

} // Product
