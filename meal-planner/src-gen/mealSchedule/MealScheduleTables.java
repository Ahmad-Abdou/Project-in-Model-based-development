/*******************************************************************************
 *************************************************************************
 * This code is 100% auto-generated
 * from:
 *   /meal-planner/models/meal-schedule/mealSchedule.ecore
 * using:
 *   /meal-planner/models/meal-schedule/mealSchedule.genmodel
 *   org.eclipse.ocl.examples.codegen.oclinecore.OCLinEcoreTables
 *
 * Do not edit it.
 *******************************************************************************/
package mealSchedule;

import java.lang.String;
// import mealSchedule.MealSchedulePackage;
// import mealSchedule.MealScheduleTables;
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
import recipebook.RecipebookPackage;

/**
 * MealScheduleTables provides the dispatch tables for the mealSchedule for use by the OCL dispatcher.
 *
 * In order to ensure correct static initialization, a top level class element must be accessed
 * before any nested class element. Therefore an access to PACKAGE.getClass() is recommended.
 */
public class MealScheduleTables extends AbstractTables
{
	static {
		Init.initStart();
	}

	/**
	 *	The package descriptor for the package.
	 */
	public static final EcoreExecutorPackage PACKAGE = new EcoreExecutorPackage(MealSchedulePackage.eINSTANCE);

	/**
	 *	The library of all packages and types.
	 */
	public static final ExecutorStandardLibrary LIBRARY = OCLstdlibTables.LIBRARY;

