/*******************************************************************************
 *************************************************************************
 * This code is 100% auto-generated
 * from:
 *   /meal-planner/models/recipe-book/recipebook.ecore
 * using:
 *   /meal-planner/models/recipe-book/recipebook.genmodel
 *   org.eclipse.ocl.examples.codegen.oclinecore.OCLinEcoreTables
 *
 * Do not edit it.
 *******************************************************************************/
package recipebook;

import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.ocl.pivot.ids.ClassId;
import org.eclipse.ocl.pivot.ids.CollectionTypeId;
import org.eclipse.ocl.pivot.ids.DataTypeId;
import org.eclipse.ocl.pivot.ids.EnumerationId;
import org.eclipse.ocl.pivot.ids.IdManager;
import org.eclipse.ocl.pivot.ids.NsURIPackageId;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumeration;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumerationLiteral;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorPackage;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorType;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreLibraryOppositeProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorFragment;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorOperation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorPropertyWithImplementation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorStandardLibrary;
import org.eclipse.ocl.pivot.oclstdlib.OCLstdlibTables;
import org.eclipse.ocl.pivot.utilities.AbstractTables;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;
// import recipebook.RecipebookPackage;
// import recipebook.RecipebookTables;

/**
 * RecipebookTables provides the dispatch tables for the recipebook for use by the OCL dispatcher.
 *
 * In order to ensure correct static initialization, a top level class element must be accessed
 * before any nested class element. Therefore an access to PACKAGE.getClass() is recommended.
 */
public class RecipebookTables extends AbstractTables
{
	static {
		Init.initStart();
	}

	/**
	 *	The package descriptor for the package.
	 */
	public static final EcoreExecutorPackage PACKAGE = new EcoreExecutorPackage(RecipebookPackage.eINSTANCE);

	/**
	 *	The library of all packages and types.
	 */
	public static final ExecutorStandardLibrary LIBRARY = OCLstdlibTables.LIBRARY;

