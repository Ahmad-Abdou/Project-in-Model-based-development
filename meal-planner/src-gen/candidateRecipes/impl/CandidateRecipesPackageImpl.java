/**
 */
package candidateRecipes.impl;

import candidateRecipes.CandidateRecipes;
import candidateRecipes.CandidateRecipesFactory;
import candidateRecipes.CandidateRecipesPackage;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import recipebook.RecipebookPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class CandidateRecipesPackageImpl extends EPackageImpl implements CandidateRecipesPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass candidateRecipesEClass = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see candidateRecipes.CandidateRecipesPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private CandidateRecipesPackageImpl() {
		super(eNS_URI, CandidateRecipesFactory.eINSTANCE);
	}
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link CandidateRecipesPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static CandidateRecipesPackage init() {
		if (isInited) return (CandidateRecipesPackage)EPackage.Registry.INSTANCE.getEPackage(CandidateRecipesPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredCandidateRecipesPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		CandidateRecipesPackageImpl theCandidateRecipesPackage = registeredCandidateRecipesPackage instanceof CandidateRecipesPackageImpl ? (CandidateRecipesPackageImpl)registeredCandidateRecipesPackage : new CandidateRecipesPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		RecipebookPackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theCandidateRecipesPackage.createPackageContents();

		// Initialize created meta-data
		theCandidateRecipesPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theCandidateRecipesPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(CandidateRecipesPackage.eNS_URI, theCandidateRecipesPackage);
		return theCandidateRecipesPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getCandidateRecipes() {
		return candidateRecipesEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getCandidateRecipes_Recipes() {
		return (EReference)candidateRecipesEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CandidateRecipesFactory getCandidateRecipesFactory() {
		return (CandidateRecipesFactory)getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated) return;
		isCreated = true;

		// Create classes and their features
		candidateRecipesEClass = createEClass(CANDIDATE_RECIPES);
		createEReference(candidateRecipesEClass, CANDIDATE_RECIPES__RECIPES);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized) return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Obtain other dependent packages
		RecipebookPackage theRecipebookPackage = (RecipebookPackage)EPackage.Registry.INSTANCE.getEPackage(RecipebookPackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes

		// Initialize classes, features, and operations; add parameters
		initEClass(candidateRecipesEClass, CandidateRecipes.class, "CandidateRecipes", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getCandidateRecipes_Recipes(), theRecipebookPackage.getRecipe(), null, "recipes", null, 0, -1, CandidateRecipes.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Create resource
		createResource(eNS_URI);
	}

} //CandidateRecipesPackageImpl
