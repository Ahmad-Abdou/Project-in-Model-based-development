/**
 */
package userPrefrences.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import recipebook.RecipebookPackage;

import userPrefrences.UserPrefrences;
import userPrefrences.UserPrefrencesFactory;
import userPrefrences.UserPrefrencesPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class UserPrefrencesPackageImpl extends EPackageImpl implements UserPrefrencesPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass userPrefrencesEClass = null;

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
	 * @see userPrefrences.UserPrefrencesPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private UserPrefrencesPackageImpl() {
		super(eNS_URI, UserPrefrencesFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link UserPrefrencesPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static UserPrefrencesPackage init() {
		if (isInited)
			return (UserPrefrencesPackage) EPackage.Registry.INSTANCE.getEPackage(UserPrefrencesPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredUserPrefrencesPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		UserPrefrencesPackageImpl theUserPrefrencesPackage = registeredUserPrefrencesPackage instanceof UserPrefrencesPackageImpl
				? (UserPrefrencesPackageImpl) registeredUserPrefrencesPackage
				: new UserPrefrencesPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		RecipebookPackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theUserPrefrencesPackage.createPackageContents();

		// Initialize created meta-data
		theUserPrefrencesPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theUserPrefrencesPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(UserPrefrencesPackage.eNS_URI, theUserPrefrencesPackage);
		return theUserPrefrencesPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getUserPrefrences() {
		return userPrefrencesEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getUserPrefrences_NumberOfPeople() {
		return (EAttribute) userPrefrencesEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getUserPrefrences_WeeklyBudget() {
		return (EAttribute) userPrefrencesEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getUserPrefrences_MaxCookingTime() {
		return (EAttribute) userPrefrencesEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getUserPrefrences_MaxKcal() {
		return (EAttribute) userPrefrencesEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getUserPrefrences_DaysPerWeek() {
		return (EAttribute) userPrefrencesEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getUserPrefrences_ExcludeIngredients() {
		return (EReference) userPrefrencesEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getUserPrefrences_VegetarianOnly() {
		return (EAttribute) userPrefrencesEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public UserPrefrencesFactory getUserPrefrencesFactory() {
		return (UserPrefrencesFactory) getEFactoryInstance();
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
		if (isCreated)
			return;
		isCreated = true;

		// Create classes and their features
		userPrefrencesEClass = createEClass(USER_PREFRENCES);
		createEAttribute(userPrefrencesEClass, USER_PREFRENCES__NUMBER_OF_PEOPLE);
		createEAttribute(userPrefrencesEClass, USER_PREFRENCES__WEEKLY_BUDGET);
		createEAttribute(userPrefrencesEClass, USER_PREFRENCES__MAX_COOKING_TIME);
		createEAttribute(userPrefrencesEClass, USER_PREFRENCES__MAX_KCAL);
		createEAttribute(userPrefrencesEClass, USER_PREFRENCES__DAYS_PER_WEEK);
		createEReference(userPrefrencesEClass, USER_PREFRENCES__EXCLUDE_INGREDIENTS);
		createEAttribute(userPrefrencesEClass, USER_PREFRENCES__VEGETARIAN_ONLY);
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
		if (isInitialized)
			return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Obtain other dependent packages
		RecipebookPackage theRecipebookPackage = (RecipebookPackage) EPackage.Registry.INSTANCE
				.getEPackage(RecipebookPackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes

		// Initialize classes, features, and operations; add parameters
		initEClass(userPrefrencesEClass, UserPrefrences.class, "UserPrefrences", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getUserPrefrences_NumberOfPeople(), ecorePackage.getEInt(), "numberOfPeople", null, 0, 1,
				UserPrefrences.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getUserPrefrences_WeeklyBudget(), ecorePackage.getEDouble(), "weeklyBudget", null, 0, 1,
				UserPrefrences.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getUserPrefrences_MaxCookingTime(), ecorePackage.getEInt(), "maxCookingTime", null, 0, 1,
				UserPrefrences.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getUserPrefrences_MaxKcal(), ecorePackage.getEDoubleObject(), "maxKcal", null, 0, 1,
				UserPrefrences.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getUserPrefrences_DaysPerWeek(), ecorePackage.getEInt(), "daysPerWeek", null, 0, 1,
				UserPrefrences.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEReference(getUserPrefrences_ExcludeIngredients(), theRecipebookPackage.getIngredient(), null,
				"excludeIngredients", null, 0, -1, UserPrefrences.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE,
				!IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getUserPrefrences_VegetarianOnly(), ecorePackage.getEBoolean(), "vegetarianOnly", null, 0, 1,
				UserPrefrences.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		// Create resource
		createResource(eNS_URI);
	}

} //UserPrefrencesPackageImpl
