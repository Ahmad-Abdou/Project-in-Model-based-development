/**
 */
package yearPlan;

import java.util.Map;
import mealSchedule.MealSchedule;
import shoppingList.ShoppingList;
import userPrefrences.UserPrefrences;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * A representation of the model object '<em><b>Week Plan</b></em>'.
 * @see yearPlan.YearPlanPackage#getWeekPlan()
 * @model
 * @generated
 */
public interface WeekPlan extends EObject {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model required="true"
	 * @generated
	 */
	int getNumber();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	void setNumber(int value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model
	 * @generated
	 */
	UserPrefrences getPreferences();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	void setPreferences(UserPrefrences value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model
	 * @generated
	 */
	MealSchedule getSchedule();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	void setSchedule(MealSchedule value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model
	 * @generated
	 */
	ShoppingList getShopping();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	void setShopping(ShoppingList value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.number >= 1 and self.number &lt;= 53'"
	 * @generated
	 */
	boolean ValidWeekNumber(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.schedule = null or self.schedule.week = self.number'"
	 * @generated
	 */
	boolean ScheduleMatchesWeek(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.shopping = null or self.shopping.week = self.number'"
	 * @generated
	 */
	boolean ShoppingMatchesWeek(DiagnosticChain diagnostics, Map<Object, Object> context);

} // WeekPlan
