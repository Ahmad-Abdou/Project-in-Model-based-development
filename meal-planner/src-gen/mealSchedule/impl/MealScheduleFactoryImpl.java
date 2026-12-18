/**
 */
package mealSchedule.impl;

import mealSchedule.*;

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
public class MealScheduleFactoryImpl extends EFactoryImpl implements MealScheduleFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static MealScheduleFactory init() {
		try {
			MealScheduleFactory theMealScheduleFactory = (MealScheduleFactory) EPackage.Registry.INSTANCE
					.getEFactory(MealSchedulePackage.eNS_URI);
			if (theMealScheduleFactory != null) {
				return theMealScheduleFactory;
			}
		} catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new MealScheduleFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MealScheduleFactoryImpl() {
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
		case MealSchedulePackage.MEAL_SCHEDULE:
			return createMealSchedule();
		case MealSchedulePackage.MEAL:
			return createMeal();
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
	public MealSchedule createMealSchedule() {
		MealScheduleImpl mealSchedule = new MealScheduleImpl();
		return mealSchedule;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Meal createMeal() {
		MealImpl meal = new MealImpl();
		return meal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MealSchedulePackage getMealSchedulePackage() {
		return (MealSchedulePackage) getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static MealSchedulePackage getPackage() {
		return MealSchedulePackage.eINSTANCE;
	}

} //MealScheduleFactoryImpl
