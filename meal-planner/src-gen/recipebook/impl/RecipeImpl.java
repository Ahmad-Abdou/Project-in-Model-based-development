/**
 */
package recipebook.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import recipebook.Recipe;
import recipebook.RecipeIngredient;
import recipebook.RecipebookPackage;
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
