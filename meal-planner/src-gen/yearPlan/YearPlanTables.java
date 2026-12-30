/*******************************************************************************
 *************************************************************************
 * This code follows the output of the OCL generator; regenerating it from the
 * genmodel below replaces it. Source:
 *   /meal-planner/models/year-plan/yearPlan.ecore
 * using:
 *   /meal-planner/models/year-plan/yearPlan.genmodel
 *   org.eclipse.ocl.examples.codegen.oclinecore.OCLinEcoreTables
 *
 * Do not edit it.
 *******************************************************************************/
package yearPlan;

import mealSchedule.MealSchedulePackage;
// import yearPlan.YearPlanPackage;
// import yearPlan.YearPlanTables;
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
import shoppingList.ShoppingListPackage;
import userPrefrences.UserPrefrencesPackage;

/**
 * YearPlanTables provides the dispatch tables for the yearPlan for use by the OCL dispatcher.
 *
 * In order to ensure correct static initialization, a top level class element must be accessed
 * before any nested class element. Therefore an access to PACKAGE.getClass() is recommended.
 */
public class YearPlanTables extends AbstractTables
{
	static {
		Init.initStart();
	}

	/**
	 *	The package descriptor for the package.
	 */
	public static final EcoreExecutorPackage PACKAGE = new EcoreExecutorPackage(YearPlanPackage.eINSTANCE);

	/**
	 *	The library of all packages and types.
	 */
	public static final ExecutorStandardLibrary LIBRARY = OCLstdlibTables.LIBRARY;

