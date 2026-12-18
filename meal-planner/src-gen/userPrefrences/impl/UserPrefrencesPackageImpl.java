/**
 */
package userPrefrences.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EGenericType;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.eclipse.emf.ecore.EValidator;
import org.eclipse.emf.ecore.impl.EPackageImpl;

import recipebook.RecipebookPackage;

import userPrefrences.UserPrefrences;
import userPrefrences.UserPrefrencesFactory;
import userPrefrences.UserPrefrencesPackage;
import userPrefrences.util.UserPrefrencesValidator;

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

		// Register package validator
		EValidator.Registry.INSTANCE.put(theUserPrefrencesPackage, new EValidator.Descriptor() {
			@Override
			public EValidator getEValidator() {
				return UserPrefrencesValidator.INSTANCE;
			}
		});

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
	public EOperation getUserPrefrences__ValidCookingTime__DiagnosticChain_Map() {
		return userPrefrencesEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getUserPrefrences__PositiveNumberOfPeople__DiagnosticChain_Map() {
		return userPrefrencesEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getUserPrefrences__ValidCalories__DiagnosticChain_Map() {
		return userPrefrencesEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getUserPrefrences__ValidWeeklyBudget__DiagnosticChain_Map() {
		return userPrefrencesEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getUserPrefrences__ValidDaysPerWeek__DiagnosticChain_Map() {
		return userPrefrencesEClass.getEOperations().get(4);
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
		createEOperation(userPrefrencesEClass, USER_PREFRENCES___VALID_COOKING_TIME__DIAGNOSTICCHAIN_MAP);
		createEOperation(userPrefrencesEClass, USER_PREFRENCES___POSITIVE_NUMBER_OF_PEOPLE__DIAGNOSTICCHAIN_MAP);
		createEOperation(userPrefrencesEClass, USER_PREFRENCES___VALID_CALORIES__DIAGNOSTICCHAIN_MAP);
		createEOperation(userPrefrencesEClass, USER_PREFRENCES___VALID_WEEKLY_BUDGET__DIAGNOSTICCHAIN_MAP);
		createEOperation(userPrefrencesEClass, USER_PREFRENCES___VALID_DAYS_PER_WEEK__DIAGNOSTICCHAIN_MAP);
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
		initEAttribute(getUserPrefrences_NumberOfPeople(), ecorePackage.getEInt(), "numberOfPeople", null, 1, 1,
				UserPrefrences.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getUserPrefrences_WeeklyBudget(), ecorePackage.getEDouble(), "weeklyBudget", null, 1, 1,
				UserPrefrences.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getUserPrefrences_MaxCookingTime(), ecorePackage.getEInt(), "maxCookingTime", null, 1, 1,
				UserPrefrences.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getUserPrefrences_MaxKcal(), ecorePackage.getEDoubleObject(), "maxKcal", null, 0, 1,
				UserPrefrences.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getUserPrefrences_DaysPerWeek(), ecorePackage.getEInt(), "daysPerWeek", null, 1, 1,
				UserPrefrences.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEReference(getUserPrefrences_ExcludeIngredients(), theRecipebookPackage.getIngredient(), null,
				"excludeIngredients", null, 0, -1, UserPrefrences.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE,
				!IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getUserPrefrences_VegetarianOnly(), ecorePackage.getEBoolean(), "vegetarianOnly", null, 1, 1,
				UserPrefrences.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);

		EOperation op = initEOperation(getUserPrefrences__ValidCookingTime__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "ValidCookingTime", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		EGenericType g1 = createEGenericType(ecorePackage.getEMap());
		EGenericType g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getUserPrefrences__PositiveNumberOfPeople__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "PositiveNumberOfPeople", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getUserPrefrences__ValidCalories__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"ValidCalories", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getUserPrefrences__ValidWeeklyBudget__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"ValidWeeklyBudget", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getUserPrefrences__ValidDaysPerWeek__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"ValidDaysPerWeek", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/emf/2002/Ecore
		createEcoreAnnotations();
		// http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot
		createPivotAnnotations();
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createEcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore";
		addAnnotation(this, source, new String[] {});
		addAnnotation(userPrefrencesEClass, source, new String[] { "constraints", "ValidDaysPerWeek" });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createPivotAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot";
		addAnnotation(getUserPrefrences__ValidCookingTime__DiagnosticChain_Map(), source,
				new String[] { "body", "self.maxCookingTime >= 0" });
		addAnnotation(getUserPrefrences__PositiveNumberOfPeople__DiagnosticChain_Map(), source,
				new String[] { "body", "self.numberOfPeople > 0" });
		addAnnotation(getUserPrefrences__ValidCalories__DiagnosticChain_Map(), source,
				new String[] { "body", "self.maxKcal = null or self.maxKcal >= 0" });
		addAnnotation(getUserPrefrences__ValidWeeklyBudget__DiagnosticChain_Map(), source,
				new String[] { "body", "self.weeklyBudget >= 0" });
		addAnnotation(getUserPrefrences__ValidDaysPerWeek__DiagnosticChain_Map(), source,
				new String[] { "body", "self.daysPerWeek >= 1 and self.daysPerWeek <= 7" });
	}

} //UserPrefrencesPackageImpl
