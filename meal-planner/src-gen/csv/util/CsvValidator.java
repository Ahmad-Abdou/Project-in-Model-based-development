/**
 */
package csv.util;

import csv.*;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see csv.CsvPackage
 * @generated
 */
public class CsvValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final CsvValidator INSTANCE = new CsvValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "csv";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Has Rows' of 'File'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int CSV_FILE__HAS_ROWS = 1;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Six Cells' of 'Row'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int ROW__SIX_CELLS = 2;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 2;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CsvValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
	  return CsvPackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics, Map<Object, Object> context) {
		switch (classifierID) {
			case CsvPackage.CSV_FILE:
				return validateCsvFile((CsvFile)value, diagnostics, context);
			case CsvPackage.ROW:
				return validateRow((Row)value, diagnostics, context);
			case CsvPackage.CELL:
				return validateCell((Cell)value, diagnostics, context);
			default:
				return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCsvFile(CsvFile csvFile, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(csvFile, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(csvFile, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(csvFile, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(csvFile, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(csvFile, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(csvFile, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(csvFile, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(csvFile, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(csvFile, diagnostics, context);
		if (result || diagnostics != null) result &= validateCsvFile_HasRows(csvFile, diagnostics, context);
		return result;
	}

	/**
	 * Validates the HasRows constraint of '<em>File</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCsvFile_HasRows(CsvFile csvFile, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return csvFile.HasRows(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRow(Row row, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(row, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(row, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(row, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(row, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(row, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(row, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(row, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(row, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(row, diagnostics, context);
		if (result || diagnostics != null) result &= validateRow_SixCells(row, diagnostics, context);
		return result;
	}

	/**
	 * Validates the SixCells constraint of '<em>Row</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateRow_SixCells(Row row, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return row.SixCells(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateCell(Cell cell, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(cell, diagnostics, context);
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //CsvValidator
