/**
 */
package recipebook;

import java.util.Map;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Recipe Ingredient</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link recipebook.RecipeIngredient#getQuantity <em>Quantity</em>}</li>
 *   <li>{@link recipebook.RecipeIngredient#getUnit <em>Unit</em>}</li>
 *   <li>{@link recipebook.RecipeIngredient#getIngredient <em>Ingredient</em>}</li>
 * </ul>
 *
 * @see recipebook.RecipebookPackage#getRecipeIngredient()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='PositiveQuantity'"
 * @generated
 */
public interface RecipeIngredient extends EObject {
	/**
	 * Returns the value of the '<em><b>Quantity</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Quantity</em>' attribute.
	 * @see #setQuantity(double)
	 * @see recipebook.RecipebookPackage#getRecipeIngredient_Quantity()
	 * @model required="true"
	 * @generated
	 */
	double getQuantity();

	/**
	 * Sets the value of the '{@link recipebook.RecipeIngredient#getQuantity <em>Quantity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Quantity</em>' attribute.
	 * @see #getQuantity()
	 * @generated
	 */
	void setQuantity(double value);

	/**
	 * Returns the value of the '<em><b>Unit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Unit</em>' attribute.
	 * @see #setUnit(String)
	 * @see recipebook.RecipebookPackage#getRecipeIngredient_Unit()
	 * @model required="true"
	 * @generated
	 */
	String getUnit();

	/**
	 * Sets the value of the '{@link recipebook.RecipeIngredient#getUnit <em>Unit</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Unit</em>' attribute.
	 * @see #getUnit()
	 * @generated
	 */
	void setUnit(String value);

	/**
	 * Returns the value of the '<em><b>Ingredient</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ingredient</em>' reference.
	 * @see #setIngredient(Ingredient)
	 * @see recipebook.RecipebookPackage#getRecipeIngredient_Ingredient()
	 * @model required="true"
	 * @generated
	 */
	Ingredient getIngredient();

	/**
	 * Sets the value of the '{@link recipebook.RecipeIngredient#getIngredient <em>Ingredient</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Ingredient</em>' reference.
	 * @see #getIngredient()
	 * @generated
	 */
	void setIngredient(Ingredient value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.quantity &gt; 0'"
	 * @generated
	 */
	boolean PositiveQuantity(DiagnosticChain diagnostics, Map<Object, Object> context);

} // RecipeIngredient
