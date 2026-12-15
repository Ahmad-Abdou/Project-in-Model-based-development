/**
 */
package recipebook.impl;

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

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import org.eclipse.ocl.pivot.evaluation.Executor;
import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.library.collection.CollectionIncludesOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;
import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;
import org.eclipse.ocl.pivot.messages.PivotMessages;
import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;
import org.eclipse.ocl.pivot.values.OrderedSetValue;
import org.eclipse.ocl.pivot.values.SetValue.Accumulator;
import recipebook.Ingredient;
import recipebook.Recipe;
import recipebook.RecipeBook;
import recipebook.RecipeIngredient;
import recipebook.RecipebookPackage;
import recipebook.RecipebookTables;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Recipe Book</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link recipebook.impl.RecipeBookImpl#getRecipes <em>Recipes</em>}</li>
 *   <li>{@link recipebook.impl.RecipeBookImpl#getIngredients <em>Ingredients</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RecipeBookImpl extends MinimalEObjectImpl.Container implements RecipeBook {
	/**
	 * The cached value of the '{@link #getRecipes() <em>Recipes</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRecipes()
	 * @generated
	 * @ordered
	 */
	protected EList<Recipe> recipes;

	/**
	 * The cached value of the '{@link #getIngredients() <em>Ingredients</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIngredients()
	 * @generated
	 * @ordered
	 */
	protected EList<Ingredient> ingredients;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RecipeBookImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RecipebookPackage.Literals.RECIPE_BOOK;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Recipe> getRecipes() {
		if (recipes == null) {
			recipes = new EObjectContainmentEList<Recipe>(Recipe.class, this, RecipebookPackage.RECIPE_BOOK__RECIPES);
		}
		return recipes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Ingredient> getIngredients() {
		if (ingredients == null) {
			ingredients = new EObjectContainmentEList<Ingredient>(Ingredient.class, this,
					RecipebookPackage.RECIPE_BOOK__INGREDIENTS);
		}
		return ingredients;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean UniqueRecipeNames(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "RecipeBook::UniqueRecipeNames";
		try {
			/**
			 *
			 * inv UniqueRecipeNames:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.recipes->isUnique(name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					RecipebookPackage.Literals.RECIPE_BOOK___UNIQUE_RECIPE_NAMES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, RecipebookTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ List<Recipe> recipes = this.getRecipes();
				final /*@NonInvalid*/ OrderedSetValue BOXED_recipes = idResolver
						.createOrderedSetOfAll(RecipebookTables.ORD_CLSSid_Recipe, recipes);
				/*@Thrown*/ Accumulator accumulator = ValueUtil
						.createSetAccumulatorValue(RecipebookTables.ORD_CLSSid_Recipe);
				Iterator<Object> ITERATOR__1 = BOXED_recipes.iterator();
				/*@NonInvalid*/ boolean result;
				while (true) {
					if (!ITERATOR__1.hasNext()) {
						result = true;
						break;
					}
					/*@NonInvalid*/ Recipe _1 = (Recipe) ITERATOR__1.next();
					/**
					 * name
					 */
					final /*@NonInvalid*/ String name = _1.getName();
					//
					if (accumulator.includes(name) == ValueUtil.TRUE_VALUE) {
						result = false;
						break; // Abort after second find
					} else {
						accumulator.add(name);
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, RecipebookTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean RecipesUseBookIngredients(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "RecipeBook::RecipesUseBookIngredients";
		try {
			/**
			 *
			 * inv RecipesUseBookIngredients:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[?] = self.recipes->forAll(r |
			 *           r.ingredients->forAll(ri |
			 *             self.ingredients->includes(ri.ingredient)))
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					RecipebookPackage.Literals.RECIPE_BOOK___RECIPES_USE_BOOK_INGREDIENTS__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, RecipebookTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<Recipe> recipes = this.getRecipes();
					final /*@NonInvalid*/ OrderedSetValue BOXED_recipes = idResolver
							.createOrderedSetOfAll(RecipebookTables.ORD_CLSSid_Recipe, recipes);
					/*@Thrown*/ Object accumulator = ValueUtil.TRUE_VALUE;
					Iterator<Object> ITERATOR_r = BOXED_recipes.iterator();
					/*@Thrown*/ Boolean result;
					while (true) {
						if (!ITERATOR_r.hasNext()) {
							if (accumulator == null) {
								result = null;
							} else if (accumulator == ValueUtil.TRUE_VALUE) {
								result = ValueUtil.TRUE_VALUE;
							} else {
								throw (InvalidValueException) accumulator;
							}
							break;
						}
						/*@NonInvalid*/ Recipe r = (Recipe) ITERATOR_r.next();
						/**
						 *
						 * r.ingredients->forAll(ri |
						 *   self.ingredients->includes(ri.ingredient))
						 */
						final /*@NonInvalid*/ List<RecipeIngredient> ingredients = r.getIngredients();
						final /*@NonInvalid*/ OrderedSetValue BOXED_ingredients = idResolver
								.createOrderedSetOfAll(RecipebookTables.ORD_CLSSid_RecipeIngredient, ingredients);
						/*@Thrown*/ Object accumulator_0 = ValueUtil.TRUE_VALUE;
						Iterator<Object> ITERATOR_ri = BOXED_ingredients.iterator();
						/*@NonInvalid*/ Boolean forAll;
						while (true) {
							if (!ITERATOR_ri.hasNext()) {
								if (accumulator_0 == ValueUtil.TRUE_VALUE) {
									forAll = ValueUtil.TRUE_VALUE;
								} else {
									throw (InvalidValueException) accumulator_0;
								}
								break;
							}
							/*@NonInvalid*/ RecipeIngredient ri = (RecipeIngredient) ITERATOR_ri.next();
							/**
							 * self.ingredients->includes(ri.ingredient)
							 */
							final /*@NonInvalid*/ List<Ingredient> ingredients_0 = this.getIngredients();
							final /*@NonInvalid*/ OrderedSetValue BOXED_ingredients_0 = idResolver
									.createOrderedSetOfAll(RecipebookTables.ORD_CLSSid_Ingredient, ingredients_0);
							final /*@NonInvalid*/ Ingredient ingredient = ri.getIngredient();
							final /*@NonInvalid*/ boolean includes = CollectionIncludesOperation.INSTANCE
									.evaluate(BOXED_ingredients_0, ingredient).booleanValue();
							//
							if (!includes) { // Normal unsuccessful body evaluation result
								forAll = ValueUtil.FALSE_VALUE;
								break; // Stop immediately
							} else if (includes) { // Normal successful body evaluation result
								; // Carry on
							} else { // Impossible badly typed result
								accumulator_0 = new InvalidValueException(PivotMessages.NonBooleanBody, "forAll");
							}
						}
						//
						if (forAll == ValueUtil.FALSE_VALUE) { // Normal unsuccessful body evaluation result
							result = ValueUtil.FALSE_VALUE;
							break; // Stop immediately
						} else if (forAll == ValueUtil.TRUE_VALUE) { // Normal successful body evaluation result
							; // Carry on
						} else if (forAll == null) { // Abnormal null body evaluation result
							if (accumulator == ValueUtil.TRUE_VALUE) {
								accumulator = null; // Cache a null failure
							}
						} else { // Impossible badly typed result
							accumulator = new InvalidValueException(PivotMessages.NonBooleanBody, "forAll");
						}
					}
					CAUGHT_result = result;
				} catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, CAUGHT_result, RecipebookTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean UniqueIngredientNames(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "RecipeBook::UniqueIngredientNames";
		try {
			/**
			 *
			 * inv UniqueIngredientNames:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.ingredients->isUnique(name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					RecipebookPackage.Literals.RECIPE_BOOK___UNIQUE_INGREDIENT_NAMES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, RecipebookTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ List<Ingredient> ingredients = this.getIngredients();
				final /*@NonInvalid*/ OrderedSetValue BOXED_ingredients = idResolver
						.createOrderedSetOfAll(RecipebookTables.ORD_CLSSid_Ingredient, ingredients);
				/*@Thrown*/ Accumulator accumulator = ValueUtil
						.createSetAccumulatorValue(RecipebookTables.ORD_CLSSid_Ingredient);
				Iterator<Object> ITERATOR__1 = BOXED_ingredients.iterator();
				/*@NonInvalid*/ boolean result;
				while (true) {
					if (!ITERATOR__1.hasNext()) {
						result = true;
						break;
					}
					/*@NonInvalid*/ Ingredient _1 = (Ingredient) ITERATOR__1.next();
					/**
					 * name
					 */
					final /*@NonInvalid*/ String name = _1.getName();
					//
					if (accumulator.includes(name) == ValueUtil.TRUE_VALUE) {
						result = false;
						break; // Abort after second find
					} else {
						accumulator.add(name);
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, RecipebookTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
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
		case RecipebookPackage.RECIPE_BOOK__RECIPES:
			return ((InternalEList<?>) getRecipes()).basicRemove(otherEnd, msgs);
		case RecipebookPackage.RECIPE_BOOK__INGREDIENTS:
			return ((InternalEList<?>) getIngredients()).basicRemove(otherEnd, msgs);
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
		case RecipebookPackage.RECIPE_BOOK__RECIPES:
			return getRecipes();
		case RecipebookPackage.RECIPE_BOOK__INGREDIENTS:
			return getIngredients();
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
		case RecipebookPackage.RECIPE_BOOK__RECIPES:
			getRecipes().clear();
			getRecipes().addAll((Collection<? extends Recipe>) newValue);
			return;
		case RecipebookPackage.RECIPE_BOOK__INGREDIENTS:
			getIngredients().clear();
			getIngredients().addAll((Collection<? extends Ingredient>) newValue);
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
		case RecipebookPackage.RECIPE_BOOK__RECIPES:
			getRecipes().clear();
			return;
		case RecipebookPackage.RECIPE_BOOK__INGREDIENTS:
			getIngredients().clear();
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
		case RecipebookPackage.RECIPE_BOOK__RECIPES:
			return recipes != null && !recipes.isEmpty();
		case RecipebookPackage.RECIPE_BOOK__INGREDIENTS:
			return ingredients != null && !ingredients.isEmpty();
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
		case RecipebookPackage.RECIPE_BOOK___UNIQUE_RECIPE_NAMES__DIAGNOSTICCHAIN_MAP:
			return UniqueRecipeNames((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case RecipebookPackage.RECIPE_BOOK___RECIPES_USE_BOOK_INGREDIENTS__DIAGNOSTICCHAIN_MAP:
			return RecipesUseBookIngredients((DiagnosticChain) arguments.get(0),
					(Map<Object, Object>) arguments.get(1));
		case RecipebookPackage.RECIPE_BOOK___UNIQUE_INGREDIENT_NAMES__DIAGNOSTICCHAIN_MAP:
			return UniqueIngredientNames((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		}
		return super.eInvoke(operationID, arguments);
	}

} //RecipeBookImpl
