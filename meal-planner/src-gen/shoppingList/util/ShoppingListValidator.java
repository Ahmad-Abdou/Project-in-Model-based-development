/**
 */
package shoppingList.util;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

import shoppingList.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see shoppingList.ShoppingListPackage
 * @generated
 */
public class ShoppingListValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final ShoppingListValidator INSTANCE = new ShoppingListValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "shoppingList";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Positive Week' of 'Shopping List'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SHOPPING_LIST__POSITIVE_WEEK = 1;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Aisle Names' of 'Shopping List'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SHOPPING_LIST__UNIQUE_AISLE_NAMES = 2;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Item Names' of 'Aisle'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int AISLE__UNIQUE_ITEM_NAMES = 3;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Not Empty' of 'Aisle'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int AISLE__NAME_NOT_EMPTY = 4;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Positive Quantity' of 'Item'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int ITEM__POSITIVE_QUANTITY = 5;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Buy Quantity Covers Need' of 'Item'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int ITEM__BUY_QUANTITY_COVERS_NEED = 6;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Non Negative Price' of 'Item'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int ITEM__NON_NEGATIVE_PRICE = 7;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Name Not Empty' of 'Item'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int ITEM__NAME_NOT_EMPTY = 8;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 8;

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
	public ShoppingListValidator() {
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
		return ShoppingListPackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		switch (classifierID) {
		case ShoppingListPackage.SHOPPING_LIST:
			return validateShoppingList((ShoppingList) value, diagnostics, context);
		case ShoppingListPackage.AISLE:
			return validateAisle((Aisle) value, diagnostics, context);
		case ShoppingListPackage.ITEM:
			return validateItem((Item) value, diagnostics, context);
		default:
			return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateShoppingList(ShoppingList shoppingList, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(shoppingList, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(shoppingList, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(shoppingList, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(shoppingList, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(shoppingList, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(shoppingList, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(shoppingList, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(shoppingList, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(shoppingList, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateShoppingList_UniqueAisleNames(shoppingList, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateShoppingList_PositiveWeek(shoppingList, diagnostics, context);
		return result;
	}

	/**
	 * Validates the UniqueAisleNames constraint of '<em>Shopping List</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateShoppingList_UniqueAisleNames(ShoppingList shoppingList, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return shoppingList.UniqueAisleNames(diagnostics, context);
	}

	/**
	 * Validates the PositiveWeek constraint of '<em>Shopping List</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateShoppingList_PositiveWeek(ShoppingList shoppingList, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return shoppingList.PositiveWeek(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAisle(Aisle aisle, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(aisle, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(aisle, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(aisle, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(aisle, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(aisle, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(aisle, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(aisle, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(aisle, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(aisle, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateAisle_NameNotEmpty(aisle, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateAisle_UniqueItemNames(aisle, diagnostics, context);
		return result;
	}

	/**
	 * Validates the NameNotEmpty constraint of '<em>Aisle</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAisle_NameNotEmpty(Aisle aisle, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return aisle.NameNotEmpty(diagnostics, context);
	}

	/**
	 * Validates the UniqueItemNames constraint of '<em>Aisle</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAisle_UniqueItemNames(Aisle aisle, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return aisle.UniqueItemNames(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateItem(Item item, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(item, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(item, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(item, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(item, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(item, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(item, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(item, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(item, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(item, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateItem_NameNotEmpty(item, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateItem_PositiveQuantity(item, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateItem_BuyQuantityCoversNeed(item, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateItem_NonNegativePrice(item, diagnostics, context);
		return result;
	}

	/**
	 * Validates the NameNotEmpty constraint of '<em>Item</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateItem_NameNotEmpty(Item item, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return item.NameNotEmpty(diagnostics, context);
	}

	/**
	 * Validates the PositiveQuantity constraint of '<em>Item</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateItem_PositiveQuantity(Item item, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return item.PositiveQuantity(diagnostics, context);
	}

	/**
	 * Validates the BuyQuantityCoversNeed constraint of '<em>Item</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateItem_BuyQuantityCoversNeed(Item item, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return item.BuyQuantityCoversNeed(diagnostics, context);
	}

	/**
	 * Validates the NonNegativePrice constraint of '<em>Item</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateItem_NonNegativePrice(Item item, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return item.NonNegativePrice(diagnostics, context);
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

} //ShoppingListValidator
