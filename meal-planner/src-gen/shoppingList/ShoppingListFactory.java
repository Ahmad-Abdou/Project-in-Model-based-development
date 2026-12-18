/**
 */
package shoppingList;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see shoppingList.ShoppingListPackage
 * @generated
 */
public interface ShoppingListFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ShoppingListFactory eINSTANCE = shoppingList.impl.ShoppingListFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Shopping List</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Shopping List</em>'.
	 * @generated
	 */
	ShoppingList createShoppingList();

	/**
	 * Returns a new object of class '<em>Aisle</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Aisle</em>'.
	 * @generated
	 */
	Aisle createAisle();

	/**
	 * Returns a new object of class '<em>Item</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Item</em>'.
	 * @generated
	 */
	Item createItem();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	ShoppingListPackage getShoppingListPackage();

} //ShoppingListFactory
