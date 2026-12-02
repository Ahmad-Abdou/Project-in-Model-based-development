/**
 */
package recipebook;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Suitability</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see recipebook.RecipebookPackage#getSuitability()
 * @model
 * @generated
 */
public enum Suitability implements Enumerator {
	/**
	 * The '<em><b>APPROPRIATE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #APPROPRIATE_VALUE
	 * @generated
	 * @ordered
	 */
	APPROPRIATE(0, "APPROPRIATE", "APPROPRIATE"),

	/**
	 * The '<em><b>SO SO</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SO_SO_VALUE
	 * @generated
	 * @ordered
	 */
	SO_SO(1, "SO_SO", "SO_SO"),

	/**
	 * The '<em><b>INAPPROPRIATE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #INAPPROPRIATE_VALUE
	 * @generated
	 * @ordered
	 */
	INAPPROPRIATE(2, "INAPPROPRIATE", "INAPPROPRIATE");

	/**
	 * The '<em><b>APPROPRIATE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #APPROPRIATE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int APPROPRIATE_VALUE = 0;

	/**
	 * The '<em><b>SO SO</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SO_SO
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int SO_SO_VALUE = 1;

	/**
	 * The '<em><b>INAPPROPRIATE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #INAPPROPRIATE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int INAPPROPRIATE_VALUE = 2;

	/**
	 * An array of all the '<em><b>Suitability</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final Suitability[] VALUES_ARRAY = new Suitability[] { APPROPRIATE, SO_SO, INAPPROPRIATE, };

	/**
	 * A public read-only list of all the '<em><b>Suitability</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<Suitability> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Suitability</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static Suitability get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			Suitability result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Suitability</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static Suitability getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			Suitability result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Suitability</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static Suitability get(int value) {
		switch (value) {
		case APPROPRIATE_VALUE:
			return APPROPRIATE;
		case SO_SO_VALUE:
			return SO_SO;
		case INAPPROPRIATE_VALUE:
			return INAPPROPRIATE;
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final int value;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String name;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String literal;

	/**
	 * Only this class can construct instances.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private Suitability(int value, String name, String literal) {
		this.value = value;
		this.name = name;
		this.literal = literal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getValue() {
		return value;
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
	public String getLiteral() {
		return literal;
	}

	/**
	 * Returns the literal value of the enumerator, which is its string representation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		return literal;
	}

} //Suitability
