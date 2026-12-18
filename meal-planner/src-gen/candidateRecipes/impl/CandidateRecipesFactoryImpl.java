/**
 */
package candidateRecipes.impl;

import candidateRecipes.*;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class CandidateRecipesFactoryImpl extends EFactoryImpl implements CandidateRecipesFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static CandidateRecipesFactory init() {
		try {
			CandidateRecipesFactory theCandidateRecipesFactory = (CandidateRecipesFactory)EPackage.Registry.INSTANCE.getEFactory(CandidateRecipesPackage.eNS_URI);
			if (theCandidateRecipesFactory != null) {
				return theCandidateRecipesFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new CandidateRecipesFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CandidateRecipesFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
			case CandidateRecipesPackage.CANDIDATE_RECIPES: return createCandidateRecipes();
			default:
				throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CandidateRecipes createCandidateRecipes() {
		CandidateRecipesImpl candidateRecipes = new CandidateRecipesImpl();
		return candidateRecipes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CandidateRecipesPackage getCandidateRecipesPackage() {
		return (CandidateRecipesPackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static CandidateRecipesPackage getPackage() {
		return CandidateRecipesPackage.eINSTANCE;
	}

} //CandidateRecipesFactoryImpl
