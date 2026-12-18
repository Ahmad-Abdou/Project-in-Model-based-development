/**
 */
package mealSchedule.impl;

import mealSchedule.Meal;
import mealSchedule.MealSchedule;
import mealSchedule.MealScheduleFactory;
import mealSchedule.MealSchedulePackage;

import mealSchedule.util.MealScheduleValidator;
import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EGenericType;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.eclipse.emf.ecore.EValidator;
import org.eclipse.emf.ecore.impl.EPackageImpl;

import recipebook.RecipebookPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class MealSchedulePackageImpl extends EPackageImpl implements MealSchedulePackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass mealScheduleEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass mealEClass = null;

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
	 * @see mealSchedule.MealSchedulePackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private MealSchedulePackageImpl() {
		super(eNS_URI, MealScheduleFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link MealSchedulePackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static MealSchedulePackage init() {
		if (isInited)
			return (MealSchedulePackage) EPackage.Registry.INSTANCE.getEPackage(MealSchedulePackage.eNS_URI);

		// Obtain or create and register package
		Object registeredMealSchedulePackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		MealSchedulePackageImpl theMealSchedulePackage = registeredMealSchedulePackage instanceof MealSchedulePackageImpl
				? (MealSchedulePackageImpl) registeredMealSchedulePackage
				: new MealSchedulePackageImpl();

		isInited = true;

		// Initialize simple dependencies
		RecipebookPackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theMealSchedulePackage.createPackageContents();

		// Initialize created meta-data
		theMealSchedulePackage.initializePackageContents();

		// Register package validator
		EValidator.Registry.INSTANCE.put(theMealSchedulePackage, new EValidator.Descriptor() {
			@Override
			public EValidator getEValidator() {
				return MealScheduleValidator.INSTANCE;
			}
		});

		// Mark meta-data to indicate it can't be changed
		theMealSchedulePackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(MealSchedulePackage.eNS_URI, theMealSchedulePackage);
		return theMealSchedulePackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getMealSchedule() {
		return mealScheduleEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMealSchedule_Week() {
		return (EAttribute) mealScheduleEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getMealSchedule_Meals() {
		return (EReference) mealScheduleEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMealSchedule__PositiveWeek__DiagnosticChain_Map() {
		return mealScheduleEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMealSchedule__NoDuplicateSlots__DiagnosticChain_Map() {
		return mealScheduleEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getMeal() {
		return mealEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMeal_Day() {
		return (EAttribute) mealEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMeal_MealType() {
		return (EAttribute) mealEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMeal_Servings() {
		return (EAttribute) mealEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getMeal_Recipe() {
		return (EReference) mealEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMeal__ValidDay__DiagnosticChain_Map() {
		return mealEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMeal__PositiveServings__DiagnosticChain_Map() {
		return mealEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getMeal__ValidMealType__DiagnosticChain_Map() {
		return mealEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MealScheduleFactory getMealScheduleFactory() {
		return (MealScheduleFactory) getEFactoryInstance();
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
		mealScheduleEClass = createEClass(MEAL_SCHEDULE);
		createEAttribute(mealScheduleEClass, MEAL_SCHEDULE__WEEK);
		createEReference(mealScheduleEClass, MEAL_SCHEDULE__MEALS);
		createEOperation(mealScheduleEClass, MEAL_SCHEDULE___POSITIVE_WEEK__DIAGNOSTICCHAIN_MAP);
		createEOperation(mealScheduleEClass, MEAL_SCHEDULE___NO_DUPLICATE_SLOTS__DIAGNOSTICCHAIN_MAP);

		mealEClass = createEClass(MEAL);
		createEAttribute(mealEClass, MEAL__DAY);
		createEAttribute(mealEClass, MEAL__MEAL_TYPE);
		createEAttribute(mealEClass, MEAL__SERVINGS);
		createEReference(mealEClass, MEAL__RECIPE);
		createEOperation(mealEClass, MEAL___VALID_DAY__DIAGNOSTICCHAIN_MAP);
		createEOperation(mealEClass, MEAL___POSITIVE_SERVINGS__DIAGNOSTICCHAIN_MAP);
		createEOperation(mealEClass, MEAL___VALID_MEAL_TYPE__DIAGNOSTICCHAIN_MAP);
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
		initEClass(mealScheduleEClass, MealSchedule.class, "MealSchedule", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getMealSchedule_Week(), ecorePackage.getEInt(), "week", null, 1, 1, MealSchedule.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getMealSchedule_Meals(), this.getMeal(), null, "meals", null, 0, -1, MealSchedule.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		EOperation op = initEOperation(getMealSchedule__PositiveWeek__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"PositiveWeek", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		EGenericType g1 = createEGenericType(ecorePackage.getEMap());
		EGenericType g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getMealSchedule__NoDuplicateSlots__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"NoDuplicateSlots", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(mealEClass, Meal.class, "Meal", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getMeal_Day(), ecorePackage.getEString(), "day", null, 1, 1, Meal.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMeal_MealType(), ecorePackage.getEString(), "mealType", null, 1, 1, Meal.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMeal_Servings(), ecorePackage.getEInt(), "servings", null, 1, 1, Meal.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getMeal_Recipe(), theRecipebookPackage.getRecipe(), null, "recipe", null, 0, 1, Meal.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getMeal__ValidDay__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "ValidDay", 0, 1,
				IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getMeal__PositiveServings__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"PositiveServings", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getMeal__ValidMealType__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "ValidMealType",
				0, 1, IS_UNIQUE, IS_ORDERED);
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
		addAnnotation(mealScheduleEClass, source, new String[] { "constraints", "NoDuplicateSlots" });
		addAnnotation(mealEClass, source, new String[] { "constraints", "ValidMealType" });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createPivotAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot";
		addAnnotation(getMealSchedule__PositiveWeek__DiagnosticChain_Map(), source,
				new String[] { "body", "self.week >= 1" });
		addAnnotation(getMealSchedule__NoDuplicateSlots__DiagnosticChain_Map(), source,
				new String[] { "body", "self.meals->isUnique(m | m.day.concat(\'/\').concat(m.mealType))" });
		addAnnotation(getMeal__ValidDay__DiagnosticChain_Map(), source, new String[] { "body",
				"self.day = \'Monday\' or self.day = \'Tuesday\' or self.day = \'Wednesday\' or self.day = \'Thursday\' or self.day = \'Friday\' or self.day = \'Saturday\' or self.day = \'Sunday\'" });
		addAnnotation(getMeal__PositiveServings__DiagnosticChain_Map(), source,
				new String[] { "body", "self.servings > 0" });
		addAnnotation(getMeal__ValidMealType__DiagnosticChain_Map(), source, new String[] { "body",
				"self.mealType = \'Breakfast\' or self.mealType = \'Lunch\' or self.mealType = \'Dinner\'" });
	}

} //MealSchedulePackageImpl
