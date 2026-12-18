/*******************************************************************************
 *************************************************************************
 * This code is 100% auto-generated
 * from:
 *   /meal-planner/models/user-preferences/userPrefrences.ecore
 * using:
 *   /meal-planner/models/user-preferences/userPrefrences.genmodel
 *   org.eclipse.ocl.examples.codegen.oclinecore.OCLinEcoreTables
 *
 * Do not edit it.
 *******************************************************************************/
package userPrefrences;

import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.ocl.pivot.ids.ClassId;
import org.eclipse.ocl.pivot.ids.CollectionTypeId;
import org.eclipse.ocl.pivot.ids.DataTypeId;
import org.eclipse.ocl.pivot.ids.IdManager;
import org.eclipse.ocl.pivot.ids.NsURIPackageId;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorPackage;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorType;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorFragment;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorOperation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorStandardLibrary;
import org.eclipse.ocl.pivot.oclstdlib.OCLstdlibTables;
import org.eclipse.ocl.pivot.utilities.AbstractTables;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;
import recipebook.RecipebookPackage;
// import userPrefrences.UserPrefrencesPackage;
// import userPrefrences.UserPrefrencesTables;

/**
 * UserPrefrencesTables provides the dispatch tables for the userPrefrences for use by the OCL dispatcher.
 *
 * In order to ensure correct static initialization, a top level class element must be accessed
 * before any nested class element. Therefore an access to PACKAGE.getClass() is recommended.
 */
public class UserPrefrencesTables extends AbstractTables
{
	static {
		Init.initStart();
	}

	/**
	 *	The package descriptor for the package.
	 */
	public static final EcoreExecutorPackage PACKAGE = new EcoreExecutorPackage(UserPrefrencesPackage.eINSTANCE);

	/**
	 *	The library of all packages and types.
	 */
	public static final ExecutorStandardLibrary LIBRARY = OCLstdlibTables.LIBRARY;

