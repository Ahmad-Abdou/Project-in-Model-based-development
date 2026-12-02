/**
 */
package recipebook.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import recipebook.Ingredient;
import recipebook.Recipe;
import recipebook.RecipeBook;
import recipebook.RecipebookPackage;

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

} //RecipeBookImpl
