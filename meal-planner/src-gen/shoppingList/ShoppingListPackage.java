/**
 */
package shoppingList;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see shoppingList.ShoppingListFactory
 * @model kind="package"
 * @generated
 */
public interface ShoppingListPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "shoppingList";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.example.org/shoppingList";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "shoppingList";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ShoppingListPackage eINSTANCE = shoppingList.impl.ShoppingListPackageImpl.init();

	/**
	 * The meta object id for the '{@link shoppingList.impl.ShoppingListImpl <em>Shopping List</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see shoppingList.impl.ShoppingListImpl
	 * @see shoppingList.impl.ShoppingListPackageImpl#getShoppingList()
	 * @generated
	 */
	int SHOPPING_LIST = 0;

	/**
	 * The feature id for the '<em><b>Week</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SHOPPING_LIST__WEEK = 0;

	/**
	 * The feature id for the '<em><b>Aisles</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SHOPPING_LIST__AISLES = 1;

	/**
	 * The number of structural features of the '<em>Shopping List</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SHOPPING_LIST_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Shopping List</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SHOPPING_LIST_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link shoppingList.impl.AisleImpl <em>Aisle</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see shoppingList.impl.AisleImpl
	 * @see shoppingList.impl.ShoppingListPackageImpl#getAisle()
	 * @generated
	 */
	int AISLE = 1;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AISLE__NAME = 0;

	/**
	 * The feature id for the '<em><b>Items</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AISLE__ITEMS = 1;

	/**
	 * The number of structural features of the '<em>Aisle</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AISLE_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Aisle</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AISLE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link shoppingList.impl.ItemImpl <em>Item</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see shoppingList.impl.ItemImpl
	 * @see shoppingList.impl.ShoppingListPackageImpl#getItem()
	 * @generated
	 */
	int ITEM = 2;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ITEM__NAME = 0;

	/**
	 * The feature id for the '<em><b>Quantity</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ITEM__QUANTITY = 1;

	/**
	 * The feature id for the '<em><b>Unit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ITEM__UNIT = 2;

	/**
	 * The feature id for the '<em><b>Price</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ITEM__PRICE = 3;

	/**
	 * The feature id for the '<em><b>Buy Quantity</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ITEM__BUY_QUANTITY = 4;

	/**
	 * The number of structural features of the '<em>Item</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ITEM_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>Item</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ITEM_OPERATION_COUNT = 0;

	/**
	 * Returns the meta object for class '{@link shoppingList.ShoppingList <em>Shopping List</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Shopping List</em>'.
	 * @see shoppingList.ShoppingList
	 * @generated
	 */
	EClass getShoppingList();

	/**
	 * Returns the meta object for the attribute '{@link shoppingList.ShoppingList#getWeek <em>Week</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Week</em>'.
	 * @see shoppingList.ShoppingList#getWeek()
	 * @see #getShoppingList()
	 * @generated
	 */
	EAttribute getShoppingList_Week();

	/**
	 * Returns the meta object for the containment reference list '{@link shoppingList.ShoppingList#getAisles <em>Aisles</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Aisles</em>'.
	 * @see shoppingList.ShoppingList#getAisles()
	 * @see #getShoppingList()
	 * @generated
	 */
	EReference getShoppingList_Aisles();

	/**
	 * Returns the meta object for class '{@link shoppingList.Aisle <em>Aisle</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Aisle</em>'.
	 * @see shoppingList.Aisle
	 * @generated
	 */
	EClass getAisle();

	/**
	 * Returns the meta object for the attribute '{@link shoppingList.Aisle#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see shoppingList.Aisle#getName()
	 * @see #getAisle()
	 * @generated
	 */
	EAttribute getAisle_Name();

	/**
	 * Returns the meta object for the containment reference list '{@link shoppingList.Aisle#getItems <em>Items</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Items</em>'.
	 * @see shoppingList.Aisle#getItems()
	 * @see #getAisle()
	 * @generated
	 */
	EReference getAisle_Items();

	/**
	 * Returns the meta object for class '{@link shoppingList.Item <em>Item</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Item</em>'.
	 * @see shoppingList.Item
	 * @generated
	 */
	EClass getItem();

	/**
	 * Returns the meta object for the attribute '{@link shoppingList.Item#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see shoppingList.Item#getName()
	 * @see #getItem()
	 * @generated
	 */
	EAttribute getItem_Name();

	/**
	 * Returns the meta object for the attribute '{@link shoppingList.Item#getQuantity <em>Quantity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Quantity</em>'.
	 * @see shoppingList.Item#getQuantity()
	 * @see #getItem()
	 * @generated
	 */
	EAttribute getItem_Quantity();

	/**
	 * Returns the meta object for the attribute '{@link shoppingList.Item#getUnit <em>Unit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Unit</em>'.
	 * @see shoppingList.Item#getUnit()
	 * @see #getItem()
	 * @generated
	 */
	EAttribute getItem_Unit();

	/**
	 * Returns the meta object for the attribute '{@link shoppingList.Item#getPrice <em>Price</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Price</em>'.
	 * @see shoppingList.Item#getPrice()
	 * @see #getItem()
	 * @generated
	 */
	EAttribute getItem_Price();

	/**
	 * Returns the meta object for the attribute '{@link shoppingList.Item#getBuyQuantity <em>Buy Quantity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Buy Quantity</em>'.
	 * @see shoppingList.Item#getBuyQuantity()
	 * @see #getItem()
	 * @generated
	 */
	EAttribute getItem_BuyQuantity();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ShoppingListFactory getShoppingListFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link shoppingList.impl.ShoppingListImpl <em>Shopping List</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see shoppingList.impl.ShoppingListImpl
		 * @see shoppingList.impl.ShoppingListPackageImpl#getShoppingList()
		 * @generated
		 */
		EClass SHOPPING_LIST = eINSTANCE.getShoppingList();

		/**
		 * The meta object literal for the '<em><b>Week</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SHOPPING_LIST__WEEK = eINSTANCE.getShoppingList_Week();

		/**
		 * The meta object literal for the '<em><b>Aisles</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SHOPPING_LIST__AISLES = eINSTANCE.getShoppingList_Aisles();

		/**
		 * The meta object literal for the '{@link shoppingList.impl.AisleImpl <em>Aisle</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see shoppingList.impl.AisleImpl
		 * @see shoppingList.impl.ShoppingListPackageImpl#getAisle()
		 * @generated
		 */
		EClass AISLE = eINSTANCE.getAisle();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AISLE__NAME = eINSTANCE.getAisle_Name();

		/**
		 * The meta object literal for the '<em><b>Items</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AISLE__ITEMS = eINSTANCE.getAisle_Items();

		/**
		 * The meta object literal for the '{@link shoppingList.impl.ItemImpl <em>Item</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see shoppingList.impl.ItemImpl
		 * @see shoppingList.impl.ShoppingListPackageImpl#getItem()
		 * @generated
		 */
		EClass ITEM = eINSTANCE.getItem();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ITEM__NAME = eINSTANCE.getItem_Name();

		/**
		 * The meta object literal for the '<em><b>Quantity</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ITEM__QUANTITY = eINSTANCE.getItem_Quantity();

		/**
		 * The meta object literal for the '<em><b>Unit</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ITEM__UNIT = eINSTANCE.getItem_Unit();

		/**
		 * The meta object literal for the '<em><b>Price</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ITEM__PRICE = eINSTANCE.getItem_Price();

		/**
		 * The meta object literal for the '<em><b>Buy Quantity</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ITEM__BUY_QUANTITY = eINSTANCE.getItem_BuyQuantity();

	}

} //ShoppingListPackage
