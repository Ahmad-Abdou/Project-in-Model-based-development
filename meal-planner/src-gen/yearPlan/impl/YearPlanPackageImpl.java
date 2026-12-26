/**
 */
package yearPlan.impl;

import mealSchedule.MealSchedulePackage;
import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EGenericType;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EValidator;
import org.eclipse.emf.ecore.impl.EPackageImpl;
import recipebook.RecipebookPackage;
import shoppingList.ShoppingListPackage;
import userPrefrences.UserPrefrencesPackage;
import yearPlan.WeekPlan;
import yearPlan.YearPlan;
import yearPlan.YearPlanFactory;
import yearPlan.YearPlanPackage;
import yearPlan.util.YearPlanValidator;

/**
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @generated
 */
public class YearPlanPackageImpl extends EPackageImpl implements YearPlanPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass yearPlanEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass weekPlanEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private YearPlanPackageImpl() {
		super(eNS_URI, YearPlanFactory.eINSTANCE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static YearPlanPackage init() {
		if (isInited)
			return (YearPlanPackage) EPackage.Registry.INSTANCE.getEPackage(YearPlanPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredYearPlanPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		YearPlanPackageImpl theYearPlanPackage = registeredYearPlanPackage instanceof YearPlanPackageImpl
		? (YearPlanPackageImpl) registeredYearPlanPackage
		: new YearPlanPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		MealSchedulePackage.eINSTANCE.eClass();
		RecipebookPackage.eINSTANCE.eClass();
		ShoppingListPackage.eINSTANCE.eClass();
		UserPrefrencesPackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theYearPlanPackage.createPackageContents();

		// Initialize created meta-data
		theYearPlanPackage.initializePackageContents();

		// Register package validator
		EValidator.Registry.INSTANCE.put(theYearPlanPackage, new EValidator.Descriptor() {
			@Override
			public EValidator getEValidator() {
				return YearPlanValidator.INSTANCE;
			}
		});

		// Mark meta-data to indicate it can't be changed
		theYearPlanPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(YearPlanPackage.eNS_URI, theYearPlanPackage);
		return theYearPlanPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getYearPlan() {
		return yearPlanEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getYearPlan_Year() {
		return (EAttribute) yearPlanEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getYearPlan_Weeks() {
		return (EReference) yearPlanEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getYearPlan__PositiveYear__DiagnosticChain_Map() {
		return yearPlanEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getYearPlan__UniqueWeekNumbers__DiagnosticChain_Map() {
		return yearPlanEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getWeekPlan() {
		return weekPlanEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getWeekPlan_Number() {
		return (EAttribute) weekPlanEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getWeekPlan_Preferences() {
		return (EReference) weekPlanEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getWeekPlan_Schedule() {
		return (EReference) weekPlanEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getWeekPlan_Shopping() {
		return (EReference) weekPlanEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getWeekPlan__ValidWeekNumber__DiagnosticChain_Map() {
		return weekPlanEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getWeekPlan__ScheduleMatchesWeek__DiagnosticChain_Map() {
		return weekPlanEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getWeekPlan__ShoppingMatchesWeek__DiagnosticChain_Map() {
		return weekPlanEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public YearPlanFactory getYearPlanFactory() {
		return (YearPlanFactory) getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated)
			return;
		isCreated = true;

		// Create classes and their features
		yearPlanEClass = createEClass(YEAR_PLAN);
		createEAttribute(yearPlanEClass, YEAR_PLAN__YEAR);
		createEReference(yearPlanEClass, YEAR_PLAN__WEEKS);
		createEOperation(yearPlanEClass, YEAR_PLAN___POSITIVE_YEAR__DIAGNOSTICCHAIN_MAP);
		createEOperation(yearPlanEClass, YEAR_PLAN___UNIQUE_WEEK_NUMBERS__DIAGNOSTICCHAIN_MAP);

		weekPlanEClass = createEClass(WEEK_PLAN);
		createEAttribute(weekPlanEClass, WEEK_PLAN__NUMBER);
		createEReference(weekPlanEClass, WEEK_PLAN__PREFERENCES);
		createEReference(weekPlanEClass, WEEK_PLAN__SCHEDULE);
		createEReference(weekPlanEClass, WEEK_PLAN__SHOPPING);
		createEOperation(weekPlanEClass, WEEK_PLAN___VALID_WEEK_NUMBER__DIAGNOSTICCHAIN_MAP);
		createEOperation(weekPlanEClass, WEEK_PLAN___SCHEDULE_MATCHES_WEEK__DIAGNOSTICCHAIN_MAP);
		createEOperation(weekPlanEClass, WEEK_PLAN___SHOPPING_MATCHES_WEEK__DIAGNOSTICCHAIN_MAP);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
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
		UserPrefrencesPackage theUserPrefrencesPackage = (UserPrefrencesPackage) EPackage.Registry.INSTANCE.getEPackage(UserPrefrencesPackage.eNS_URI);
		MealSchedulePackage theMealSchedulePackage = (MealSchedulePackage) EPackage.Registry.INSTANCE.getEPackage(MealSchedulePackage.eNS_URI);
		ShoppingListPackage theShoppingListPackage = (ShoppingListPackage) EPackage.Registry.INSTANCE.getEPackage(ShoppingListPackage.eNS_URI);

		// Initialize classes, features, and operations; add parameters
		initEClass(yearPlanEClass, YearPlan.class, "YearPlan", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getYearPlan_Year(), ecorePackage.getEInt(), "year", null, 1, 1, YearPlan.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getYearPlan_Weeks(), this.getWeekPlan(), null, "weeks", null, 0, -1, YearPlan.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		EOperation op = initEOperation(getYearPlan__PositiveYear__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "PositiveYear", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		EGenericType g1 = createEGenericType(ecorePackage.getEMap());
		EGenericType g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getYearPlan__UniqueWeekNumbers__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "UniqueWeekNumbers", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(weekPlanEClass, WeekPlan.class, "WeekPlan", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getWeekPlan_Number(), ecorePackage.getEInt(), "number", null, 1, 1, WeekPlan.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getWeekPlan_Preferences(), theUserPrefrencesPackage.getUserPrefrences(), null, "preferences", null, 0, 1, WeekPlan.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getWeekPlan_Schedule(), theMealSchedulePackage.getMealSchedule(), null, "schedule", null, 0, 1, WeekPlan.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getWeekPlan_Shopping(), theShoppingListPackage.getShoppingList(), null, "shopping", null, 0, 1, WeekPlan.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getWeekPlan__ValidWeekNumber__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "ValidWeekNumber", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getWeekPlan__ScheduleMatchesWeek__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "ScheduleMatchesWeek", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getWeekPlan__ShoppingMatchesWeek__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "ShoppingMatchesWeek", 0, 1, IS_UNIQUE, IS_ORDERED);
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
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createEcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore";
		addAnnotation(this, source, new String[] {});
		addAnnotation(yearPlanEClass, source, new String[] { "constraints", "UniqueWeekNumbers" });
		addAnnotation(weekPlanEClass, source, new String[] { "constraints", "ValidWeekNumber ScheduleMatchesWeek ShoppingMatchesWeek" });
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createPivotAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot";
		addAnnotation(getYearPlan__PositiveYear__DiagnosticChain_Map(), source, new String[] { "body", "self.year >= 1" });
		addAnnotation(getYearPlan__UniqueWeekNumbers__DiagnosticChain_Map(), source, new String[] { "body", "self.weeks->isUnique(number)" });
		addAnnotation(getWeekPlan__ValidWeekNumber__DiagnosticChain_Map(), source, new String[] { "body", "self.number >= 1 and self.number <= 53" });
		addAnnotation(getWeekPlan__ScheduleMatchesWeek__DiagnosticChain_Map(), source, new String[] { "body", "self.schedule = null or self.schedule.week = self.number" });
		addAnnotation(getWeekPlan__ShoppingMatchesWeek__DiagnosticChain_Map(), source, new String[] { "body", "self.shopping = null or self.shopping.week = self.number" });
	}

} //YearPlanPackageImpl
