/**
 */
package supermarket;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Supermarket</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link supermarket.Supermarket#getProducts <em>Products</em>}</li>
 *   <li>{@link supermarket.Supermarket#getAisles <em>Aisles</em>}</li>
 * </ul>
 *
 * @see supermarket.SupermarketPackage#getSupermarket()
 * @model
 * @generated
 */
public interface Supermarket extends EObject {
	/**
	 * Returns the value of the '<em><b>Products</b></em>' containment reference list.
	 * The list contents are of type {@link supermarket.Product}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Products</em>' containment reference list.
	 * @see supermarket.SupermarketPackage#getSupermarket_Products()
	 * @model containment="true"
	 * @generated
	 */
	EList<Product> getProducts();

	/**
	 * Returns the value of the '<em><b>Aisles</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.String}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Aisles</em>' attribute list.
	 * @see supermarket.SupermarketPackage#getSupermarket_Aisles()
	 * @model
	 * @generated
	 */
	EList<String> getAisles();

} // Supermarket
