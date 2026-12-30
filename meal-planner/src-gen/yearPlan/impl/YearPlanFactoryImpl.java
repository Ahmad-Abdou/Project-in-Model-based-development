/**
 */
package yearPlan.impl;

import yearPlan.*;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class YearPlanFactoryImpl extends EFactoryImpl implements YearPlanFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static YearPlanFactory init() {
		try {
			YearPlanFactory theYearPlanFactory = (YearPlanFactory) EPackage.Registry.INSTANCE
					.getEFactory(YearPlanPackage.eNS_URI);
			if (theYearPlanFactory != null) {
				return theYearPlanFactory;
			}
		} catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new YearPlanFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public YearPlanFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
		case YearPlanPackage.YEAR_PLAN:
			return createYearPlan();
		case YearPlanPackage.WEEK_PLAN:
			return createWeekPlan();
		default:
			throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public YearPlan createYearPlan() {
		YearPlanImpl yearPlan = new YearPlanImpl();
		return yearPlan;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public WeekPlan createWeekPlan() {
		WeekPlanImpl weekPlan = new WeekPlanImpl();
		return weekPlan;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public YearPlanPackage getYearPlanPackage() {
		return (YearPlanPackage) getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static YearPlanPackage getPackage() {
		return YearPlanPackage.eINSTANCE;
	}

} //YearPlanFactoryImpl
