/**
 */
package recipebook.impl;

import java.lang.reflect.InvocationTargetException;
import java.util.Collection;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import org.eclipse.ocl.pivot.evaluation.Executor;
import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.library.collection.CollectionNotEmptyOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanEqualOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;
import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;
import org.eclipse.ocl.pivot.library.string.StringSizeOperation;
import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;
import org.eclipse.ocl.pivot.values.OrderedSetValue;
import org.eclipse.ocl.pivot.values.RealValue;
import org.eclipse.ocl.pivot.values.SetValue.Accumulator;
import recipebook.Ingredient;
import recipebook.Recipe;
import recipebook.RecipeIngredient;
import recipebook.RecipebookPackage;
import recipebook.RecipebookTables;
import recipebook.Suitability;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Recipe</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link recipebook.impl.RecipeImpl#getName <em>Name</em>}</li>
 *   <li>{@link recipebook.impl.RecipeImpl#getServings <em>Servings</em>}</li>
 *   <li>{@link recipebook.impl.RecipeImpl#getTimeToCook <em>Time To Cook</em>}</li>
 *   <li>{@link recipebook.impl.RecipeImpl#getInstructions <em>Instructions</em>}</li>
 *   <li>{@link recipebook.impl.RecipeImpl#getIngredients <em>Ingredients</em>}</li>
 *   <li>{@link recipebook.impl.RecipeImpl#getCarbs <em>Carbs</em>}</li>
 *   <li>{@link recipebook.impl.RecipeImpl#getProtein <em>Protein</em>}</li>
 *   <li>{@link recipebook.impl.RecipeImpl#getFats <em>Fats</em>}</li>
 *   <li>{@link recipebook.impl.RecipeImpl#getKcal <em>Kcal</em>}</li>
 *   <li>{@link recipebook.impl.RecipeImpl#getBreakfastSuitability <em>Breakfast Suitability</em>}</li>
 *   <li>{@link recipebook.impl.RecipeImpl#getLunchSuitability <em>Lunch Suitability</em>}</li>
 *   <li>{@link recipebook.impl.RecipeImpl#getDinnerSuitability <em>Dinner Suitability</em>}</li>
 *   <li>{@link recipebook.impl.RecipeImpl#isVegetarian <em>Vegetarian</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RecipeImpl extends MinimalEObjectImpl.Container implements Recipe {
	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The default value of the '{@link #getServings() <em>Servings</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getServings()
	 * @generated
	 * @ordered
	 */
	protected static final int SERVINGS_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getServings() <em>Servings</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getServings()
	 * @generated
	 * @ordered
	 */
	protected int servings = SERVINGS_EDEFAULT;

	/**
	 * The default value of the '{@link #getTimeToCook() <em>Time To Cook</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTimeToCook()
	 * @generated
	 * @ordered
	 */
	protected static final int TIME_TO_COOK_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getTimeToCook() <em>Time To Cook</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTimeToCook()
	 * @generated
	 * @ordered
	 */
	protected int timeToCook = TIME_TO_COOK_EDEFAULT;

	/**
	 * The default value of the '{@link #getInstructions() <em>Instructions</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInstructions()
	 * @generated
	 * @ordered
	 */
	protected static final String INSTRUCTIONS_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getInstructions() <em>Instructions</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInstructions()
	 * @generated
	 * @ordered
	 */
	protected String instructions = INSTRUCTIONS_EDEFAULT;

	/**
	 * The cached value of the '{@link #getIngredients() <em>Ingredients</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIngredients()
	 * @generated
	 * @ordered
	 */
	protected EList<RecipeIngredient> ingredients;

	/**
	 * The default value of the '{@link #getCarbs() <em>Carbs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCarbs()
	 * @generated
	 * @ordered
	 */
	protected static final Double CARBS_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getCarbs() <em>Carbs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCarbs()
	 * @generated
	 * @ordered
	 */
	protected Double carbs = CARBS_EDEFAULT;

	/**
	 * The default value of the '{@link #getProtein() <em>Protein</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getProtein()
	 * @generated
	 * @ordered
	 */
	protected static final Double PROTEIN_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getProtein() <em>Protein</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getProtein()
	 * @generated
	 * @ordered
	 */
	protected Double protein = PROTEIN_EDEFAULT;

	/**
	 * The default value of the '{@link #getFats() <em>Fats</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFats()
	 * @generated
	 * @ordered
	 */
	protected static final Double FATS_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getFats() <em>Fats</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFats()
	 * @generated
	 * @ordered
	 */
	protected Double fats = FATS_EDEFAULT;

	/**
	 * The default value of the '{@link #getKcal() <em>Kcal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getKcal()
	 * @generated
	 * @ordered
	 */
	protected static final Double KCAL_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getKcal() <em>Kcal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getKcal()
	 * @generated
	 * @ordered
	 */
	protected Double kcal = KCAL_EDEFAULT;

	/**
	 * The default value of the '{@link #getBreakfastSuitability() <em>Breakfast Suitability</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBreakfastSuitability()
	 * @generated
	 * @ordered
	 */
	protected static final Suitability BREAKFAST_SUITABILITY_EDEFAULT = Suitability.SO_SO;

	/**
	 * The cached value of the '{@link #getBreakfastSuitability() <em>Breakfast Suitability</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBreakfastSuitability()
	 * @generated
	 * @ordered
	 */
	protected Suitability breakfastSuitability = BREAKFAST_SUITABILITY_EDEFAULT;

	/**
	 * The default value of the '{@link #getLunchSuitability() <em>Lunch Suitability</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLunchSuitability()
	 * @generated
	 * @ordered
	 */
	protected static final Suitability LUNCH_SUITABILITY_EDEFAULT = Suitability.SO_SO;

	/**
	 * The cached value of the '{@link #getLunchSuitability() <em>Lunch Suitability</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLunchSuitability()
	 * @generated
	 * @ordered
	 */
	protected Suitability lunchSuitability = LUNCH_SUITABILITY_EDEFAULT;

	/**
	 * The default value of the '{@link #getDinnerSuitability() <em>Dinner Suitability</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDinnerSuitability()
	 * @generated
	 * @ordered
	 */
	protected static final Suitability DINNER_SUITABILITY_EDEFAULT = Suitability.SO_SO;

	/**
	 * The cached value of the '{@link #getDinnerSuitability() <em>Dinner Suitability</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDinnerSuitability()
	 * @generated
	 * @ordered
	 */
	protected Suitability dinnerSuitability = DINNER_SUITABILITY_EDEFAULT;

	/**
	 * The default value of the '{@link #isVegetarian() <em>Vegetarian</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isVegetarian()
	 * @generated
	 * @ordered
	 */
	protected static final boolean VEGETARIAN_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isVegetarian() <em>Vegetarian</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isVegetarian()
	 * @generated
	 * @ordered
	 */
	protected boolean vegetarian = VEGETARIAN_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RecipeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RecipebookPackage.Literals.RECIPE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RecipebookPackage.RECIPE__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getServings() {
		return servings;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setServings(int newServings) {
		int oldServings = servings;
		servings = newServings;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RecipebookPackage.RECIPE__SERVINGS, oldServings,
					servings));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getTimeToCook() {
		return timeToCook;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTimeToCook(int newTimeToCook) {
		int oldTimeToCook = timeToCook;
		timeToCook = newTimeToCook;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RecipebookPackage.RECIPE__TIME_TO_COOK, oldTimeToCook,
					timeToCook));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getInstructions() {
		return instructions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setInstructions(String newInstructions) {
		String oldInstructions = instructions;
		instructions = newInstructions;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RecipebookPackage.RECIPE__INSTRUCTIONS,
					oldInstructions, instructions));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<RecipeIngredient> getIngredients() {
		if (ingredients == null) {
			ingredients = new EObjectContainmentEList<RecipeIngredient>(RecipeIngredient.class, this,
					RecipebookPackage.RECIPE__INGREDIENTS);
		}
		return ingredients;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Double getCarbs() {
		return carbs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCarbs(Double newCarbs) {
		Double oldCarbs = carbs;
		carbs = newCarbs;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RecipebookPackage.RECIPE__CARBS, oldCarbs, carbs));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Double getProtein() {
		return protein;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setProtein(Double newProtein) {
		Double oldProtein = protein;
		protein = newProtein;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RecipebookPackage.RECIPE__PROTEIN, oldProtein,
					protein));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Double getFats() {
		return fats;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFats(Double newFats) {
		Double oldFats = fats;
		fats = newFats;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RecipebookPackage.RECIPE__FATS, oldFats, fats));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Double getKcal() {
		return kcal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setKcal(Double newKcal) {
		Double oldKcal = kcal;
		kcal = newKcal;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RecipebookPackage.RECIPE__KCAL, oldKcal, kcal));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Suitability getBreakfastSuitability() {
		return breakfastSuitability;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setBreakfastSuitability(Suitability newBreakfastSuitability) {
		Suitability oldBreakfastSuitability = breakfastSuitability;
		breakfastSuitability = newBreakfastSuitability == null ? BREAKFAST_SUITABILITY_EDEFAULT
				: newBreakfastSuitability;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RecipebookPackage.RECIPE__BREAKFAST_SUITABILITY,
					oldBreakfastSuitability, breakfastSuitability));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Suitability getLunchSuitability() {
		return lunchSuitability;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLunchSuitability(Suitability newLunchSuitability) {
		Suitability oldLunchSuitability = lunchSuitability;
		lunchSuitability = newLunchSuitability == null ? LUNCH_SUITABILITY_EDEFAULT : newLunchSuitability;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RecipebookPackage.RECIPE__LUNCH_SUITABILITY,
					oldLunchSuitability, lunchSuitability));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Suitability getDinnerSuitability() {
		return dinnerSuitability;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDinnerSuitability(Suitability newDinnerSuitability) {
		Suitability oldDinnerSuitability = dinnerSuitability;
		dinnerSuitability = newDinnerSuitability == null ? DINNER_SUITABILITY_EDEFAULT : newDinnerSuitability;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RecipebookPackage.RECIPE__DINNER_SUITABILITY,
					oldDinnerSuitability, dinnerSuitability));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isVegetarian() {
		return vegetarian;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setVegetarian(boolean newVegetarian) {
		boolean oldVegetarian = vegetarian;
		vegetarian = newVegetarian;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RecipebookPackage.RECIPE__VEGETARIAN, oldVegetarian,
					vegetarian));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean PositiveCookingTime(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Recipe::PositiveCookingTime";
		try {
			/**
			 *
			 * inv PositiveCookingTime:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.timeToCook > 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					RecipebookPackage.Literals.RECIPE___POSITIVE_COOKING_TIME__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, RecipebookTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ int timeToCook = this.getTimeToCook();
				final /*@NonInvalid*/ IntegerValue BOXED_timeToCook = ValueUtil.integerValueOf(timeToCook);
				final /*@NonInvalid*/ boolean result = OclComparableGreaterThanOperation.INSTANCE
						.evaluate(executor, BOXED_timeToCook, RecipebookTables.INT_0).booleanValue();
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
	public boolean HasIngredients(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Recipe::HasIngredients";
		try {
			/**
			 *
			 * inv HasIngredients:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.ingredients->notEmpty()
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					RecipebookPackage.Literals.RECIPE___HAS_INGREDIENTS__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, RecipebookTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ List<RecipeIngredient> ingredients = this.getIngredients();
				final /*@NonInvalid*/ OrderedSetValue BOXED_ingredients = idResolver
						.createOrderedSetOfAll(RecipebookTables.ORD_CLSSid_RecipeIngredient, ingredients);
				final /*@NonInvalid*/ boolean result = CollectionNotEmptyOperation.INSTANCE.evaluate(BOXED_ingredients)
						.booleanValue();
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
	public boolean NoDuplicateIngredients(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Recipe::NoDuplicateIngredients";
		try {
			/**
			 *
			 * inv NoDuplicateIngredients:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[1] = self.ingredients->isUnique(ingredient)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					RecipebookPackage.Literals.RECIPE___NO_DUPLICATE_INGREDIENTS__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, RecipebookTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ List<RecipeIngredient> ingredients = this.getIngredients();
				final /*@NonInvalid*/ OrderedSetValue BOXED_ingredients = idResolver
						.createOrderedSetOfAll(RecipebookTables.ORD_CLSSid_RecipeIngredient, ingredients);
				/*@Thrown*/ Accumulator accumulator = ValueUtil
						.createSetAccumulatorValue(RecipebookTables.ORD_CLSSid_RecipeIngredient);
				Iterator<Object> ITERATOR__1 = BOXED_ingredients.iterator();
				/*@NonInvalid*/ boolean result;
				while (true) {
					if (!ITERATOR__1.hasNext()) {
						result = true;
						break;
					}
					/*@NonInvalid*/ RecipeIngredient _1 = (RecipeIngredient) ITERATOR__1.next();
					/**
					 * ingredient
					 */
					final /*@NonInvalid*/ Ingredient ingredient = _1.getIngredient();
					//
					if (accumulator.includes(ingredient) == ValueUtil.TRUE_VALUE) {
						result = false;
						break; // Abort after second find
					} else {
						accumulator.add(ingredient);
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
	public boolean PositiveServings(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Recipe::PositiveServings";
		try {
			/**
			 *
			 * inv PositiveServings:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.servings > 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					RecipebookPackage.Literals.RECIPE___POSITIVE_SERVINGS__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, RecipebookTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ int servings = this.getServings();
				final /*@NonInvalid*/ IntegerValue BOXED_servings = ValueUtil.integerValueOf(servings);
				final /*@NonInvalid*/ boolean result = OclComparableGreaterThanOperation.INSTANCE
						.evaluate(executor, BOXED_servings, RecipebookTables.INT_0).booleanValue();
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
	public boolean NameNotEmpty(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Recipe::NameNotEmpty";
		try {
			/**
			 *
			 * inv NameNotEmpty:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.name.size() > 0
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					RecipebookPackage.Literals.RECIPE___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, RecipebookTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ String name = this.getName();
				final /*@NonInvalid*/ IntegerValue size = StringSizeOperation.INSTANCE.evaluate(name);
				final /*@NonInvalid*/ boolean result = OclComparableGreaterThanOperation.INSTANCE
						.evaluate(executor, size, RecipebookTables.INT_0).booleanValue();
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
	public boolean NonNegativeNutrition(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Recipe::NonNegativeNutrition";
		try {
			/**
			 *
			 * inv NonNegativeNutrition:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[?] = (self.carbs = null or self.carbs >= 0
			 *         ) and
			 *         (self.protein = null or self.protein >= 0
			 *         ) and
			 *         (self.fats = null or self.fats >= 0
			 *         ) and
			 *         (self.kcal = null or self.kcal >= 0
			 *         )
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					RecipebookPackage.Literals.RECIPE___NON_NEGATIVE_NUTRITION__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, RecipebookTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					/*@Caught*/ Object CAUGHT_and_0;
					try {
						/*@Caught*/ Object CAUGHT_and;
						try {
							/*@Caught*/ Object CAUGHT_or;
							try {
								final /*@NonInvalid*/ Double carbs = this.getCarbs();
								final /*@NonInvalid*/ RealValue BOXED_carbs = carbs == null ? null
										: ValueUtil.realValueOf(carbs);
								final /*@NonInvalid*/ boolean eq = BOXED_carbs == null;
								final /*@Thrown*/ Boolean or;
								if (eq) {
									or = ValueUtil.TRUE_VALUE;
								} else {
									/*@Caught*/ Object CAUGHT_ge;
									try {
										if (carbs == null) {
											throw new InvalidValueException(
													"Null \'\'OclComparable\'\' rather than \'\'OclVoid\'\' value required");
										}
										final /*@Thrown*/ RealValue BOXED_carbs_0 = ValueUtil.realValueOf(carbs);
										final /*@Thrown*/ boolean ge = OclComparableGreaterThanEqualOperation.INSTANCE
												.evaluate(executor, BOXED_carbs_0, RecipebookTables.INT_0)
												.booleanValue();
										CAUGHT_ge = ge;
									} catch (Exception e) {
										CAUGHT_ge = ValueUtil.createInvalidValue(e);
									}
									if (CAUGHT_ge == ValueUtil.TRUE_VALUE) {
										or = ValueUtil.TRUE_VALUE;
									} else {
										if (CAUGHT_ge instanceof InvalidValueException) {
											throw (InvalidValueException) CAUGHT_ge;
										}
										or = ValueUtil.FALSE_VALUE;
									}
								}
								CAUGHT_or = or;
							} catch (Exception e) {
								CAUGHT_or = ValueUtil.createInvalidValue(e);
							}
							final /*@Thrown*/ Boolean and;
							if (CAUGHT_or == ValueUtil.FALSE_VALUE) {
								and = ValueUtil.FALSE_VALUE;
							} else {
								/*@Caught*/ Object CAUGHT_or_0;
								try {
									final /*@NonInvalid*/ Double protein = this.getProtein();
									final /*@NonInvalid*/ RealValue BOXED_protein = protein == null ? null
											: ValueUtil.realValueOf(protein);
									final /*@NonInvalid*/ boolean eq_0 = BOXED_protein == null;
									final /*@Thrown*/ Boolean or_0;
									if (eq_0) {
										or_0 = ValueUtil.TRUE_VALUE;
									} else {
										/*@Caught*/ Object CAUGHT_ge_0;
										try {
											if (protein == null) {
												throw new InvalidValueException(
														"Null \'\'OclComparable\'\' rather than \'\'OclVoid\'\' value required");
											}
											final /*@Thrown*/ RealValue BOXED_protein_0 = ValueUtil
													.realValueOf(protein);
											final /*@Thrown*/ boolean ge_0 = OclComparableGreaterThanEqualOperation.INSTANCE
													.evaluate(executor, BOXED_protein_0, RecipebookTables.INT_0)
													.booleanValue();
											CAUGHT_ge_0 = ge_0;
										} catch (Exception e) {
											CAUGHT_ge_0 = ValueUtil.createInvalidValue(e);
										}
										if (CAUGHT_ge_0 == ValueUtil.TRUE_VALUE) {
											or_0 = ValueUtil.TRUE_VALUE;
										} else {
											if (CAUGHT_ge_0 instanceof InvalidValueException) {
												throw (InvalidValueException) CAUGHT_ge_0;
											}
											or_0 = ValueUtil.FALSE_VALUE;
										}
									}
									CAUGHT_or_0 = or_0;
								} catch (Exception e) {
									CAUGHT_or_0 = ValueUtil.createInvalidValue(e);
								}
								if (CAUGHT_or_0 == ValueUtil.FALSE_VALUE) {
									and = ValueUtil.FALSE_VALUE;
								} else {
									if (CAUGHT_or instanceof InvalidValueException) {
										throw (InvalidValueException) CAUGHT_or;
									}
									if (CAUGHT_or_0 instanceof InvalidValueException) {
										throw (InvalidValueException) CAUGHT_or_0;
									}
									if ((CAUGHT_or == null) || (CAUGHT_or_0 == null)) {
										and = null;
									} else {
										and = ValueUtil.TRUE_VALUE;
									}
								}
							}
							CAUGHT_and = and;
						} catch (Exception e) {
							CAUGHT_and = ValueUtil.createInvalidValue(e);
						}
						final /*@Thrown*/ Boolean and_0;
						if (CAUGHT_and == ValueUtil.FALSE_VALUE) {
							and_0 = ValueUtil.FALSE_VALUE;
						} else {
							/*@Caught*/ Object CAUGHT_or_1;
							try {
								final /*@NonInvalid*/ Double fats = this.getFats();
								final /*@NonInvalid*/ RealValue BOXED_fats = fats == null ? null
										: ValueUtil.realValueOf(fats);
								final /*@NonInvalid*/ boolean eq_1 = BOXED_fats == null;
								final /*@Thrown*/ Boolean or_1;
								if (eq_1) {
									or_1 = ValueUtil.TRUE_VALUE;
								} else {
									/*@Caught*/ Object CAUGHT_ge_1;
									try {
										if (fats == null) {
											throw new InvalidValueException(
													"Null \'\'OclComparable\'\' rather than \'\'OclVoid\'\' value required");
										}
										final /*@Thrown*/ RealValue BOXED_fats_0 = ValueUtil.realValueOf(fats);
										final /*@Thrown*/ boolean ge_1 = OclComparableGreaterThanEqualOperation.INSTANCE
												.evaluate(executor, BOXED_fats_0, RecipebookTables.INT_0)
												.booleanValue();
										CAUGHT_ge_1 = ge_1;
									} catch (Exception e) {
										CAUGHT_ge_1 = ValueUtil.createInvalidValue(e);
									}
									if (CAUGHT_ge_1 == ValueUtil.TRUE_VALUE) {
										or_1 = ValueUtil.TRUE_VALUE;
									} else {
										if (CAUGHT_ge_1 instanceof InvalidValueException) {
											throw (InvalidValueException) CAUGHT_ge_1;
										}
										or_1 = ValueUtil.FALSE_VALUE;
									}
								}
								CAUGHT_or_1 = or_1;
							} catch (Exception e) {
								CAUGHT_or_1 = ValueUtil.createInvalidValue(e);
							}
							if (CAUGHT_or_1 == ValueUtil.FALSE_VALUE) {
								and_0 = ValueUtil.FALSE_VALUE;
							} else {
								if (CAUGHT_and instanceof InvalidValueException) {
									throw (InvalidValueException) CAUGHT_and;
								}
								if (CAUGHT_or_1 instanceof InvalidValueException) {
									throw (InvalidValueException) CAUGHT_or_1;
								}
								if ((CAUGHT_and == null) || (CAUGHT_or_1 == null)) {
									and_0 = null;
								} else {
									and_0 = ValueUtil.TRUE_VALUE;
								}
							}
						}
						CAUGHT_and_0 = and_0;
					} catch (Exception e) {
						CAUGHT_and_0 = ValueUtil.createInvalidValue(e);
					}
					final /*@Thrown*/ Boolean result;
					if (CAUGHT_and_0 == ValueUtil.FALSE_VALUE) {
						result = ValueUtil.FALSE_VALUE;
					} else {
						/*@Caught*/ Object CAUGHT_or_2;
						try {
							final /*@NonInvalid*/ Double kcal = this.getKcal();
							final /*@NonInvalid*/ RealValue BOXED_kcal = kcal == null ? null
									: ValueUtil.realValueOf(kcal);
							final /*@NonInvalid*/ boolean eq_2 = BOXED_kcal == null;
							final /*@Thrown*/ Boolean or_2;
							if (eq_2) {
								or_2 = ValueUtil.TRUE_VALUE;
							} else {
								/*@Caught*/ Object CAUGHT_ge_2;
								try {
									if (kcal == null) {
										throw new InvalidValueException(
												"Null \'\'OclComparable\'\' rather than \'\'OclVoid\'\' value required");
									}
									final /*@Thrown*/ RealValue BOXED_kcal_0 = ValueUtil.realValueOf(kcal);
									final /*@Thrown*/ boolean ge_2 = OclComparableGreaterThanEqualOperation.INSTANCE
											.evaluate(executor, BOXED_kcal_0, RecipebookTables.INT_0).booleanValue();
									CAUGHT_ge_2 = ge_2;
								} catch (Exception e) {
									CAUGHT_ge_2 = ValueUtil.createInvalidValue(e);
								}
								if (CAUGHT_ge_2 == ValueUtil.TRUE_VALUE) {
									or_2 = ValueUtil.TRUE_VALUE;
								} else {
									if (CAUGHT_ge_2 instanceof InvalidValueException) {
										throw (InvalidValueException) CAUGHT_ge_2;
									}
									or_2 = ValueUtil.FALSE_VALUE;
								}
							}
							CAUGHT_or_2 = or_2;
						} catch (Exception e) {
							CAUGHT_or_2 = ValueUtil.createInvalidValue(e);
						}
						if (CAUGHT_or_2 == ValueUtil.FALSE_VALUE) {
							result = ValueUtil.FALSE_VALUE;
						} else {
							if (CAUGHT_and_0 instanceof InvalidValueException) {
								throw (InvalidValueException) CAUGHT_and_0;
							}
							if (CAUGHT_or_2 instanceof InvalidValueException) {
								throw (InvalidValueException) CAUGHT_or_2;
							}
							if ((CAUGHT_and_0 == null) || (CAUGHT_or_2 == null)) {
								result = null;
							} else {
								result = ValueUtil.TRUE_VALUE;
							}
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
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case RecipebookPackage.RECIPE__INGREDIENTS:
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
		case RecipebookPackage.RECIPE__NAME:
			return getName();
		case RecipebookPackage.RECIPE__SERVINGS:
			return getServings();
		case RecipebookPackage.RECIPE__TIME_TO_COOK:
			return getTimeToCook();
		case RecipebookPackage.RECIPE__INSTRUCTIONS:
			return getInstructions();
		case RecipebookPackage.RECIPE__INGREDIENTS:
			return getIngredients();
		case RecipebookPackage.RECIPE__CARBS:
			return getCarbs();
		case RecipebookPackage.RECIPE__PROTEIN:
			return getProtein();
		case RecipebookPackage.RECIPE__FATS:
			return getFats();
		case RecipebookPackage.RECIPE__KCAL:
			return getKcal();
		case RecipebookPackage.RECIPE__BREAKFAST_SUITABILITY:
			return getBreakfastSuitability();
		case RecipebookPackage.RECIPE__LUNCH_SUITABILITY:
			return getLunchSuitability();
		case RecipebookPackage.RECIPE__DINNER_SUITABILITY:
			return getDinnerSuitability();
		case RecipebookPackage.RECIPE__VEGETARIAN:
			return isVegetarian();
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
		case RecipebookPackage.RECIPE__NAME:
			setName((String) newValue);
			return;
		case RecipebookPackage.RECIPE__SERVINGS:
			setServings((Integer) newValue);
			return;
		case RecipebookPackage.RECIPE__TIME_TO_COOK:
			setTimeToCook((Integer) newValue);
			return;
		case RecipebookPackage.RECIPE__INSTRUCTIONS:
			setInstructions((String) newValue);
			return;
		case RecipebookPackage.RECIPE__INGREDIENTS:
			getIngredients().clear();
			getIngredients().addAll((Collection<? extends RecipeIngredient>) newValue);
			return;
		case RecipebookPackage.RECIPE__CARBS:
			setCarbs((Double) newValue);
			return;
		case RecipebookPackage.RECIPE__PROTEIN:
			setProtein((Double) newValue);
			return;
		case RecipebookPackage.RECIPE__FATS:
			setFats((Double) newValue);
			return;
		case RecipebookPackage.RECIPE__KCAL:
			setKcal((Double) newValue);
			return;
		case RecipebookPackage.RECIPE__BREAKFAST_SUITABILITY:
			setBreakfastSuitability((Suitability) newValue);
			return;
		case RecipebookPackage.RECIPE__LUNCH_SUITABILITY:
			setLunchSuitability((Suitability) newValue);
			return;
		case RecipebookPackage.RECIPE__DINNER_SUITABILITY:
			setDinnerSuitability((Suitability) newValue);
			return;
		case RecipebookPackage.RECIPE__VEGETARIAN:
			setVegetarian((Boolean) newValue);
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
		case RecipebookPackage.RECIPE__NAME:
			setName(NAME_EDEFAULT);
			return;
		case RecipebookPackage.RECIPE__SERVINGS:
			setServings(SERVINGS_EDEFAULT);
			return;
		case RecipebookPackage.RECIPE__TIME_TO_COOK:
			setTimeToCook(TIME_TO_COOK_EDEFAULT);
			return;
		case RecipebookPackage.RECIPE__INSTRUCTIONS:
			setInstructions(INSTRUCTIONS_EDEFAULT);
			return;
		case RecipebookPackage.RECIPE__INGREDIENTS:
			getIngredients().clear();
			return;
		case RecipebookPackage.RECIPE__CARBS:
			setCarbs(CARBS_EDEFAULT);
			return;
		case RecipebookPackage.RECIPE__PROTEIN:
			setProtein(PROTEIN_EDEFAULT);
			return;
		case RecipebookPackage.RECIPE__FATS:
			setFats(FATS_EDEFAULT);
			return;
		case RecipebookPackage.RECIPE__KCAL:
			setKcal(KCAL_EDEFAULT);
			return;
		case RecipebookPackage.RECIPE__BREAKFAST_SUITABILITY:
			setBreakfastSuitability(BREAKFAST_SUITABILITY_EDEFAULT);
			return;
		case RecipebookPackage.RECIPE__LUNCH_SUITABILITY:
			setLunchSuitability(LUNCH_SUITABILITY_EDEFAULT);
			return;
		case RecipebookPackage.RECIPE__DINNER_SUITABILITY:
			setDinnerSuitability(DINNER_SUITABILITY_EDEFAULT);
			return;
		case RecipebookPackage.RECIPE__VEGETARIAN:
			setVegetarian(VEGETARIAN_EDEFAULT);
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
		case RecipebookPackage.RECIPE__NAME:
			return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
		case RecipebookPackage.RECIPE__SERVINGS:
			return servings != SERVINGS_EDEFAULT;
		case RecipebookPackage.RECIPE__TIME_TO_COOK:
			return timeToCook != TIME_TO_COOK_EDEFAULT;
		case RecipebookPackage.RECIPE__INSTRUCTIONS:
			return INSTRUCTIONS_EDEFAULT == null ? instructions != null : !INSTRUCTIONS_EDEFAULT.equals(instructions);
		case RecipebookPackage.RECIPE__INGREDIENTS:
			return ingredients != null && !ingredients.isEmpty();
		case RecipebookPackage.RECIPE__CARBS:
			return CARBS_EDEFAULT == null ? carbs != null : !CARBS_EDEFAULT.equals(carbs);
		case RecipebookPackage.RECIPE__PROTEIN:
			return PROTEIN_EDEFAULT == null ? protein != null : !PROTEIN_EDEFAULT.equals(protein);
		case RecipebookPackage.RECIPE__FATS:
			return FATS_EDEFAULT == null ? fats != null : !FATS_EDEFAULT.equals(fats);
		case RecipebookPackage.RECIPE__KCAL:
			return KCAL_EDEFAULT == null ? kcal != null : !KCAL_EDEFAULT.equals(kcal);
		case RecipebookPackage.RECIPE__BREAKFAST_SUITABILITY:
			return breakfastSuitability != BREAKFAST_SUITABILITY_EDEFAULT;
		case RecipebookPackage.RECIPE__LUNCH_SUITABILITY:
			return lunchSuitability != LUNCH_SUITABILITY_EDEFAULT;
		case RecipebookPackage.RECIPE__DINNER_SUITABILITY:
			return dinnerSuitability != DINNER_SUITABILITY_EDEFAULT;
		case RecipebookPackage.RECIPE__VEGETARIAN:
			return vegetarian != VEGETARIAN_EDEFAULT;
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
		case RecipebookPackage.RECIPE___POSITIVE_COOKING_TIME__DIAGNOSTICCHAIN_MAP:
			return PositiveCookingTime((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case RecipebookPackage.RECIPE___HAS_INGREDIENTS__DIAGNOSTICCHAIN_MAP:
			return HasIngredients((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case RecipebookPackage.RECIPE___NO_DUPLICATE_INGREDIENTS__DIAGNOSTICCHAIN_MAP:
			return NoDuplicateIngredients((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case RecipebookPackage.RECIPE___POSITIVE_SERVINGS__DIAGNOSTICCHAIN_MAP:
			return PositiveServings((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case RecipebookPackage.RECIPE___NAME_NOT_EMPTY__DIAGNOSTICCHAIN_MAP:
			return NameNotEmpty((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		case RecipebookPackage.RECIPE___NON_NEGATIVE_NUTRITION__DIAGNOSTICCHAIN_MAP:
			return NonNegativeNutrition((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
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
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (name: ");
		result.append(name);
		result.append(", servings: ");
		result.append(servings);
		result.append(", timeToCook: ");
		result.append(timeToCook);
		result.append(", instructions: ");
		result.append(instructions);
		result.append(", carbs: ");
		result.append(carbs);
		result.append(", protein: ");
		result.append(protein);
		result.append(", fats: ");
		result.append(fats);
		result.append(", kcal: ");
		result.append(kcal);
		result.append(", breakfastSuitability: ");
		result.append(breakfastSuitability);
		result.append(", lunchSuitability: ");
		result.append(lunchSuitability);
		result.append(", dinnerSuitability: ");
		result.append(dinnerSuitability);
		result.append(", vegetarian: ");
		result.append(vegetarian);
		result.append(')');
		return result.toString();
	}

} //RecipeImpl
