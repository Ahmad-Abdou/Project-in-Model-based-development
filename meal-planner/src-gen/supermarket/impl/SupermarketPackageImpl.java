/**
 */
package supermarket.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EGenericType;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.eclipse.emf.ecore.EValidator;
import org.eclipse.emf.ecore.impl.EPackageImpl;

import recipebook.RecipebookPackage;

import supermarket.Product;
import supermarket.Supermarket;
import supermarket.SupermarketFactory;
import supermarket.SupermarketPackage;
import supermarket.util.SupermarketValidator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class SupermarketPackageImpl extends EPackageImpl implements SupermarketPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass supermarketEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass productEClass = null;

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
	 * @see supermarket.SupermarketPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private SupermarketPackageImpl() {
		super(eNS_URI, SupermarketFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link SupermarketPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static SupermarketPackage init() {
		if (isInited) return (SupermarketPackage)EPackage.Registry.INSTANCE.getEPackage(SupermarketPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredSupermarketPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		SupermarketPackageImpl theSupermarketPackage = registeredSupermarketPackage instanceof SupermarketPackageImpl ? (SupermarketPackageImpl)registeredSupermarketPackage : new SupermarketPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		RecipebookPackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theSupermarketPackage.createPackageContents();

		// Initialize created meta-data
		theSupermarketPackage.initializePackageContents();

		// Register package validator
		EValidator.Registry.INSTANCE.put
			(theSupermarketPackage,
			 new EValidator.Descriptor() {
				 @Override
				 public EValidator getEValidator() {
					 return SupermarketValidator.INSTANCE;
				 }
			 });

		// Mark meta-data to indicate it can't be changed
		theSupermarketPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(SupermarketPackage.eNS_URI, theSupermarketPackage);
		return theSupermarketPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSupermarket() {
		return supermarketEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getSupermarket_Products() {
		return (EReference)supermarketEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSupermarket_Aisles() {
		return (EAttribute)supermarketEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSupermarket__UniqueProducts__DiagnosticChain_Map() {
		return supermarketEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSupermarket__ProductsInKnownAisles__DiagnosticChain_Map() {
		return supermarketEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getSupermarket__UniqueAisles__DiagnosticChain_Map() {
		return supermarketEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getProduct() {
		return productEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getProduct_Name() {
		return (EAttribute)productEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getProduct_Price() {
		return (EAttribute)productEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getProduct_PackageQuantity() {
		return (EAttribute)productEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getProduct_Unit() {
		return (EAttribute)productEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getProduct_Available() {
		return (EAttribute)productEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getProduct_Ingredient() {
		return (EReference)productEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getProduct__ValidUnit__DiagnosticChain_Map() {
		return productEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getProduct__NonNegativePrice__DiagnosticChain_Map() {
		return productEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getProduct__NameNotEmpty__DiagnosticChain_Map() {
		return productEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getProduct__PositivePackageQuantity__DiagnosticChain_Map() {
		return productEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SupermarketFactory getSupermarketFactory() {
		return (SupermarketFactory)getEFactoryInstance();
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
		supermarketEClass = createEClass(SUPERMARKET);
		createEReference(supermarketEClass, SUPERMARKET__PRODUCTS);
		createEAttribute(supermarketEClass, SUPERMARKET__AISLES);
		createEOperation(supermarketEClass, SUPERMARKET___UNIQUE_PRODUCTS__DIAGNOSTICCHAIN_MAP);
		createEOperation(supermarketEClass, SUPERMARKET___PRODUCTS_IN_KNOWN_AISLES__DIAGNOSTICCHAIN_MAP);
		createEOperation(supermarketEClass, SUPERMARKET___UNIQUE_AISLES__DIAGNOSTICCHAIN_MAP);

		productEClass = createEClass(PRODUCT);
		createEAttribute(productEClass, PRODUCT__NAME);
		createEAttribute(productEClass, PRODUCT__PRICE);
		createEAttribute(productEClass, PRODUCT__PACKAGE_QUANTITY);
		createEAttribute(productEClass, PRODUCT__UNIT);
		createEAttribute(productEClass, PRODUCT__AVAILABLE);
		createEReference(productEClass, PRODUCT__INGREDIENT);
		createEOperation(productEClass, PRODUCT___VALID_UNIT__DIAGNOSTICCHAIN_MAP);
		createEOperation(productEClass, PRODUCT___NON_NEGATIVE_PRICE__DIAGNOSTICCHAIN_MAP);
		createEOperation(productEClass, PRODUCT___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP);
		createEOperation(productEClass, PRODUCT___POSITIVE_PACKAGE_QUANTITY__DIAGNOSTICCHAIN_MAP);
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
		initEClass(supermarketEClass, Supermarket.class, "Supermarket", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getSupermarket_Products(), this.getProduct(), null, "products", null, 0, -1, Supermarket.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSupermarket_Aisles(), ecorePackage.getEString(), "aisles", null, 0, -1, Supermarket.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		EOperation op = initEOperation(getSupermarket__UniqueProducts__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "UniqueProducts", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		EGenericType g1 = createEGenericType(ecorePackage.getEMap());
		EGenericType g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSupermarket__ProductsInKnownAisles__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "ProductsInKnownAisles", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getSupermarket__UniqueAisles__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "UniqueAisles", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(productEClass, Product.class, "Product", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getProduct_Name(), ecorePackage.getEString(), "name", null, 0, 1, Product.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getProduct_Price(), ecorePackage.getEDouble(), "price", null, 0, 1, Product.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getProduct_PackageQuantity(), ecorePackage.getEDouble(), "packageQuantity", null, 0, 1, Product.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getProduct_Unit(), ecorePackage.getEString(), "unit", null, 0, 1, Product.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getProduct_Available(), ecorePackage.getEBoolean(), "available", "true", 0, 1, Product.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getProduct_Ingredient(), theRecipebookPackage.getIngredient(), null, "ingredient", null, 0, 1, Product.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getProduct__ValidUnit__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "ValidUnit", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getProduct__NonNegativePrice__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "NonNegativePrice", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getProduct__NameNotEmpty__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "NameNotEmpty", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getProduct__PositivePackageQuantity__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "PositivePackageQuantity", 0, 1, IS_UNIQUE, IS_ORDERED);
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
		addAnnotation
		  (this,
		   source,
		   new String[] {
		   });
		addAnnotation
		  (supermarketEClass,
		   source,
		   new String[] {
			   "constraints", "UniqueAisles"
		   });
		addAnnotation
		  (productEClass,
		   source,
		   new String[] {
			   "constraints", "PositivePackageQuantity"
		   });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createPivotAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot";
		addAnnotation
		  (getSupermarket__UniqueProducts__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "self.products->isUnique(p | p.name.concat(\'/\').concat(p.packageQuantity.toString()))"
		   });
		addAnnotation
		  (getSupermarket__ProductsInKnownAisles__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "self.products->forAll(p | p.ingredient <> null implies self.aisles->includes(p.ingredient.category))"
		   });
		addAnnotation
		  (getSupermarket__UniqueAisles__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "self.aisles->isUnique(a | a)"
		   });
		addAnnotation
		  (getProduct__ValidUnit__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "self.unit = \'gr\' or self.unit = \'ml\' or self.unit = \'pcs\'"
		   });
		addAnnotation
		  (getProduct__NonNegativePrice__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "self.price >= 0"
		   });
		addAnnotation
		  (getProduct__NameNotEmpty__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "self.name <> null and self.name.size() > 0"
		   });
		addAnnotation
		  (getProduct__PositivePackageQuantity__DiagnosticChain_Map(),
		   source,
		   new String[] {
			   "body", "self.packageQuantity > 0"
		   });
	}

} //SupermarketPackageImpl
