/**
 */
package candidateRecipes;

import java.util.Map;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

import recipebook.Recipe;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Candidate Recipes</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link candidateRecipes.CandidateRecipes#getRecipes <em>Recipes</em>}</li>
 * </ul>
 *
 * @see candidateRecipes.CandidateRecipesPackage#getCandidateRecipes()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='NoDuplicateRecipes'"
 * @generated
 */
public interface CandidateRecipes extends EObject {
	/**
	 * Returns the value of the '<em><b>Recipes</b></em>' reference list.
	 * The list contents are of type {@link recipebook.Recipe}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Recipes</em>' reference list.
	 * @see candidateRecipes.CandidateRecipesPackage#getCandidateRecipes_Recipes()
	 * @model
	 * @generated
	 */
	EList<Recipe> getRecipes();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.recipes-&gt;isUnique(r | r)'"
	 * @generated
	 */
	boolean NoDuplicateRecipes(DiagnosticChain diagnostics, Map<Object, Object> context);

} // CandidateRecipes
