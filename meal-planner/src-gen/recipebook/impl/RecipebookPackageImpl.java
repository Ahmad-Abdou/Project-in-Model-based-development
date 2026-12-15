/**
 */
package recipebook.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EGenericType;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.eclipse.emf.ecore.EValidator;
import org.eclipse.emf.ecore.impl.EPackageImpl;

import recipebook.Ingredient;
import recipebook.Recipe;
import recipebook.RecipeBook;
import recipebook.RecipeIngredient;
import recipebook.RecipebookFactory;
import recipebook.RecipebookPackage;
import recipebook.Suitability;
import recipebook.util.RecipebookValidator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class RecipebookPackageImpl extends EPackageImpl implements RecipebookPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass recipeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass ingredientEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass recipeIngredientEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass recipeBookEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum suitabilityEEnum = null;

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
	 * @see recipebook.RecipebookPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private RecipebookPackageImpl() {
		super(eNS_URI, RecipebookFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link RecipebookPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static RecipebookPackage init() {
		if (isInited)
			return (RecipebookPackage) EPackage.Registry.INSTANCE.getEPackage(RecipebookPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredRecipebookPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		RecipebookPackageImpl theRecipebookPackage = registeredRecipebookPackage instanceof RecipebookPackageImpl
				? (RecipebookPackageImpl) registeredRecipebookPackage
				: new RecipebookPackageImpl();

		isInited = true;

		// Create package meta-data objects
		theRecipebookPackage.createPackageContents();

		// Initialize created meta-data
		theRecipebookPackage.initializePackageContents();

		// Register package validator
		EValidator.Registry.INSTANCE.put(theRecipebookPackage, new EValidator.Descriptor() {
			@Override
			public EValidator getEValidator() {
				return RecipebookValidator.INSTANCE;
			}
		});

		// Mark meta-data to indicate it can't be changed
		theRecipebookPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(RecipebookPackage.eNS_URI, theRecipebookPackage);
		return theRecipebookPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRecipe() {
		return recipeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRecipe_Name() {
		return (EAttribute) recipeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRecipe_Servings() {
		return (EAttribute) recipeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRecipe_TimeToCook() {
		return (EAttribute) recipeEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRecipe_Instructions() {
		return (EAttribute) recipeEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getRecipe_Ingredients() {
		return (EReference) recipeEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRecipe_Carbs() {
		return (EAttribute) recipeEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRecipe_Protein() {
		return (EAttribute) recipeEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRecipe_Fats() {
		return (EAttribute) recipeEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRecipe_Kcal() {
		return (EAttribute) recipeEClass.getEStructuralFeatures().get(8);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRecipe_BreakfastSuitability() {
		return (EAttribute) recipeEClass.getEStructuralFeatures().get(9);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRecipe_LunchSuitability() {
		return (EAttribute) recipeEClass.getEStructuralFeatures().get(10);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRecipe_DinnerSuitability() {
		return (EAttribute) recipeEClass.getEStructuralFeatures().get(11);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRecipe_Vegetarian() {
		return (EAttribute) recipeEClass.getEStructuralFeatures().get(12);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getRecipe__PositiveCookingTime__DiagnosticChain_Map() {
		return recipeEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getRecipe__HasIngredients__DiagnosticChain_Map() {
		return recipeEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getRecipe__NoDuplicateIngredients__DiagnosticChain_Map() {
		return recipeEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getRecipe__PositiveServings__DiagnosticChain_Map() {
		return recipeEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getRecipe__NameNotEmpty__DiagnosticChain_Map() {
		return recipeEClass.getEOperations().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getRecipe__NonNegativeNutrition__DiagnosticChain_Map() {
		return recipeEClass.getEOperations().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getIngredient() {
		return ingredientEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getIngredient_Name() {
		return (EAttribute) ingredientEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getIngredient_Category() {
		return (EAttribute) ingredientEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getIngredient__NameNotEmpty__DiagnosticChain_Map() {
		return ingredientEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRecipeIngredient() {
		return recipeIngredientEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRecipeIngredient_Quantity() {
		return (EAttribute) recipeIngredientEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRecipeIngredient_Unit() {
		return (EAttribute) recipeIngredientEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getRecipeIngredient_Ingredient() {
		return (EReference) recipeIngredientEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getRecipeIngredient__PositiveQuantity__DiagnosticChain_Map() {
		return recipeIngredientEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRecipeBook() {
		return recipeBookEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getRecipeBook_Recipes() {
		return (EReference) recipeBookEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getRecipeBook_Ingredients() {
		return (EReference) recipeBookEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getRecipeBook__UniqueRecipeNames__DiagnosticChain_Map() {
		return recipeBookEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getRecipeBook__RecipesUseBookIngredients__DiagnosticChain_Map() {
		return recipeBookEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getRecipeBook__UniqueIngredientNames__DiagnosticChain_Map() {
		return recipeBookEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getSuitability() {
		return suitabilityEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RecipebookFactory getRecipebookFactory() {
		return (RecipebookFactory) getEFactoryInstance();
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
		recipeEClass = createEClass(RECIPE);
		createEAttribute(recipeEClass, RECIPE__NAME);
		createEAttribute(recipeEClass, RECIPE__SERVINGS);
		createEAttribute(recipeEClass, RECIPE__TIME_TO_COOK);
		createEAttribute(recipeEClass, RECIPE__INSTRUCTIONS);
		createEReference(recipeEClass, RECIPE__INGREDIENTS);
		createEAttribute(recipeEClass, RECIPE__CARBS);
		createEAttribute(recipeEClass, RECIPE__PROTEIN);
		createEAttribute(recipeEClass, RECIPE__FATS);
		createEAttribute(recipeEClass, RECIPE__KCAL);
		createEAttribute(recipeEClass, RECIPE__BREAKFAST_SUITABILITY);
		createEAttribute(recipeEClass, RECIPE__LUNCH_SUITABILITY);
		createEAttribute(recipeEClass, RECIPE__DINNER_SUITABILITY);
		createEAttribute(recipeEClass, RECIPE__VEGETARIAN);
		createEOperation(recipeEClass, RECIPE___POSITIVE_COOKING_TIME__DIAGNOSTICCHAIN_MAP);
		createEOperation(recipeEClass, RECIPE___HAS_INGREDIENTS__DIAGNOSTICCHAIN_MAP);
		createEOperation(recipeEClass, RECIPE___NO_DUPLICATE_INGREDIENTS__DIAGNOSTICCHAIN_MAP);
		createEOperation(recipeEClass, RECIPE___POSITIVE_SERVINGS__DIAGNOSTICCHAIN_MAP);
		createEOperation(recipeEClass, RECIPE___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP);
		createEOperation(recipeEClass, RECIPE___NON_NEGATIVE_NUTRITION__DIAGNOSTICCHAIN_MAP);

		ingredientEClass = createEClass(INGREDIENT);
		createEAttribute(ingredientEClass, INGREDIENT__NAME);
		createEAttribute(ingredientEClass, INGREDIENT__CATEGORY);
		createEOperation(ingredientEClass, INGREDIENT___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP);

		recipeIngredientEClass = createEClass(RECIPE_INGREDIENT);
		createEAttribute(recipeIngredientEClass, RECIPE_INGREDIENT__QUANTITY);
		createEAttribute(recipeIngredientEClass, RECIPE_INGREDIENT__UNIT);
		createEReference(recipeIngredientEClass, RECIPE_INGREDIENT__INGREDIENT);
		createEOperation(recipeIngredientEClass, RECIPE_INGREDIENT___POSITIVE_QUANTITY__DIAGNOSTICCHAIN_MAP);

		recipeBookEClass = createEClass(RECIPE_BOOK);
		createEReference(recipeBookEClass, RECIPE_BOOK__RECIPES);
		createEReference(recipeBookEClass, RECIPE_BOOK__INGREDIENTS);
		createEOperation(recipeBookEClass, RECIPE_BOOK___UNIQUE_RECIPE_NAMES__DIAGNOSTICCHAIN_MAP);
		createEOperation(recipeBookEClass, RECIPE_BOOK___RECIPES_USE_BOOK_INGREDIENTS__DIAGNOSTICCHAIN_MAP);
		createEOperation(recipeBookEClass, RECIPE_BOOK___UNIQUE_INGREDIENT_NAMES__DIAGNOSTICCHAIN_MAP);

		// Create enums
		suitabilityEEnum = createEEnum(SUITABILITY);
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

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes

		// Initialize classes, features, and operations; add parameters
		initEClass(recipeEClass, Recipe.class, "Recipe", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getRecipe_Name(), ecorePackage.getEString(), "name", null, 1, 1, Recipe.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRecipe_Servings(), ecorePackage.getEInt(), "servings", null, 1, 1, Recipe.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRecipe_TimeToCook(), ecorePackage.getEInt(), "timeToCook", null, 1, 1, Recipe.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRecipe_Instructions(), ecorePackage.getEString(), "instructions", null, 1, 1, Recipe.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getRecipe_Ingredients(), this.getRecipeIngredient(), null, "ingredients", null, 0, -1,
				Recipe.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRecipe_Carbs(), ecorePackage.getEDoubleObject(), "carbs", null, 0, 1, Recipe.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRecipe_Protein(), ecorePackage.getEDoubleObject(), "protein", null, 0, 1, Recipe.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRecipe_Fats(), ecorePackage.getEDoubleObject(), "fats", null, 0, 1, Recipe.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRecipe_Kcal(), ecorePackage.getEDoubleObject(), "kcal", null, 0, 1, Recipe.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRecipe_BreakfastSuitability(), this.getSuitability(), "breakfastSuitability", "SO_SO", 0, 1,
				Recipe.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getRecipe_LunchSuitability(), this.getSuitability(), "lunchSuitability", "SO_SO", 0, 1,
				Recipe.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getRecipe_DinnerSuitability(), this.getSuitability(), "dinnerSuitability", "SO_SO", 0, 1,
				Recipe.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getRecipe_Vegetarian(), ecorePackage.getEBoolean(), "vegetarian", null, 0, 1, Recipe.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		EOperation op = initEOperation(getRecipe__PositiveCookingTime__DiagnosticChain_Map(),
				ecorePackage.getEBoolean(), "PositiveCookingTime", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		EGenericType g1 = createEGenericType(ecorePackage.getEMap());
		EGenericType g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getRecipe__HasIngredients__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"HasIngredients", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getRecipe__NoDuplicateIngredients__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"NoDuplicateIngredients", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getRecipe__PositiveServings__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"PositiveServings", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getRecipe__NameNotEmpty__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "NameNotEmpty",
				0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getRecipe__NonNegativeNutrition__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"NonNegativeNutrition", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(ingredientEClass, Ingredient.class, "Ingredient", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getIngredient_Name(), ecorePackage.getEString(), "name", null, 1, 1, Ingredient.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getIngredient_Category(), ecorePackage.getEString(), "category", null, 1, 1, Ingredient.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getIngredient__NameNotEmpty__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"NameNotEmpty", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(recipeIngredientEClass, RecipeIngredient.class, "RecipeIngredient", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getRecipeIngredient_Quantity(), ecorePackage.getEDouble(), "quantity", null, 1, 1,
				RecipeIngredient.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getRecipeIngredient_Unit(), ecorePackage.getEString(), "unit", null, 1, 1,
				RecipeIngredient.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEReference(getRecipeIngredient_Ingredient(), this.getIngredient(), null, "ingredient", null, 1, 1,
				RecipeIngredient.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getRecipeIngredient__PositiveQuantity__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"PositiveQuantity", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(recipeBookEClass, RecipeBook.class, "RecipeBook", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEReference(getRecipeBook_Recipes(), this.getRecipe(), null, "recipes", null, 0, -1, RecipeBook.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE,
				IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getRecipeBook_Ingredients(), this.getIngredient(), null, "ingredients", null, 0, -1,
				RecipeBook.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES,
				!IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getRecipeBook__UniqueRecipeNames__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"UniqueRecipeNames", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getRecipeBook__RecipesUseBookIngredients__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"RecipesUseBookIngredients", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getRecipeBook__UniqueIngredientNames__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"UniqueIngredientNames", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(suitabilityEEnum, Suitability.class, "Suitability");
		addEEnumLiteral(suitabilityEEnum, Suitability.APPROPRIATE);
		addEEnumLiteral(suitabilityEEnum, Suitability.SO_SO);
		addEEnumLiteral(suitabilityEEnum, Suitability.INAPPROPRIATE);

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
		addAnnotation(recipeEClass, source, new String[] { "constraints", "NonNegativeNutrition" });
		addAnnotation(ingredientEClass, source, new String[] { "constraints", "NameNotEmpty" });
		addAnnotation(recipeIngredientEClass, source, new String[] { "constraints", "PositiveQuantity" });
		addAnnotation(recipeBookEClass, source, new String[] { "constraints", "UniqueIngredientNames" });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createPivotAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot";
		addAnnotation(getRecipe__PositiveCookingTime__DiagnosticChain_Map(), source,
				new String[] { "body", "self.timeToCook > 0" });
		addAnnotation(getRecipe__HasIngredients__DiagnosticChain_Map(), source,
				new String[] { "body", "self.ingredients->notEmpty()" });
		addAnnotation(getRecipe__NoDuplicateIngredients__DiagnosticChain_Map(), source,
				new String[] { "body", "self.ingredients->isUnique(ingredient)" });
		addAnnotation(getRecipe__PositiveServings__DiagnosticChain_Map(), source,
				new String[] { "body", "self.servings > 0" });
		addAnnotation(getRecipe__NameNotEmpty__DiagnosticChain_Map(), source,
				new String[] { "body", "self.name.size() > 0" });
		addAnnotation(getRecipe__NonNegativeNutrition__DiagnosticChain_Map(), source, new String[] { "body",
				"(self.carbs = null or self.carbs >= 0) and (self.protein = null or self.protein >= 0) and (self.fats = null or self.fats >= 0) and (self.kcal = null or self.kcal >= 0)" });
		addAnnotation(getIngredient__NameNotEmpty__DiagnosticChain_Map(), source,
				new String[] { "body", "self.name.size() > 0" });
		addAnnotation(getRecipeIngredient__PositiveQuantity__DiagnosticChain_Map(), source,
				new String[] { "body", "self.quantity > 0" });
		addAnnotation(getRecipeBook__UniqueRecipeNames__DiagnosticChain_Map(), source,
				new String[] { "body", "self.recipes->isUnique(name)" });
		addAnnotation(getRecipeBook__RecipesUseBookIngredients__DiagnosticChain_Map(), source, new String[] { "body",
				"self.recipes->forAll(r | r.ingredients->forAll(ri | self.ingredients->includes(ri.ingredient)))" });
		addAnnotation(getRecipeBook__UniqueIngredientNames__DiagnosticChain_Map(), source,
				new String[] { "body", "self.ingredients->isUnique(name)" });
	}

} //RecipebookPackageImpl
