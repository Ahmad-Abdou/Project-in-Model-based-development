/**
 */
package candidateRecipes;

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
 * @see candidateRecipes.CandidateRecipesFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore"
 * @generated
 */
public interface CandidateRecipesPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "candidateRecipes";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.example.org/candidateRecipes";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "candidateRecipes";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	CandidateRecipesPackage eINSTANCE = candidateRecipes.impl.CandidateRecipesPackageImpl.init();

	/**
	 * The meta object id for the '{@link candidateRecipes.impl.CandidateRecipesImpl <em>Candidate Recipes</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see candidateRecipes.impl.CandidateRecipesImpl
	 * @see candidateRecipes.impl.CandidateRecipesPackageImpl#getCandidateRecipes()
	 * @generated
	 */
	int CANDIDATE_RECIPES = 0;

	/**
	 * The feature id for the '<em><b>Recipes</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CANDIDATE_RECIPES__RECIPES = 0;

	/**
	 * The number of structural features of the '<em>Candidate Recipes</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CANDIDATE_RECIPES_FEATURE_COUNT = 1;

	/**
	 * The operation id for the '<em>No Duplicate Recipes</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CANDIDATE_RECIPES___NO_DUPLICATE_RECIPES__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The number of operations of the '<em>Candidate Recipes</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CANDIDATE_RECIPES_OPERATION_COUNT = 1;


	/**
	 * Returns the meta object for class '{@link candidateRecipes.CandidateRecipes <em>Candidate Recipes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Candidate Recipes</em>'.
	 * @see candidateRecipes.CandidateRecipes
	 * @generated
	 */
	EClass getCandidateRecipes();

	/**
	 * Returns the meta object for the reference list '{@link candidateRecipes.CandidateRecipes#getRecipes <em>Recipes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Recipes</em>'.
	 * @see candidateRecipes.CandidateRecipes#getRecipes()
	 * @see #getCandidateRecipes()
	 * @generated
	 */
	EReference getCandidateRecipes_Recipes();

	/**
	 * Returns the meta object for the '{@link candidateRecipes.CandidateRecipes#NoDuplicateRecipes(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>No Duplicate Recipes</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>No Duplicate Recipes</em>' operation.
	 * @see candidateRecipes.CandidateRecipes#NoDuplicateRecipes(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getCandidateRecipes__NoDuplicateRecipes__DiagnosticChain_Map();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	CandidateRecipesFactory getCandidateRecipesFactory();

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
		 * The meta object literal for the '{@link candidateRecipes.impl.CandidateRecipesImpl <em>Candidate Recipes</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see candidateRecipes.impl.CandidateRecipesImpl
		 * @see candidateRecipes.impl.CandidateRecipesPackageImpl#getCandidateRecipes()
		 * @generated
		 */
		EClass CANDIDATE_RECIPES = eINSTANCE.getCandidateRecipes();

		/**
		 * The meta object literal for the '<em><b>Recipes</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CANDIDATE_RECIPES__RECIPES = eINSTANCE.getCandidateRecipes_Recipes();

		/**
		 * The meta object literal for the '<em><b>No Duplicate Recipes</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CANDIDATE_RECIPES___NO_DUPLICATE_RECIPES__DIAGNOSTICCHAIN_MAP = eINSTANCE.getCandidateRecipes__NoDuplicateRecipes__DiagnosticChain_Map();

	}

} //CandidateRecipesPackage
