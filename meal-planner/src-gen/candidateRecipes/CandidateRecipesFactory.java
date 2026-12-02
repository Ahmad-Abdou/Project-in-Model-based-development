/**
 */
package candidateRecipes;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see candidateRecipes.CandidateRecipesPackage
 * @generated
 */
public interface CandidateRecipesFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	CandidateRecipesFactory eINSTANCE = candidateRecipes.impl.CandidateRecipesFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Candidate Recipes</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Candidate Recipes</em>'.
	 * @generated
	 */
	CandidateRecipes createCandidateRecipes();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	CandidateRecipesPackage getCandidateRecipesPackage();

} //CandidateRecipesFactory