	/**
	 *	Constants used by auto-generated code.
	 */
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore = IdManager.getNsURIPackageId("http://www.eclipse.org/emf/2002/Ecore", null, EcorePackage.eINSTANCE);
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_example_org_s_recipebook = IdManager.getNsURIPackageId("http://www.example.org/recipebook", null, RecipebookPackage.eINSTANCE);
	public static final /*@NonInvalid*/ ClassId CLSSid_Ingredient = RecipebookTables.PACKid_http_c_s_s_www_example_org_s_recipebook.getClassId("Ingredient", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Recipe = RecipebookTables.PACKid_http_c_s_s_www_example_org_s_recipebook.getClassId("Recipe", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_RecipeBook = RecipebookTables.PACKid_http_c_s_s_www_example_org_s_recipebook.getClassId("RecipeBook", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_RecipeIngredient = RecipebookTables.PACKid_http_c_s_s_www_example_org_s_recipebook.getClassId("RecipeIngredient", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EDouble = RecipebookTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EDouble", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EDoubleObject = RecipebookTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EDoubleObject", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EInt = RecipebookTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EInt", 0);
	public static final /*@NonInvalid*/ EnumerationId ENUMid_Suitability = RecipebookTables.PACKid_http_c_s_s_www_example_org_s_recipebook.getEnumerationId("Suitability");
	public static final /*@NonInvalid*/ IntegerValue INT_0 = ValueUtil.integerValueOf("0");
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_RecipeIngredient = TypeId.BAG.getSpecializedId(RecipebookTables.CLSSid_RecipeIngredient, false, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Ingredient = TypeId.ORDERED_SET.getSpecializedId(RecipebookTables.CLSSid_Ingredient, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Recipe = TypeId.ORDERED_SET.getSpecializedId(RecipebookTables.CLSSid_Recipe, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_RecipeIngredient = TypeId.ORDERED_SET.getSpecializedId(RecipebookTables.CLSSid_RecipeIngredient, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId SEQ_CLSSid_Ingredient = TypeId.SEQUENCE.getSpecializedId(RecipebookTables.CLSSid_Ingredient, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId SEQ_CLSSid_RecipeIngredient = TypeId.SEQUENCE.getSpecializedId(RecipebookTables.CLSSid_RecipeIngredient, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId SET_CLSSid_Ingredient = TypeId.SET.getSpecializedId(RecipebookTables.CLSSid_Ingredient, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);

	/**
	 *	The type parameters for templated types and operations.
	 */
	public static class TypeParameters {
		static {
			Init.initStart();
			RecipebookTables.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of RecipebookTables::TypeParameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The type descriptors for each type.
	 */
	public static class Types {
		static {
			Init.initStart();
			TypeParameters.init();
		}

		public static final EcoreExecutorType _Ingredient = new EcoreExecutorType(RecipebookPackage.Literals.INGREDIENT, PACKAGE, 0);
		public static final EcoreExecutorType _Recipe = new EcoreExecutorType(RecipebookPackage.Literals.RECIPE, PACKAGE, 0);
		public static final EcoreExecutorType _RecipeBook = new EcoreExecutorType(RecipebookPackage.Literals.RECIPE_BOOK, PACKAGE, 0);
		public static final EcoreExecutorType _RecipeIngredient = new EcoreExecutorType(RecipebookPackage.Literals.RECIPE_INGREDIENT, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _Suitability = new EcoreExecutorEnumeration(RecipebookPackage.Literals.SUITABILITY, PACKAGE, 0);

		private static final EcoreExecutorType /*@NonNull*/ [] types = {
			_Ingredient,
			_Recipe,
			_RecipeBook,
			_RecipeIngredient,
			_Suitability
		};

		/*
		 *	Install the type descriptors in the package descriptor.
		 */
		static {
			PACKAGE.init(LIBRARY, types);
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of RecipebookTables::Types and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragment descriptors for the local elements of each type and its supertypes.
	 */
	public static class Fragments {
		static {
			Init.initStart();
			Types.init();
		}

		private static final ExecutorFragment _Ingredient__Ingredient = new ExecutorFragment(Types._Ingredient, RecipebookTables.Types._Ingredient);
		private static final ExecutorFragment _Ingredient__OclAny = new ExecutorFragment(Types._Ingredient, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Ingredient__OclElement = new ExecutorFragment(Types._Ingredient, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Recipe__OclAny = new ExecutorFragment(Types._Recipe, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Recipe__OclElement = new ExecutorFragment(Types._Recipe, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Recipe__Recipe = new ExecutorFragment(Types._Recipe, RecipebookTables.Types._Recipe);

		private static final ExecutorFragment _RecipeBook__OclAny = new ExecutorFragment(Types._RecipeBook, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _RecipeBook__OclElement = new ExecutorFragment(Types._RecipeBook, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _RecipeBook__RecipeBook = new ExecutorFragment(Types._RecipeBook, RecipebookTables.Types._RecipeBook);

		private static final ExecutorFragment _RecipeIngredient__OclAny = new ExecutorFragment(Types._RecipeIngredient, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _RecipeIngredient__OclElement = new ExecutorFragment(Types._RecipeIngredient, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _RecipeIngredient__RecipeIngredient = new ExecutorFragment(Types._RecipeIngredient, RecipebookTables.Types._RecipeIngredient);

		private static final ExecutorFragment _Suitability__OclAny = new ExecutorFragment(Types._Suitability, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Suitability__OclElement = new ExecutorFragment(Types._Suitability, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Suitability__OclEnumeration = new ExecutorFragment(Types._Suitability, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _Suitability__OclType = new ExecutorFragment(Types._Suitability, OCLstdlibTables.Types._OclType);
		private static final ExecutorFragment _Suitability__Suitability = new ExecutorFragment(Types._Suitability, RecipebookTables.Types._Suitability);

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of RecipebookTables::Fragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The parameter lists shared by operations.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Parameters {
		static {
			Init.initStart();
			Fragments.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of RecipebookTables::Parameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The operation descriptors for each operation of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Operations {
		static {
			Init.initStart();
			Parameters.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of RecipebookTables::Operations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The property descriptors for each property of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Properties {
		static {
			Init.initStart();
			Operations.init();
		}

		public static final ExecutorProperty _Ingredient__category = new EcoreExecutorProperty(RecipebookPackage.Literals.INGREDIENT__CATEGORY, Types._Ingredient, 0);
		public static final ExecutorProperty _Ingredient__name = new EcoreExecutorProperty(RecipebookPackage.Literals.INGREDIENT__NAME, Types._Ingredient, 1);
		public static final ExecutorProperty _Ingredient__RecipeBook__ingredients = new ExecutorPropertyWithImplementation("RecipeBook", Types._Ingredient, 2, new EcoreLibraryOppositeProperty(RecipebookPackage.Literals.RECIPE_BOOK__INGREDIENTS));
		public static final ExecutorProperty _Ingredient__RecipeIngredient__ingredient = new ExecutorPropertyWithImplementation("RecipeIngredient", Types._Ingredient, 3, new EcoreLibraryOppositeProperty(RecipebookPackage.Literals.RECIPE_INGREDIENT__INGREDIENT));

		public static final ExecutorProperty _Recipe__breakfastSuitability = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE__BREAKFAST_SUITABILITY, Types._Recipe, 0);
		public static final ExecutorProperty _Recipe__carbs = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE__CARBS, Types._Recipe, 1);
		public static final ExecutorProperty _Recipe__dinnerSuitability = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE__DINNER_SUITABILITY, Types._Recipe, 2);
		public static final ExecutorProperty _Recipe__fats = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE__FATS, Types._Recipe, 3);
		public static final ExecutorProperty _Recipe__ingredients = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE__INGREDIENTS, Types._Recipe, 4);
		public static final ExecutorProperty _Recipe__instructions = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE__INSTRUCTIONS, Types._Recipe, 5);
		public static final ExecutorProperty _Recipe__kcal = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE__KCAL, Types._Recipe, 6);
		public static final ExecutorProperty _Recipe__lunchSuitability = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE__LUNCH_SUITABILITY, Types._Recipe, 7);
		public static final ExecutorProperty _Recipe__name = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE__NAME, Types._Recipe, 8);
		public static final ExecutorProperty _Recipe__protein = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE__PROTEIN, Types._Recipe, 9);
		public static final ExecutorProperty _Recipe__servings = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE__SERVINGS, Types._Recipe, 10);
		public static final ExecutorProperty _Recipe__timeToCook = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE__TIME_TO_COOK, Types._Recipe, 11);
		public static final ExecutorProperty _Recipe__vegetarian = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE__VEGETARIAN, Types._Recipe, 12);
		public static final ExecutorProperty _Recipe__RecipeBook__recipes = new ExecutorPropertyWithImplementation("RecipeBook", Types._Recipe, 13, new EcoreLibraryOppositeProperty(RecipebookPackage.Literals.RECIPE_BOOK__RECIPES));

		public static final ExecutorProperty _RecipeBook__ingredients = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE_BOOK__INGREDIENTS, Types._RecipeBook, 0);
		public static final ExecutorProperty _RecipeBook__recipes = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE_BOOK__RECIPES, Types._RecipeBook, 1);

		public static final ExecutorProperty _RecipeIngredient__ingredient = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE_INGREDIENT__INGREDIENT, Types._RecipeIngredient, 0);
		public static final ExecutorProperty _RecipeIngredient__quantity = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE_INGREDIENT__QUANTITY, Types._RecipeIngredient, 1);
		public static final ExecutorProperty _RecipeIngredient__unit = new EcoreExecutorProperty(RecipebookPackage.Literals.RECIPE_INGREDIENT__UNIT, Types._RecipeIngredient, 2);
		public static final ExecutorProperty _RecipeIngredient__Recipe__ingredients = new ExecutorPropertyWithImplementation("Recipe", Types._RecipeIngredient, 3, new EcoreLibraryOppositeProperty(RecipebookPackage.Literals.RECIPE__INGREDIENTS));
		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of RecipebookTables::Properties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragments for all base types in depth order: OclAny first, OclSelf last.
	 */
	public static class TypeFragments {
		static {
			Init.initStart();
			Properties.init();
		}

		private static final ExecutorFragment /*@NonNull*/ [] _Ingredient =
			{
				Fragments._Ingredient__OclAny /* 0 */,
				Fragments._Ingredient__OclElement /* 1 */,
				Fragments._Ingredient__Ingredient /* 2 */
			};
		private static final int /*@NonNull*/ [] __Ingredient = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Recipe =
			{
				Fragments._Recipe__OclAny /* 0 */,
				Fragments._Recipe__OclElement /* 1 */,
				Fragments._Recipe__Recipe /* 2 */
			};
		private static final int /*@NonNull*/ [] __Recipe = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _RecipeBook =
			{
				Fragments._RecipeBook__OclAny /* 0 */,
				Fragments._RecipeBook__OclElement /* 1 */,
				Fragments._RecipeBook__RecipeBook /* 2 */
			};
		private static final int /*@NonNull*/ [] __RecipeBook = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _RecipeIngredient =
			{
				Fragments._RecipeIngredient__OclAny /* 0 */,
				Fragments._RecipeIngredient__OclElement /* 1 */,
				Fragments._RecipeIngredient__RecipeIngredient /* 2 */
			};
		private static final int /*@NonNull*/ [] __RecipeIngredient = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Suitability =
			{
				Fragments._Suitability__OclAny /* 0 */,
				Fragments._Suitability__OclElement /* 1 */,
				Fragments._Suitability__OclType /* 2 */,
				Fragments._Suitability__OclEnumeration /* 3 */,
				Fragments._Suitability__Suitability /* 4 */
			};
		private static final int /*@NonNull*/ [] __Suitability = { 1,1,1,1,1 };

		/**
		 *	Install the fragment descriptors in the class descriptors.
		 */
		static {
			Types._Ingredient.initFragments(_Ingredient, __Ingredient);
			Types._Recipe.initFragments(_Recipe, __Recipe);
			Types._RecipeBook.initFragments(_RecipeBook, __RecipeBook);
			Types._RecipeIngredient.initFragments(_RecipeIngredient, __RecipeIngredient);
			Types._Suitability.initFragments(_Suitability, __Suitability);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of RecipebookTables::TypeFragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local operations or local operation overrides for each fragment of each type.
	 */
	public static class FragmentOperations {
		static {
			Init.initStart();
			TypeFragments.init();
		}

		private static final ExecutorOperation /*@NonNull*/ [] _Ingredient__Ingredient = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Ingredient__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Ingredient__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Recipe__Recipe = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Recipe__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Recipe__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _RecipeBook__RecipeBook = {};
		private static final ExecutorOperation /*@NonNull*/ [] _RecipeBook__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _RecipeBook__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _RecipeIngredient__RecipeIngredient = {};
		private static final ExecutorOperation /*@NonNull*/ [] _RecipeIngredient__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _RecipeIngredient__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Suitability__Suitability = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Suitability__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Suitability__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Suitability__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Suitability__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		/*
		 *	Install the operation descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Ingredient__Ingredient.initOperations(_Ingredient__Ingredient);
			Fragments._Ingredient__OclAny.initOperations(_Ingredient__OclAny);
			Fragments._Ingredient__OclElement.initOperations(_Ingredient__OclElement);

			Fragments._Recipe__OclAny.initOperations(_Recipe__OclAny);
			Fragments._Recipe__OclElement.initOperations(_Recipe__OclElement);
			Fragments._Recipe__Recipe.initOperations(_Recipe__Recipe);

			Fragments._RecipeBook__OclAny.initOperations(_RecipeBook__OclAny);
			Fragments._RecipeBook__OclElement.initOperations(_RecipeBook__OclElement);
			Fragments._RecipeBook__RecipeBook.initOperations(_RecipeBook__RecipeBook);

			Fragments._RecipeIngredient__OclAny.initOperations(_RecipeIngredient__OclAny);
			Fragments._RecipeIngredient__OclElement.initOperations(_RecipeIngredient__OclElement);
			Fragments._RecipeIngredient__RecipeIngredient.initOperations(_RecipeIngredient__RecipeIngredient);

			Fragments._Suitability__OclAny.initOperations(_Suitability__OclAny);
			Fragments._Suitability__OclElement.initOperations(_Suitability__OclElement);
			Fragments._Suitability__OclEnumeration.initOperations(_Suitability__OclEnumeration);
			Fragments._Suitability__OclType.initOperations(_Suitability__OclType);
			Fragments._Suitability__Suitability.initOperations(_Suitability__Suitability);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of RecipebookTables::FragmentOperations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local properties for the local fragment of each type.
	 */
	public static class FragmentProperties {
		static {
			Init.initStart();
			FragmentOperations.init();
		}

		private static final ExecutorProperty /*@NonNull*/ [] _Ingredient = {
			RecipebookTables.Properties._Ingredient__category,
			RecipebookTables.Properties._Ingredient__name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Recipe = {
			RecipebookTables.Properties._Recipe__breakfastSuitability,
			RecipebookTables.Properties._Recipe__carbs,
			RecipebookTables.Properties._Recipe__dinnerSuitability,
			RecipebookTables.Properties._Recipe__fats,
			RecipebookTables.Properties._Recipe__ingredients,
			RecipebookTables.Properties._Recipe__instructions,
			RecipebookTables.Properties._Recipe__kcal,
			RecipebookTables.Properties._Recipe__lunchSuitability,
			RecipebookTables.Properties._Recipe__name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			RecipebookTables.Properties._Recipe__protein,
			RecipebookTables.Properties._Recipe__servings,
			RecipebookTables.Properties._Recipe__timeToCook,
			RecipebookTables.Properties._Recipe__vegetarian
		};

		private static final ExecutorProperty /*@NonNull*/ [] _RecipeBook = {
			RecipebookTables.Properties._RecipeBook__ingredients,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			RecipebookTables.Properties._RecipeBook__recipes
		};

		private static final ExecutorProperty /*@NonNull*/ [] _RecipeIngredient = {
			RecipebookTables.Properties._RecipeIngredient__ingredient,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			RecipebookTables.Properties._RecipeIngredient__quantity,
			RecipebookTables.Properties._RecipeIngredient__unit
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Suitability = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		/**
		 *	Install the property descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Ingredient__Ingredient.initProperties(_Ingredient);
			Fragments._Recipe__Recipe.initProperties(_Recipe);
			Fragments._RecipeBook__RecipeBook.initProperties(_RecipeBook);
			Fragments._RecipeIngredient__RecipeIngredient.initProperties(_RecipeIngredient);
			Fragments._Suitability__Suitability.initProperties(_Suitability);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of RecipebookTables::FragmentProperties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of enumeration literals for each enumeration.
	 */
	public static class EnumerationLiterals {
		static {
			Init.initStart();
			FragmentProperties.init();
		}

		public static final EcoreExecutorEnumerationLiteral _Suitability__APPROPRIATE = new EcoreExecutorEnumerationLiteral(RecipebookPackage.Literals.SUITABILITY.getEEnumLiteral("APPROPRIATE"), Types._Suitability, 0);
		public static final EcoreExecutorEnumerationLiteral _Suitability__SO_SO = new EcoreExecutorEnumerationLiteral(RecipebookPackage.Literals.SUITABILITY.getEEnumLiteral("SO_SO"), Types._Suitability, 1);
		public static final EcoreExecutorEnumerationLiteral _Suitability__INAPPROPRIATE = new EcoreExecutorEnumerationLiteral(RecipebookPackage.Literals.SUITABILITY.getEEnumLiteral("INAPPROPRIATE"), Types._Suitability, 2);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _Suitability = {
			_Suitability__APPROPRIATE,
			_Suitability__SO_SO,
			_Suitability__INAPPROPRIATE
		};

		/**
		 *	Install the enumeration literals in the enumerations.
		 */
		static {
			Types._Suitability.initLiterals(_Suitability);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of RecipebookTables::EnumerationLiterals and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 * The multiple packages above avoid problems with the Java 65536 byte limit but introduce a difficulty in ensuring that
	 * static construction occurs in the disciplined order of the packages when construction may start in any of the packages.
	 * The problem is resolved by ensuring that the static construction of each package first initializes its immediate predecessor.
	 * On completion of predecessor initialization, the residual packages are initialized by starting an initialization in the last package.
	 * This class maintains a count so that the various predecessors can distinguish whether they are the starting point and so
	 * ensure that residual construction occurs just once after all predecessors.
	 */
	private static class Init {
		/**
		 * Counter of nested static constructions. On return to zero residual construction starts. -ve once residual construction started.
		 */
		private static int initCount = 0;

		/**
		 * Invoked at the start of a static construction to defer residual construction until primary constructions complete.
		 */
		private static void initStart() {
			if (initCount >= 0) {
				initCount++;
			}
		}

		/**
		 * Invoked at the end of a static construction to activate residual construction once primary constructions complete.
		 */
		private static void initEnd() {
			if (initCount > 0) {
				if (--initCount == 0) {
					initCount = -1;
					EnumerationLiterals.init();
				}
			}
		}
	}

	static {
		Init.initEnd();
	}

	/*
	 * Force initialization of outer fields. Inner fields are lazily initialized.
	 */
	public static void init() {
		new RecipebookTables();
	}

	private RecipebookTables() {
		super(RecipebookPackage.eNS_URI);
	}
}
