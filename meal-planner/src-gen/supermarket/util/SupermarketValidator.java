/**
 */
package supermarket.util;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

import supermarket.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see supermarket.SupermarketPackage
 * @generated
 */
public class SupermarketValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final SupermarketValidator INSTANCE = new SupermarketValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "supermarket";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Products' of 'Supermarket'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SUPERMARKET__UNIQUE_PRODUCTS = 1;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Products In Known Aisles' of 'Supermarket'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SUPERMARKET__PRODUCTS_IN_KNOWN_AISLES = 2;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Aisles' of 'Supermarket'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SUPERMARKET__UNIQUE_AISLES = 3;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Valid Unit' of 'Product'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int PRODUCT__VALID_UNIT = 4;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Non Negative Price' of 'Product'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int PRODUCT__NON_NEGATIVE_PRICE = 5;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Not Empty' of 'Product'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int PRODUCT__NAME_NOT_EMPTY = 6;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Positive Package Quantity' of 'Product'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int PRODUCT__POSITIVE_PACKAGE_QUANTITY = 7;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 7;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public SupermarketValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
	  return SupermarketPackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics, Map<Object, Object> context) {
		switch (classifierID) {
			case SupermarketPackage.SUPERMARKET:
				return validateSupermarket((Supermarket)value, diagnostics, context);
			case SupermarketPackage.PRODUCT:
				return validateProduct((Product)value, diagnostics, context);
			default:
				return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSupermarket(Supermarket supermarket, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(supermarket, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(supermarket, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(supermarket, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(supermarket, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(supermarket, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(supermarket, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(supermarket, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(supermarket, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(supermarket, diagnostics, context);
		if (result || diagnostics != null) result &= validateSupermarket_UniqueAisles(supermarket, diagnostics, context);
		if (result || diagnostics != null) result &= validateSupermarket_UniqueProducts(supermarket, diagnostics, context);
		if (result || diagnostics != null) result &= validateSupermarket_ProductsInKnownAisles(supermarket, diagnostics, context);
		return result;
	}

	/**
	 * Validates the UniqueAisles constraint of '<em>Supermarket</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSupermarket_UniqueAisles(Supermarket supermarket, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return supermarket.UniqueAisles(diagnostics, context);
	}

	/**
	 * Validates the UniqueProducts constraint of '<em>Supermarket</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSupermarket_UniqueProducts(Supermarket supermarket, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return supermarket.UniqueProducts(diagnostics, context);
	}

	/**
	 * Validates the ProductsInKnownAisles constraint of '<em>Supermarket</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSupermarket_ProductsInKnownAisles(Supermarket supermarket, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return supermarket.ProductsInKnownAisles(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateProduct(Product product, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(product, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(product, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(product, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(product, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(product, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(product, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(product, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(product, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(product, diagnostics, context);
		if (result || diagnostics != null) result &= validateProduct_PositivePackageQuantity(product, diagnostics, context);
		if (result || diagnostics != null) result &= validateProduct_ValidUnit(product, diagnostics, context);
		if (result || diagnostics != null) result &= validateProduct_NonNegativePrice(product, diagnostics, context);
		if (result || diagnostics != null) result &= validateProduct_NameNotEmpty(product, diagnostics, context);
		return result;
	}

	/**
	 * Validates the PositivePackageQuantity constraint of '<em>Product</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateProduct_PositivePackageQuantity(Product product, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return product.PositivePackageQuantity(diagnostics, context);
	}

	/**
	 * Validates the ValidUnit constraint of '<em>Product</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateProduct_ValidUnit(Product product, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return product.ValidUnit(diagnostics, context);
	}

	/**
	 * Validates the NonNegativePrice constraint of '<em>Product</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateProduct_NonNegativePrice(Product product, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return product.NonNegativePrice(diagnostics, context);
	}

	/**
	 * Validates the NameNotEmpty constraint of '<em>Product</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateProduct_NameNotEmpty(Product product, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return product.NameNotEmpty(diagnostics, context);
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //SupermarketValidator
