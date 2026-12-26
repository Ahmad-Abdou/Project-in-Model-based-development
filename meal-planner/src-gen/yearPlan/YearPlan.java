/**
 */
package yearPlan;

import java.util.Map;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * A representation of the model object '<em><b>Year Plan</b></em>'.
 * @see yearPlan.YearPlanPackage#getYearPlan()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='UniqueWeekNumbers'"
 * @generated
 */
public interface YearPlan extends EObject {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #setYear(int)
	 * @model required="true"
	 * @generated
	 */
	int getYear();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	void setYear(int value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model containment="true"
	 * @generated
	 */
	EList<WeekPlan> getWeeks();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.year >= 1'"
	 * @generated
	 */
	boolean PositiveYear(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.weeks-&gt;isUnique(number)'"
	 * @generated
	 */
	boolean UniqueWeekNumbers(DiagnosticChain diagnostics, Map<Object, Object> context);

} // YearPlan