	/**
	 *	Constants used by auto-generated code.
	 */
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore = IdManager.getNsURIPackageId("http://www.eclipse.org/emf/2002/Ecore", null, EcorePackage.eINSTANCE);
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_example_org_s_recipebook = IdManager.getNsURIPackageId("http://www.example.org/recipebook", null, RecipebookPackage.eINSTANCE);
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_example_org_s_userPrefrences = IdManager.getNsURIPackageId("http://www.example.org/userPrefrences", null, UserPrefrencesPackage.eINSTANCE);
	public static final /*@NonInvalid*/ ClassId CLSSid_Ingredient = UserPrefrencesTables.PACKid_http_c_s_s_www_example_org_s_recipebook.getClassId("Ingredient", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_UserPrefrences = UserPrefrencesTables.PACKid_http_c_s_s_www_example_org_s_userPrefrences.getClassId("UserPrefrences", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EDouble = UserPrefrencesTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EDouble", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EDoubleObject = UserPrefrencesTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EDoubleObject", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EInt = UserPrefrencesTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EInt", 0);
	public static final /*@NonInvalid*/ IntegerValue INT_0 = ValueUtil.integerValueOf("0");
	public static final /*@NonInvalid*/ IntegerValue INT_1 = ValueUtil.integerValueOf("1");
	public static final /*@NonInvalid*/ IntegerValue INT_7 = ValueUtil.integerValueOf("7");
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Ingredient = TypeId.ORDERED_SET.getSpecializedId(UserPrefrencesTables.CLSSid_Ingredient, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);

	/**
	 *	The type parameters for templated types and operations.
	 */
	public static class TypeParameters {
		static {
			Init.initStart();
			UserPrefrencesTables.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of UserPrefrencesTables::TypeParameters and all preceding sub-packages.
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

		public static final EcoreExecutorType _UserPrefrences = new EcoreExecutorType(UserPrefrencesPackage.Literals.USER_PREFRENCES, PACKAGE, 0);

		private static final EcoreExecutorType /*@NonNull*/ [] types = {
			_UserPrefrences
		};

		/*
		 *	Install the type descriptors in the package descriptor.
		 */
		static {
			PACKAGE.init(LIBRARY, types);
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of UserPrefrencesTables::Types and all preceding sub-packages.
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

		private static final ExecutorFragment _UserPrefrences__OclAny = new ExecutorFragment(Types._UserPrefrences, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _UserPrefrences__OclElement = new ExecutorFragment(Types._UserPrefrences, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _UserPrefrences__UserPrefrences = new ExecutorFragment(Types._UserPrefrences, UserPrefrencesTables.Types._UserPrefrences);

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of UserPrefrencesTables::Fragments and all preceding sub-packages.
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
		 * Force initialization of the fields of UserPrefrencesTables::Parameters and all preceding sub-packages.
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
		 * Force initialization of the fields of UserPrefrencesTables::Operations and all preceding sub-packages.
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

		public static final ExecutorProperty _UserPrefrences__daysPerWeek = new EcoreExecutorProperty(UserPrefrencesPackage.Literals.USER_PREFRENCES__DAYS_PER_WEEK, Types._UserPrefrences, 0);
		public static final ExecutorProperty _UserPrefrences__excludeIngredients = new EcoreExecutorProperty(UserPrefrencesPackage.Literals.USER_PREFRENCES__EXCLUDE_INGREDIENTS, Types._UserPrefrences, 1);
		public static final ExecutorProperty _UserPrefrences__maxCookingTime = new EcoreExecutorProperty(UserPrefrencesPackage.Literals.USER_PREFRENCES__MAX_COOKING_TIME, Types._UserPrefrences, 2);
		public static final ExecutorProperty _UserPrefrences__maxKcal = new EcoreExecutorProperty(UserPrefrencesPackage.Literals.USER_PREFRENCES__MAX_KCAL, Types._UserPrefrences, 3);
		public static final ExecutorProperty _UserPrefrences__numberOfPeople = new EcoreExecutorProperty(UserPrefrencesPackage.Literals.USER_PREFRENCES__NUMBER_OF_PEOPLE, Types._UserPrefrences, 4);
		public static final ExecutorProperty _UserPrefrences__vegetarianOnly = new EcoreExecutorProperty(UserPrefrencesPackage.Literals.USER_PREFRENCES__VEGETARIAN_ONLY, Types._UserPrefrences, 5);
		public static final ExecutorProperty _UserPrefrences__weeklyBudget = new EcoreExecutorProperty(UserPrefrencesPackage.Literals.USER_PREFRENCES__WEEKLY_BUDGET, Types._UserPrefrences, 6);
		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of UserPrefrencesTables::Properties and all preceding sub-packages.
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

		private static final ExecutorFragment /*@NonNull*/ [] _UserPrefrences =
			{
				Fragments._UserPrefrences__OclAny /* 0 */,
				Fragments._UserPrefrences__OclElement /* 1 */,
				Fragments._UserPrefrences__UserPrefrences /* 2 */
			};
		private static final int /*@NonNull*/ [] __UserPrefrences = { 1,1,1 };

		/**
		 *	Install the fragment descriptors in the class descriptors.
		 */
		static {
			Types._UserPrefrences.initFragments(_UserPrefrences, __UserPrefrences);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of UserPrefrencesTables::TypeFragments and all preceding sub-packages.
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

		private static final ExecutorOperation /*@NonNull*/ [] _UserPrefrences__UserPrefrences = {};
		private static final ExecutorOperation /*@NonNull*/ [] _UserPrefrences__OclAny = {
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
		private static final ExecutorOperation /*@NonNull*/ [] _UserPrefrences__OclElement = {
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

		/*
		 *	Install the operation descriptors in the fragment descriptors.
		 */
		static {
			Fragments._UserPrefrences__OclAny.initOperations(_UserPrefrences__OclAny);
			Fragments._UserPrefrences__OclElement.initOperations(_UserPrefrences__OclElement);
			Fragments._UserPrefrences__UserPrefrences.initOperations(_UserPrefrences__UserPrefrences);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of UserPrefrencesTables::FragmentOperations and all preceding sub-packages.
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

		private static final ExecutorProperty /*@NonNull*/ [] _UserPrefrences = {
			UserPrefrencesTables.Properties._UserPrefrences__daysPerWeek,
			UserPrefrencesTables.Properties._UserPrefrences__excludeIngredients,
			UserPrefrencesTables.Properties._UserPrefrences__maxCookingTime,
			UserPrefrencesTables.Properties._UserPrefrences__maxKcal,
			UserPrefrencesTables.Properties._UserPrefrences__numberOfPeople,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			UserPrefrencesTables.Properties._UserPrefrences__vegetarianOnly,
			UserPrefrencesTables.Properties._UserPrefrences__weeklyBudget
		};

		/**
		 *	Install the property descriptors in the fragment descriptors.
		 */
		static {
			Fragments._UserPrefrences__UserPrefrences.initProperties(_UserPrefrences);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of UserPrefrencesTables::FragmentProperties and all preceding sub-packages.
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

		/**
		 *	Install the enumeration literals in the enumerations.
		 */
		static {

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of UserPrefrencesTables::EnumerationLiterals and all preceding sub-packages.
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
		new UserPrefrencesTables();
	}

	private UserPrefrencesTables() {
		super(UserPrefrencesPackage.eNS_URI);
	}
}
