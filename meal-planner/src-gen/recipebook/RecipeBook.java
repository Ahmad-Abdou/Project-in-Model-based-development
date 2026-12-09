/**
 */
package recipebook;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Recipe Book</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link recipebook.RecipeBook#getRecipes <em>Recipes</em>}</li>
 *   <li>{@link recipebook.RecipeBook#getIngredients <em>Ingredients</em>}</li>
 * </ul>
 *
 * @see recipebook.RecipebookPackage#getRecipeBook()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='uniqueRecipeNames uniqueIngredientNames ingredientsInCatalog'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot uniqueRecipeNames='recipes-&gt;isUnique(name)' uniqueIngredientNames='ingredients-&gt;isUnique(name)' ingredientsInCatalog='\n\t\t\trecipes.ingredients.ingredient-&gt;asSet()-&gt;forAll(i | ingredients-&gt;includes(i))'"
 * @generated
 */
public interface RecipeBook extends EObject {
	/**
	 * Returns the value of the '<em><b>Recipes</b></em>' containment reference list.
	 * The list contents are of type {@link recipebook.Recipe}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Recipes</em>' containment reference list.
	 * @see recipebook.RecipebookPackage#getRecipeBook_Recipes()
	 * @model containment="true"
	 * @generated
	 */
	EList<Recipe> getRecipes();

	/**
	 * Returns the value of the '<em><b>Ingredients</b></em>' containment reference list.
	 * The list contents are of type {@link recipebook.Ingredient}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ingredients</em>' containment reference list.
	 * @see recipebook.RecipebookPackage#getRecipeBook_Ingredients()
	 * @model containment="true"
	 * @generated
	 */
	EList<Ingredient> getIngredients();

} // RecipeBook
