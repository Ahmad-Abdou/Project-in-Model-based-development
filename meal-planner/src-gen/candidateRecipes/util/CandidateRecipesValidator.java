/**
 */
package candidateRecipes.util;

import candidateRecipes.*;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see candidateRecipes.CandidateRecipesPackage
 * @generated
 */
public class CandidateRecipesValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final CandidateRecipesValidator INSTANCE = new CandidateRecipesValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "candidateRecipes";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'No Duplicate Recipes' of 'Candidate Recipes'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CANDIDATE_RECIPES__NO_DUPLICATE_RECIPES = 1;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 1;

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
	public CandidateRecipesValidator() {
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
	  return CandidateRecipesPackage.eINSTANCE;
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
			case CandidateRecipesPackage.CANDIDATE_RECIPES:
				return validateCandidateRecipes((CandidateRecipes)value, diagnostics, context);
			default:
				return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCandidateRecipes(CandidateRecipes candidateRecipes, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(candidateRecipes, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(candidateRecipes, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(candidateRecipes, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(candidateRecipes, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(candidateRecipes, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(candidateRecipes, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(candidateRecipes, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(candidateRecipes, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(candidateRecipes, diagnostics, context);
		if (result || diagnostics != null) result &= validateCandidateRecipes_NoDuplicateRecipes(candidateRecipes, diagnostics, context);
		return result;
	}

	/**
	 * Validates the NoDuplicateRecipes constraint of '<em>Candidate Recipes</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCandidateRecipes_NoDuplicateRecipes(CandidateRecipes candidateRecipes, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return candidateRecipes.NoDuplicateRecipes(diagnostics, context);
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

} //CandidateRecipesValidator
