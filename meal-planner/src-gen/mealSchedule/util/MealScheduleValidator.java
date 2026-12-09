package mealSchedule.util;

import java.util.Map;

import mealSchedule.Meal;
import mealSchedule.MealSchedule;
import mealSchedule.MealSchedulePackage;

import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.util.EObjectValidator;

public class MealScheduleValidator extends EObjectValidator {
	public static final MealScheduleValidator INSTANCE = new MealScheduleValidator();

	@Override
	protected EPackage getEPackage() {
		return MealSchedulePackage.eINSTANCE;
	}

	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		switch (classifierID) {
		case MealSchedulePackage.MEAL_SCHEDULE:
			MealSchedule schedule = (MealSchedule) value;
			boolean valid = validate_EveryDefaultConstraint(schedule, diagnostics, context);
			if (!valid && diagnostics == null) {
				return false;
			}
			EClass type = MealSchedulePackage.Literals.MEAL_SCHEDULE;
			String delegate = "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot";
			String rule = "uniqueMealSlots";
			String expression = type.getEAnnotation(delegate).getDetails().get(rule);
			return validate(type, schedule, diagnostics, context, delegate, rule, expression,
					Diagnostic.ERROR, "mealSchedule", 0) && valid;
		case MealSchedulePackage.MEAL:
			return validate_EveryDefaultConstraint((Meal) value, diagnostics, context);
		default:
			return true;
		}
	}
}
