/**
 */
package supermarket.impl;

import java.lang.reflect.InvocationTargetException;
import java.util.Collection;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EDataTypeUniqueEList;
import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import org.eclipse.ocl.pivot.evaluation.Executor;
import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.library.collection.CollectionIncludesOperation;
import org.eclipse.ocl.pivot.library.oclany.OclAnyToStringOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;
import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;
import org.eclipse.ocl.pivot.library.string.StringConcatOperation;
import org.eclipse.ocl.pivot.messages.PivotMessages;
import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;
import org.eclipse.ocl.pivot.values.OrderedSetValue;
import org.eclipse.ocl.pivot.values.RealValue;
import org.eclipse.ocl.pivot.values.SetValue.Accumulator;
import recipebook.Ingredient;
import supermarket.Product;
import supermarket.Supermarket;
import supermarket.SupermarketPackage;
import supermarket.SupermarketTables;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Supermarket</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link supermarket.impl.SupermarketImpl#getProducts <em>Products</em>}</li>
 *   <li>{@link supermarket.impl.SupermarketImpl#getAisles <em>Aisles</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SupermarketImpl extends MinimalEObjectImpl.Container implements Supermarket {
	/**
	 * The cached value of the '{@link #getProducts() <em>Products</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getProducts()
	 * @generated
	 * @ordered
	 */
	protected EList<Product> products;

	/**
	 * The cached value of the '{@link #getAisles() <em>Aisles</em>}' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAisles()
	 * @generated
	 * @ordered
	 */
	protected EList<String> aisles;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SupermarketImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return SupermarketPackage.Literals.SUPERMARKET;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Product> getProducts() {
		if (products == null) {
			products = new EObjectContainmentEList<Product>(Product.class, this, SupermarketPackage.SUPERMARKET__PRODUCTS);
		}
		return products;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<String> getAisles() {
		if (aisles == null) {
			aisles = new EDataTypeUniqueEList<String>(String.class, this, SupermarketPackage.SUPERMARKET__AISLES);
		}
		return aisles;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean UniqueProducts(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Supermarket::UniqueProducts";
		try {
			/**
			 *
			 * inv UniqueProducts:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[1] = self.products->isUnique(p |
			 *           p.name.concat('/')
			 *           .concat(p.packageQuantity.toString()))
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, SupermarketPackage.Literals.SUPERMARKET___UNIQUE_PRODUCTS__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, SupermarketTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<Product> products = this.getProducts();
					final /*@NonInvalid*/ OrderedSetValue BOXED_products = idResolver.createOrderedSetOfAll(SupermarketTables.ORD_CLSSid_Product, products);
					/*@Thrown*/ Accumulator accumulator = ValueUtil.createSetAccumulatorValue(SupermarketTables.ORD_CLSSid_Product);
					Iterator<Object> ITERATOR_p = BOXED_products.iterator();
					/*@Thrown*/ boolean result;
					while (true) {
						if (!ITERATOR_p.hasNext()) {
							result = true;
							break;
						}
						/*@NonInvalid*/ Product p = (Product)ITERATOR_p.next();
						/**
						 *
						 * p.name.concat('/')
						 * .concat(p.packageQuantity.toString())
						 */
						final /*@NonInvalid*/ String name = p.getName();
						final /*@Thrown*/ String concat = StringConcatOperation.INSTANCE.evaluate(name, SupermarketTables.STR_quot);
						final /*@NonInvalid*/ double packageQuantity = p.getPackageQuantity();
						final /*@NonInvalid*/ RealValue BOXED_packageQuantity = ValueUtil.realValueOf(packageQuantity);
						final /*@NonInvalid*/ String toString = OclAnyToStringOperation.INSTANCE.evaluate(BOXED_packageQuantity);
						final /*@Thrown*/ String concat_0 = StringConcatOperation.INSTANCE.evaluate(concat, toString);
						//
						if (accumulator.includes(concat_0) == ValueUtil.TRUE_VALUE) {
							result = false;
							break;			// Abort after second find
						}
						else {
							accumulator.add(concat_0);
						}
					}
					CAUGHT_result = result;
				}
				catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object)null, diagnostics, context, (Object)null, severity_0, CAUGHT_result, SupermarketTables.INT_0).booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		}
		catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean ProductsInKnownAisles(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Supermarket::ProductsInKnownAisles";
		try {
			/**
			 *
			 * inv ProductsInKnownAisles:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[?] = self.products->forAll(p | p.ingredient <> null implies
			 *           self.aisles->includes(p.ingredient.category))
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, SupermarketPackage.Literals.SUPERMARKET___PRODUCTS_IN_KNOWN_AISLES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, SupermarketTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<Product> products = this.getProducts();
					final /*@NonInvalid*/ OrderedSetValue BOXED_products = idResolver.createOrderedSetOfAll(SupermarketTables.ORD_CLSSid_Product, products);
					/*@Thrown*/ Object accumulator = ValueUtil.TRUE_VALUE;
					Iterator<Object> ITERATOR_p = BOXED_products.iterator();
					/*@Thrown*/ Boolean result;
					while (true) {
						if (!ITERATOR_p.hasNext()) {
							if (accumulator == null) {
								result = null;
							}
							else if (accumulator == ValueUtil.TRUE_VALUE) {
								result = ValueUtil.TRUE_VALUE;
							}
							else {
								throw (InvalidValueException)accumulator;
							}
							break;
						}
						/*@NonInvalid*/ Product p = (Product)ITERATOR_p.next();
						/**
						 * p.ingredient <> null implies
						 * self.aisles->includes(p.ingredient.category)
						 */
						/*@Caught*/ Object CAUGHT_implies;
						try {
							final /*@NonInvalid*/ Ingredient ingredient = p.getIngredient();
							final /*@NonInvalid*/ boolean ne = ingredient != null;
							final /*@Thrown*/ Boolean implies;
							if (!ne) {
								implies = ValueUtil.TRUE_VALUE;
							}
							else {
								/*@Caught*/ Object CAUGHT_includes;
								try {
									final /*@NonInvalid*/ List<String> aisles = this.getAisles();
									final /*@NonInvalid*/ OrderedSetValue BOXED_aisles = idResolver.createOrderedSetOfAll(SupermarketTables.ORD_PRIMid_String, aisles);
									if (ingredient == null) {
										throw new InvalidValueException("Null source for \'\'http://www.example.org/recipebook\'::Ingredient::category\'");
									}
									final /*@Thrown*/ String category = ingredient.getCategory();
									final /*@Thrown*/ boolean includes = CollectionIncludesOperation.INSTANCE.evaluate(BOXED_aisles, category).booleanValue();
									CAUGHT_includes = includes;
								}
								catch (Exception e) {
									CAUGHT_includes = ValueUtil.createInvalidValue(e);
								}
								if (CAUGHT_includes == ValueUtil.TRUE_VALUE) {
									implies = ValueUtil.TRUE_VALUE;
								}
								else {
									if (CAUGHT_includes instanceof InvalidValueException) {
										throw (InvalidValueException)CAUGHT_includes;
									}
									implies = ValueUtil.FALSE_VALUE;
								}
							}
							CAUGHT_implies = implies;
						}
						catch (Exception e) {
							CAUGHT_implies = ValueUtil.createInvalidValue(e);
						}
						//
						if (CAUGHT_implies == ValueUtil.FALSE_VALUE) {					// Normal unsuccessful body evaluation result
							result = ValueUtil.FALSE_VALUE;
							break;														// Stop immediately
						}
						else if (CAUGHT_implies == ValueUtil.TRUE_VALUE) {				// Normal successful body evaluation result
							;															// Carry on
						}
						else if (CAUGHT_implies == null) {								// Abnormal null body evaluation result
							if (accumulator == ValueUtil.TRUE_VALUE) {
								accumulator = null;										// Cache a null failure
							}
						}
						else if (CAUGHT_implies instanceof InvalidValueException) {		// Abnormal exception evaluation result
							accumulator = CAUGHT_implies;									// Cache an exception failure
						}
						else {															// Impossible badly typed result
							accumulator = new InvalidValueException(PivotMessages.NonBooleanBody, "forAll");
						}
					}
					CAUGHT_result = result;
				}
				catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object)null, diagnostics, context, (Object)null, severity_0, CAUGHT_result, SupermarketTables.INT_0).booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		}
		catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean UniqueAisles(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Supermarket::UniqueAisles";
		try {
			/**
			 *
			 * inv UniqueAisles:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.aisles->isUnique(a | a)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, SupermarketPackage.Literals.SUPERMARKET___UNIQUE_AISLES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, SupermarketTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			}
			else {
				final /*@NonInvalid*/ List<String> aisles = this.getAisles();
				final /*@NonInvalid*/ OrderedSetValue BOXED_aisles = idResolver.createOrderedSetOfAll(SupermarketTables.ORD_PRIMid_String, aisles);
				/*@Thrown*/ Accumulator accumulator = ValueUtil.createSetAccumulatorValue(SupermarketTables.ORD_PRIMid_String);
				Iterator<Object> ITERATOR_a = BOXED_aisles.iterator();
				/*@NonInvalid*/ boolean result;
				while (true) {
					if (!ITERATOR_a.hasNext()) {
						result = true;
						break;
					}
					/*@NonInvalid*/ String a = (String)ITERATOR_a.next();
					/**
					 * a
					 */
					//
					if (accumulator.includes(a) == ValueUtil.TRUE_VALUE) {
						result = false;
						break;			// Abort after second find
					}
					else {
						accumulator.add(a);
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object)null, diagnostics, context, (Object)null, severity_0, result, SupermarketTables.INT_0).booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		}
		catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case SupermarketPackage.SUPERMARKET__PRODUCTS:
				return ((InternalEList<?>)getProducts()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case SupermarketPackage.SUPERMARKET__PRODUCTS:
				return getProducts();
			case SupermarketPackage.SUPERMARKET__AISLES:
				return getAisles();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case SupermarketPackage.SUPERMARKET__PRODUCTS:
				getProducts().clear();
				getProducts().addAll((Collection<? extends Product>)newValue);
				return;
			case SupermarketPackage.SUPERMARKET__AISLES:
				getAisles().clear();
				getAisles().addAll((Collection<? extends String>)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case SupermarketPackage.SUPERMARKET__PRODUCTS:
				getProducts().clear();
				return;
			case SupermarketPackage.SUPERMARKET__AISLES:
				getAisles().clear();
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case SupermarketPackage.SUPERMARKET__PRODUCTS:
				return products != null && !products.isEmpty();
			case SupermarketPackage.SUPERMARKET__AISLES:
				return aisles != null && !aisles.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	@SuppressWarnings("unchecked")
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case SupermarketPackage.SUPERMARKET___UNIQUE_PRODUCTS__DIAGNOSTICCHAIN_MAP:
				return UniqueProducts((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case SupermarketPackage.SUPERMARKET___PRODUCTS_IN_KNOWN_AISLES__DIAGNOSTICCHAIN_MAP:
				return ProductsInKnownAisles((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case SupermarketPackage.SUPERMARKET___UNIQUE_AISLES__DIAGNOSTICCHAIN_MAP:
				return UniqueAisles((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
		}
		return super.eInvoke(operationID, arguments);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (aisles: ");
		result.append(aisles);
		result.append(')');
		return result.toString();
	}

} //SupermarketImpl
