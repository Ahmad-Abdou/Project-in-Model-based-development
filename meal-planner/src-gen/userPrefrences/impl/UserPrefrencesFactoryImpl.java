/**
 */
package userPrefrences.impl;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

import userPrefrences.*;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class UserPrefrencesFactoryImpl extends EFactoryImpl implements UserPrefrencesFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static UserPrefrencesFactory init() {
		try {
			UserPrefrencesFactory theUserPrefrencesFactory = (UserPrefrencesFactory) EPackage.Registry.INSTANCE
					.getEFactory(UserPrefrencesPackage.eNS_URI);
			if (theUserPrefrencesFactory != null) {
				return theUserPrefrencesFactory;
			}
		} catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new UserPrefrencesFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public UserPrefrencesFactoryImpl() {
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
		case UserPrefrencesPackage.USER_PREFRENCES:
			return createUserPrefrences();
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
	public UserPrefrences createUserPrefrences() {
		UserPrefrencesImpl userPrefrences = new UserPrefrencesImpl();
		return userPrefrences;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public UserPrefrencesPackage getUserPrefrencesPackage() {
		return (UserPrefrencesPackage) getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static UserPrefrencesPackage getPackage() {
		return UserPrefrencesPackage.eINSTANCE;
	}

} //UserPrefrencesFactoryImpl
