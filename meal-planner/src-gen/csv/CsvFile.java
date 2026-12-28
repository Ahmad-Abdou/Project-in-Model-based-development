/**
 */
package csv;

import java.util.Map;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>File</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link csv.CsvFile#getRows <em>Rows</em>}</li>
 * </ul>
 *
 * @see csv.CsvPackage#getCsvFile()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='HasRows'"
 * @generated
 */
public interface CsvFile extends EObject {
	/**
	 * Returns the value of the '<em><b>Rows</b></em>' containment reference list.
	 * The list contents are of type {@link csv.Row}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Rows</em>' containment reference list.
	 * @see csv.CsvPackage#getCsvFile_Rows()
	 * @model containment="true"
	 * @generated
	 */
	EList<Row> getRows();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.rows-&gt;notEmpty()'"
	 * @generated
	 */
	boolean HasRows(DiagnosticChain diagnostics, Map<Object, Object> context);

} // CsvFile