	/**
	 *	Constants used by auto-generated code.
	 */
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore = IdManager.getNsURIPackageId("http://www.eclipse.org/emf/2002/Ecore", null, EcorePackage.eINSTANCE);
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_example_org_s_yearPlan = IdManager.getNsURIPackageId("http://www.example.org/yearPlan", null, YearPlanPackage.eINSTANCE);
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_example_org_s_mealSchedule = IdManager.getNsURIPackageId("http://www.example.org/mealSchedule", null, MealSchedulePackage.eINSTANCE);
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_example_org_s_shoppingList = IdManager.getNsURIPackageId("http://www.example.org/shoppingList", null, ShoppingListPackage.eINSTANCE);
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_example_org_s_userPrefrences = IdManager.getNsURIPackageId("http://www.example.org/userPrefrences", null, UserPrefrencesPackage.eINSTANCE);
	public static final /*@NonInvalid*/ ClassId CLSSid_WeekPlan = YearPlanTables.PACKid_http_c_s_s_www_example_org_s_yearPlan.getClassId("WeekPlan", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_YearPlan = YearPlanTables.PACKid_http_c_s_s_www_example_org_s_yearPlan.getClassId("YearPlan", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_MealSchedule = YearPlanTables.PACKid_http_c_s_s_www_example_org_s_mealSchedule.getClassId("MealSchedule", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_ShoppingList = YearPlanTables.PACKid_http_c_s_s_www_example_org_s_shoppingList.getClassId("ShoppingList", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_UserPrefrences = YearPlanTables.PACKid_http_c_s_s_www_example_org_s_userPrefrences.getClassId("UserPrefrences", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EInt = YearPlanTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EInt", 0);
	public static final /*@NonInvalid*/ IntegerValue INT_0 = ValueUtil.integerValueOf("0");
	public static final /*@NonInvalid*/ IntegerValue INT_1 = ValueUtil.integerValueOf("1");
	public static final /*@NonInvalid*/ IntegerValue INT_53 = ValueUtil.integerValueOf("53");
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_WeekPlan = TypeId.ORDERED_SET.getSpecializedId(YearPlanTables.CLSSid_WeekPlan, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);

	/**
	 *	The type parameters for templated types and operations.
	 */
	public static class TypeParameters {
		static {
			Init.initStart();
			YearPlanTables.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of YearPlanTables::TypeParameters and all preceding sub-packages.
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

		public static final EcoreExecutorType _WeekPlan = new EcoreExecutorType(YearPlanPackage.Literals.WEEK_PLAN, PACKAGE, 0);
		public static final EcoreExecutorType _YearPlan = new EcoreExecutorType(YearPlanPackage.Literals.YEAR_PLAN, PACKAGE, 0);

		private static final EcoreExecutorType /*@NonNull*/ [] types = {
			_WeekPlan,
			_YearPlan
		};

		/*
		 *	Install the type descriptors in the package descriptor.
		 */
		static {
			PACKAGE.init(LIBRARY, types);
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of YearPlanTables::Types and all preceding sub-packages.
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

		private static final ExecutorFragment _WeekPlan__WeekPlan = new ExecutorFragment(Types._WeekPlan, YearPlanTables.Types._WeekPlan);
		private static final ExecutorFragment _WeekPlan__OclAny = new ExecutorFragment(Types._WeekPlan, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _WeekPlan__OclElement = new ExecutorFragment(Types._WeekPlan, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _YearPlan__YearPlan = new ExecutorFragment(Types._YearPlan, YearPlanTables.Types._YearPlan);
		private static final ExecutorFragment _YearPlan__OclAny = new ExecutorFragment(Types._YearPlan, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _YearPlan__OclElement = new ExecutorFragment(Types._YearPlan, OCLstdlibTables.Types._OclElement);

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of YearPlanTables::Fragments and all preceding sub-packages.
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
		 * Force initialization of the fields of YearPlanTables::Parameters and all preceding sub-packages.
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
		 * Force initialization of the fields of YearPlanTables::Operations and all preceding sub-packages.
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

		public static final ExecutorProperty _WeekPlan__number = new EcoreExecutorProperty(YearPlanPackage.Literals.WEEK_PLAN__NUMBER, Types._WeekPlan, 0);
		public static final ExecutorProperty _WeekPlan__preferences = new EcoreExecutorProperty(YearPlanPackage.Literals.WEEK_PLAN__PREFERENCES, Types._WeekPlan, 1);
		public static final ExecutorProperty _WeekPlan__schedule = new EcoreExecutorProperty(YearPlanPackage.Literals.WEEK_PLAN__SCHEDULE, Types._WeekPlan, 2);
		public static final ExecutorProperty _WeekPlan__shopping = new EcoreExecutorProperty(YearPlanPackage.Literals.WEEK_PLAN__SHOPPING, Types._WeekPlan, 3);
		public static final ExecutorProperty _WeekPlan__YearPlan__weeks = new ExecutorPropertyWithImplementation("YearPlan", Types._WeekPlan, 4, new EcoreLibraryOppositeProperty(YearPlanPackage.Literals.YEAR_PLAN__WEEKS));

		public static final ExecutorProperty _YearPlan__weeks = new EcoreExecutorProperty(YearPlanPackage.Literals.YEAR_PLAN__WEEKS, Types._YearPlan, 0);
		public static final ExecutorProperty _YearPlan__year = new EcoreExecutorProperty(YearPlanPackage.Literals.YEAR_PLAN__YEAR, Types._YearPlan, 1);
		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of YearPlanTables::Properties and all preceding sub-packages.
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

		private static final ExecutorFragment /*@NonNull*/ [] _WeekPlan =
			{
				Fragments._WeekPlan__OclAny /* 0 */,
				Fragments._WeekPlan__OclElement /* 1 */,
				Fragments._WeekPlan__WeekPlan /* 2 */
			};
		private static final int /*@NonNull*/ [] __WeekPlan = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _YearPlan =
			{
				Fragments._YearPlan__OclAny /* 0 */,
				Fragments._YearPlan__OclElement /* 1 */,
				Fragments._YearPlan__YearPlan /* 2 */
			};
		private static final int /*@NonNull*/ [] __YearPlan = { 1,1,1 };

		/**
		 *	Install the fragment descriptors in the class descriptors.
		 */
		static {
			Types._WeekPlan.initFragments(_WeekPlan, __WeekPlan);
			Types._YearPlan.initFragments(_YearPlan, __YearPlan);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of YearPlanTables::TypeFragments and all preceding sub-packages.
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

		private static final ExecutorOperation /*@NonNull*/ [] _WeekPlan__WeekPlan = {};
		private static final ExecutorOperation /*@NonNull*/ [] _WeekPlan__OclAny = {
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
		private static final ExecutorOperation /*@NonNull*/ [] _WeekPlan__OclElement = {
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

		private static final ExecutorOperation /*@NonNull*/ [] _YearPlan__YearPlan = {};
		private static final ExecutorOperation /*@NonNull*/ [] _YearPlan__OclAny = {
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
		private static final ExecutorOperation /*@NonNull*/ [] _YearPlan__OclElement = {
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
			Fragments._WeekPlan__WeekPlan.initOperations(_WeekPlan__WeekPlan);
			Fragments._WeekPlan__OclAny.initOperations(_WeekPlan__OclAny);
			Fragments._WeekPlan__OclElement.initOperations(_WeekPlan__OclElement);

			Fragments._YearPlan__YearPlan.initOperations(_YearPlan__YearPlan);
			Fragments._YearPlan__OclAny.initOperations(_YearPlan__OclAny);
			Fragments._YearPlan__OclElement.initOperations(_YearPlan__OclElement);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of YearPlanTables::FragmentOperations and all preceding sub-packages.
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

		private static final ExecutorProperty /*@NonNull*/ [] _WeekPlan = {
			YearPlanTables.Properties._WeekPlan__number,
			YearPlanTables.Properties._WeekPlan__preferences,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			YearPlanTables.Properties._WeekPlan__schedule,
			YearPlanTables.Properties._WeekPlan__shopping
		};

		private static final ExecutorProperty /*@NonNull*/ [] _YearPlan = {
			YearPlanTables.Properties._YearPlan__weeks,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			YearPlanTables.Properties._YearPlan__year
		};

		/**
		 *	Install the property descriptors in the fragment descriptors.
		 */
		static {
			Fragments._WeekPlan__WeekPlan.initProperties(_WeekPlan);
			Fragments._YearPlan__YearPlan.initProperties(_YearPlan);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of YearPlanTables::FragmentProperties and all preceding sub-packages.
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
		 * Force initialization of the fields of YearPlanTables::EnumerationLiterals and all preceding sub-packages.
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
		new YearPlanTables();
	}

	private YearPlanTables() {
		super(YearPlanPackage.eNS_URI);
	}
}
