/**
 */
package supermarket;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EOperation;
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
 * @see supermarket.SupermarketFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore"
 * @generated
 */
public interface SupermarketPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "supermarket";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.example.org/supermarket";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "supermarket";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	SupermarketPackage eINSTANCE = supermarket.impl.SupermarketPackageImpl.init();

	/**
	 * The meta object id for the '{@link supermarket.impl.SupermarketImpl <em>Supermarket</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see supermarket.impl.SupermarketImpl
	 * @see supermarket.impl.SupermarketPackageImpl#getSupermarket()
	 * @generated
	 */
	int SUPERMARKET = 0;

	/**
	 * The feature id for the '<em><b>Products</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUPERMARKET__PRODUCTS = 0;

	/**
	 * The feature id for the '<em><b>Aisles</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUPERMARKET__AISLES = 1;

	/**
	 * The number of structural features of the '<em>Supermarket</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUPERMARKET_FEATURE_COUNT = 2;

	/**
	 * The operation id for the '<em>Unique Products</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUPERMARKET___UNIQUE_PRODUCTS__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Products In Known Aisles</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUPERMARKET___PRODUCTS_IN_KNOWN_AISLES__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Unique Aisles</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUPERMARKET___UNIQUE_AISLES__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The number of operations of the '<em>Supermarket</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUPERMARKET_OPERATION_COUNT = 3;

	/**
	 * The meta object id for the '{@link supermarket.impl.ProductImpl <em>Product</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see supermarket.impl.ProductImpl
	 * @see supermarket.impl.SupermarketPackageImpl#getProduct()
	 * @generated
	 */
	int PRODUCT = 1;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PRODUCT__NAME = 0;

	/**
	 * The feature id for the '<em><b>Price</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PRODUCT__PRICE = 1;

	/**
	 * The feature id for the '<em><b>Package Quantity</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PRODUCT__PACKAGE_QUANTITY = 2;

	/**
	 * The feature id for the '<em><b>Unit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PRODUCT__UNIT = 3;

	/**
	 * The feature id for the '<em><b>Available</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PRODUCT__AVAILABLE = 4;

	/**
	 * The feature id for the '<em><b>Ingredient</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PRODUCT__INGREDIENT = 5;

	/**
	 * The number of structural features of the '<em>Product</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PRODUCT_FEATURE_COUNT = 6;

	/**
	 * The operation id for the '<em>Valid Unit</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PRODUCT___VALID_UNIT__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Non Negative Price</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PRODUCT___NON_NEGATIVE_PRICE__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Name Not Empty</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PRODUCT___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The operation id for the '<em>Positive Package Quantity</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PRODUCT___POSITIVE_PACKAGE_QUANTITY__DIAGNOSTICCHAIN_MAP = 3;

	/**
	 * The number of operations of the '<em>Product</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PRODUCT_OPERATION_COUNT = 4;


	/**
	 * Returns the meta object for class '{@link supermarket.Supermarket <em>Supermarket</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Supermarket</em>'.
	 * @see supermarket.Supermarket
	 * @generated
	 */
	EClass getSupermarket();

	/**
	 * Returns the meta object for the containment reference list '{@link supermarket.Supermarket#getProducts <em>Products</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Products</em>'.
	 * @see supermarket.Supermarket#getProducts()
	 * @see #getSupermarket()
	 * @generated
	 */
	EReference getSupermarket_Products();

	/**
	 * Returns the meta object for the attribute list '{@link supermarket.Supermarket#getAisles <em>Aisles</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Aisles</em>'.
	 * @see supermarket.Supermarket#getAisles()
	 * @see #getSupermarket()
	 * @generated
	 */
	EAttribute getSupermarket_Aisles();

	/**
	 * Returns the meta object for the '{@link supermarket.Supermarket#UniqueProducts(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Unique Products</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Unique Products</em>' operation.
	 * @see supermarket.Supermarket#UniqueProducts(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSupermarket__UniqueProducts__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link supermarket.Supermarket#ProductsInKnownAisles(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Products In Known Aisles</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Products In Known Aisles</em>' operation.
	 * @see supermarket.Supermarket#ProductsInKnownAisles(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSupermarket__ProductsInKnownAisles__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link supermarket.Supermarket#UniqueAisles(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Unique Aisles</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Unique Aisles</em>' operation.
	 * @see supermarket.Supermarket#UniqueAisles(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSupermarket__UniqueAisles__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link supermarket.Product <em>Product</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Product</em>'.
	 * @see supermarket.Product
	 * @generated
	 */
	EClass getProduct();

	/**
	 * Returns the meta object for the attribute '{@link supermarket.Product#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see supermarket.Product#getName()
	 * @see #getProduct()
	 * @generated
	 */
	EAttribute getProduct_Name();

	/**
	 * Returns the meta object for the attribute '{@link supermarket.Product#getPrice <em>Price</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Price</em>'.
	 * @see supermarket.Product#getPrice()
	 * @see #getProduct()
	 * @generated
	 */
	EAttribute getProduct_Price();

	/**
	 * Returns the meta object for the attribute '{@link supermarket.Product#getPackageQuantity <em>Package Quantity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Package Quantity</em>'.
	 * @see supermarket.Product#getPackageQuantity()
	 * @see #getProduct()
	 * @generated
	 */
	EAttribute getProduct_PackageQuantity();

	/**
	 * Returns the meta object for the attribute '{@link supermarket.Product#getUnit <em>Unit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Unit</em>'.
	 * @see supermarket.Product#getUnit()
	 * @see #getProduct()
	 * @generated
	 */
	EAttribute getProduct_Unit();

	/**
	 * Returns the meta object for the attribute '{@link supermarket.Product#isAvailable <em>Available</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Available</em>'.
	 * @see supermarket.Product#isAvailable()
	 * @see #getProduct()
	 * @generated
	 */
	EAttribute getProduct_Available();

	/**
	 * Returns the meta object for the reference '{@link supermarket.Product#getIngredient <em>Ingredient</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Ingredient</em>'.
	 * @see supermarket.Product#getIngredient()
	 * @see #getProduct()
	 * @generated
	 */
	EReference getProduct_Ingredient();

	/**
	 * Returns the meta object for the '{@link supermarket.Product#ValidUnit(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Valid Unit</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Valid Unit</em>' operation.
	 * @see supermarket.Product#ValidUnit(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getProduct__ValidUnit__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link supermarket.Product#NonNegativePrice(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Non Negative Price</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Non Negative Price</em>' operation.
	 * @see supermarket.Product#NonNegativePrice(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getProduct__NonNegativePrice__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link supermarket.Product#NameNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Name Not Empty</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Name Not Empty</em>' operation.
	 * @see supermarket.Product#NameNotEmpty(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getProduct__NameNotEmpty__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link supermarket.Product#PositivePackageQuantity(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Positive Package Quantity</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Positive Package Quantity</em>' operation.
	 * @see supermarket.Product#PositivePackageQuantity(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getProduct__PositivePackageQuantity__DiagnosticChain_Map();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	SupermarketFactory getSupermarketFactory();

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
		 * The meta object literal for the '{@link supermarket.impl.SupermarketImpl <em>Supermarket</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see supermarket.impl.SupermarketImpl
		 * @see supermarket.impl.SupermarketPackageImpl#getSupermarket()
		 * @generated
		 */
		EClass SUPERMARKET = eINSTANCE.getSupermarket();

		/**
		 * The meta object literal for the '<em><b>Products</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SUPERMARKET__PRODUCTS = eINSTANCE.getSupermarket_Products();

		/**
		 * The meta object literal for the '<em><b>Aisles</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SUPERMARKET__AISLES = eINSTANCE.getSupermarket_Aisles();

		/**
		 * The meta object literal for the '<em><b>Unique Products</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SUPERMARKET___UNIQUE_PRODUCTS__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSupermarket__UniqueProducts__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Products In Known Aisles</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SUPERMARKET___PRODUCTS_IN_KNOWN_AISLES__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSupermarket__ProductsInKnownAisles__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Unique Aisles</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SUPERMARKET___UNIQUE_AISLES__DIAGNOSTICCHAIN_MAP = eINSTANCE.getSupermarket__UniqueAisles__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link supermarket.impl.ProductImpl <em>Product</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see supermarket.impl.ProductImpl
		 * @see supermarket.impl.SupermarketPackageImpl#getProduct()
		 * @generated
		 */
		EClass PRODUCT = eINSTANCE.getProduct();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PRODUCT__NAME = eINSTANCE.getProduct_Name();

		/**
		 * The meta object literal for the '<em><b>Price</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PRODUCT__PRICE = eINSTANCE.getProduct_Price();

		/**
		 * The meta object literal for the '<em><b>Package Quantity</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PRODUCT__PACKAGE_QUANTITY = eINSTANCE.getProduct_PackageQuantity();

		/**
		 * The meta object literal for the '<em><b>Unit</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PRODUCT__UNIT = eINSTANCE.getProduct_Unit();

		/**
		 * The meta object literal for the '<em><b>Available</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PRODUCT__AVAILABLE = eINSTANCE.getProduct_Available();

		/**
		 * The meta object literal for the '<em><b>Ingredient</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PRODUCT__INGREDIENT = eINSTANCE.getProduct_Ingredient();

		/**
		 * The meta object literal for the '<em><b>Valid Unit</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation PRODUCT___VALID_UNIT__DIAGNOSTICCHAIN_MAP = eINSTANCE.getProduct__ValidUnit__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Non Negative Price</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation PRODUCT___NON_NEGATIVE_PRICE__DIAGNOSTICCHAIN_MAP = eINSTANCE.getProduct__NonNegativePrice__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Name Not Empty</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation PRODUCT___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP = eINSTANCE.getProduct__NameNotEmpty__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Positive Package Quantity</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation PRODUCT___POSITIVE_PACKAGE_QUANTITY__DIAGNOSTICCHAIN_MAP = eINSTANCE.getProduct__PositivePackageQuantity__DiagnosticChain_Map();

	}

} //SupermarketPackage
