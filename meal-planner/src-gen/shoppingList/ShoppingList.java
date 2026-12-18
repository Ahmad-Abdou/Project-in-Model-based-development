/**
 */
package shoppingList;

import java.util.Map;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Shopping List</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link shoppingList.ShoppingList#getWeek <em>Week</em>}</li>
 *   <li>{@link shoppingList.ShoppingList#getAisles <em>Aisles</em>}</li>
 * </ul>
 *
 * @see shoppingList.ShoppingListPackage#getShoppingList()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='UniqueAisleNames'"
 * @generated
 */
public interface ShoppingList extends EObject {
	/**
	 * Returns the value of the '<em><b>Week</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Week</em>' attribute.
	 * @see #setWeek(int)
	 * @see shoppingList.ShoppingListPackage#getShoppingList_Week()
	 * @model required="true"
	 * @generated
	 */
	int getWeek();

	/**
	 * Sets the value of the '{@link shoppingList.ShoppingList#getWeek <em>Week</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Week</em>' attribute.
	 * @see #getWeek()
	 * @generated
	 */
	void setWeek(int value);

	/**
	 * Returns the value of the '<em><b>Aisles</b></em>' containment reference list.
	 * The list contents are of type {@link shoppingList.Aisle}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Aisles</em>' containment reference list.
	 * @see shoppingList.ShoppingListPackage#getShoppingList_Aisles()
	 * @model containment="true"
	 * @generated
	 */
	EList<Aisle> getAisles();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.week &gt;= 1'"
	 * @generated
	 */
	boolean PositiveWeek(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.aisles-&gt;isUnique(name)'"
	 * @generated
	 */
	boolean UniqueAisleNames(DiagnosticChain diagnostics, Map<Object, Object> context);

} // ShoppingList