	/**
	 *	Constants used by auto-generated code.
	 */
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore = IdManager.getNsURIPackageId("http://www.eclipse.org/emf/2002/Ecore", null, EcorePackage.eINSTANCE);
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_example_org_s_mealSchedule = IdManager.getNsURIPackageId("http://www.example.org/mealSchedule", null, MealSchedulePackage.eINSTANCE);
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_example_org_s_recipebook = IdManager.getNsURIPackageId("http://www.example.org/recipebook", null, RecipebookPackage.eINSTANCE);
	public static final /*@NonInvalid*/ ClassId CLSSid_Meal = MealScheduleTables.PACKid_http_c_s_s_www_example_org_s_mealSchedule.getClassId("Meal", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_MealSchedule = MealScheduleTables.PACKid_http_c_s_s_www_example_org_s_mealSchedule.getClassId("MealSchedule", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Recipe = MealScheduleTables.PACKid_http_c_s_s_www_example_org_s_recipebook.getClassId("Recipe", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EInt = MealScheduleTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EInt", 0);
	public static final /*@NonInvalid*/ IntegerValue INT_0 = ValueUtil.integerValueOf("0");
	public static final /*@NonInvalid*/ IntegerValue INT_1 = ValueUtil.integerValueOf("1");
	public static final /*@NonInvalid*/ String STR_Breakfast = "Breakfast";
	public static final /*@NonInvalid*/ String STR_Dinner = "Dinner";
	public static final /*@NonInvalid*/ String STR_Friday = "Friday";
	public static final /*@NonInvalid*/ String STR_Lunch = "Lunch";
	public static final /*@NonInvalid*/ String STR_Monday = "Monday";
	public static final /*@NonInvalid*/ String STR_Saturday = "Saturday";
	public static final /*@NonInvalid*/ String STR_Sunday = "Sunday";
	public static final /*@NonInvalid*/ String STR_Thursday = "Thursday";
	public static final /*@NonInvalid*/ String STR_Tuesday = "Tuesday";
	public static final /*@NonInvalid*/ String STR_Wednesday = "Wednesday";
	public static final /*@NonInvalid*/ String STR_quot = "/";
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Meal = TypeId.ORDERED_SET.getSpecializedId(MealScheduleTables.CLSSid_Meal, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);

	/**
	 *	The type parameters for templated types and operations.
	 */
	public static class TypeParameters {
		static {
			Init.initStart();
			MealScheduleTables.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of MealScheduleTables::TypeParameters and all preceding sub-packages.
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

		public static final EcoreExecutorType _Meal = new EcoreExecutorType(MealSchedulePackage.Literals.MEAL, PACKAGE, 0);
		public static final EcoreExecutorType _MealSchedule = new EcoreExecutorType(MealSchedulePackage.Literals.MEAL_SCHEDULE, PACKAGE, 0);

		private static final EcoreExecutorType /*@NonNull*/ [] types = {
			_Meal,
			_MealSchedule
		};

		/*
		 *	Install the type descriptors in the package descriptor.
		 */
		static {
			PACKAGE.init(LIBRARY, types);
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of MealScheduleTables::Types and all preceding sub-packages.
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

		private static final ExecutorFragment _Meal__Meal = new ExecutorFragment(Types._Meal, MealScheduleTables.Types._Meal);
		private static final ExecutorFragment _Meal__OclAny = new ExecutorFragment(Types._Meal, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Meal__OclElement = new ExecutorFragment(Types._Meal, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _MealSchedule__MealSchedule = new ExecutorFragment(Types._MealSchedule, MealScheduleTables.Types._MealSchedule);
		private static final ExecutorFragment _MealSchedule__OclAny = new ExecutorFragment(Types._MealSchedule, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _MealSchedule__OclElement = new ExecutorFragment(Types._MealSchedule, OCLstdlibTables.Types._OclElement);

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of MealScheduleTables::Fragments and all preceding sub-packages.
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
		 * Force initialization of the fields of MealScheduleTables::Parameters and all preceding sub-packages.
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
		 * Force initialization of the fields of MealScheduleTables::Operations and all preceding sub-packages.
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

		public static final ExecutorProperty _Meal__day = new EcoreExecutorProperty(MealSchedulePackage.Literals.MEAL__DAY, Types._Meal, 0);
		public static final ExecutorProperty _Meal__mealType = new EcoreExecutorProperty(MealSchedulePackage.Literals.MEAL__MEAL_TYPE, Types._Meal, 1);
		public static final ExecutorProperty _Meal__recipe = new EcoreExecutorProperty(MealSchedulePackage.Literals.MEAL__RECIPE, Types._Meal, 2);
		public static final ExecutorProperty _Meal__servings = new EcoreExecutorProperty(MealSchedulePackage.Literals.MEAL__SERVINGS, Types._Meal, 3);
		public static final ExecutorProperty _Meal__MealSchedule__meals = new ExecutorPropertyWithImplementation("MealSchedule", Types._Meal, 4, new EcoreLibraryOppositeProperty(MealSchedulePackage.Literals.MEAL_SCHEDULE__MEALS));

		public static final ExecutorProperty _MealSchedule__meals = new EcoreExecutorProperty(MealSchedulePackage.Literals.MEAL_SCHEDULE__MEALS, Types._MealSchedule, 0);
		public static final ExecutorProperty _MealSchedule__week = new EcoreExecutorProperty(MealSchedulePackage.Literals.MEAL_SCHEDULE__WEEK, Types._MealSchedule, 1);
		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of MealScheduleTables::Properties and all preceding sub-packages.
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

		private static final ExecutorFragment /*@NonNull*/ [] _Meal =
			{
				Fragments._Meal__OclAny /* 0 */,
				Fragments._Meal__OclElement /* 1 */,
				Fragments._Meal__Meal /* 2 */
			};
		private static final int /*@NonNull*/ [] __Meal = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _MealSchedule =
			{
				Fragments._MealSchedule__OclAny /* 0 */,
				Fragments._MealSchedule__OclElement /* 1 */,
				Fragments._MealSchedule__MealSchedule /* 2 */
			};
		private static final int /*@NonNull*/ [] __MealSchedule = { 1,1,1 };

		/**
		 *	Install the fragment descriptors in the class descriptors.
		 */
		static {
			Types._Meal.initFragments(_Meal, __Meal);
			Types._MealSchedule.initFragments(_MealSchedule, __MealSchedule);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of MealScheduleTables::TypeFragments and all preceding sub-packages.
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

		private static final ExecutorOperation /*@NonNull*/ [] _Meal__Meal = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Meal__OclAny = {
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
		private static final ExecutorOperation /*@NonNull*/ [] _Meal__OclElement = {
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

		private static final ExecutorOperation /*@NonNull*/ [] _MealSchedule__MealSchedule = {};
		private static final ExecutorOperation /*@NonNull*/ [] _MealSchedule__OclAny = {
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
		private static final ExecutorOperation /*@NonNull*/ [] _MealSchedule__OclElement = {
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
			Fragments._Meal__Meal.initOperations(_Meal__Meal);
			Fragments._Meal__OclAny.initOperations(_Meal__OclAny);
			Fragments._Meal__OclElement.initOperations(_Meal__OclElement);

			Fragments._MealSchedule__MealSchedule.initOperations(_MealSchedule__MealSchedule);
			Fragments._MealSchedule__OclAny.initOperations(_MealSchedule__OclAny);
			Fragments._MealSchedule__OclElement.initOperations(_MealSchedule__OclElement);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of MealScheduleTables::FragmentOperations and all preceding sub-packages.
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

		private static final ExecutorProperty /*@NonNull*/ [] _Meal = {
			MealScheduleTables.Properties._Meal__day,
			MealScheduleTables.Properties._Meal__mealType,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			MealScheduleTables.Properties._Meal__recipe,
			MealScheduleTables.Properties._Meal__servings
		};

		private static final ExecutorProperty /*@NonNull*/ [] _MealSchedule = {
			MealScheduleTables.Properties._MealSchedule__meals,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			MealScheduleTables.Properties._MealSchedule__week
		};

		/**
		 *	Install the property descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Meal__Meal.initProperties(_Meal);
			Fragments._MealSchedule__MealSchedule.initProperties(_MealSchedule);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of MealScheduleTables::FragmentProperties and all preceding sub-packages.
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
		 * Force initialization of the fields of MealScheduleTables::EnumerationLiterals and all preceding sub-packages.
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
		new MealScheduleTables();
	}

	private MealScheduleTables() {
		super(MealSchedulePackage.eNS_URI);
	}
}
