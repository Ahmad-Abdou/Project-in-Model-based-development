package mealPlanner;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.util.Diagnostician;

// Runs the OCL invariants of a model and rejects it when one is broken.
final class OclCheck {
    private static final Pattern CONSTRAINT = Pattern.compile("'(\\w+)::(\\w+)'");

    // the web app already shows the message of an IllegalArgumentException to the user
    static final class Violation extends IllegalArgumentException {
        private static final long serialVersionUID = 1L;

        Violation(List<String> problems) {
            super("OCL check failed: " + String.join("; ", problems));
        }
    }

    private OclCheck() {}

    static void check(EObject root) {
        var problems = new ArrayList<String>();
        collect(Diagnostician.INSTANCE.validate(root), problems);
        if (!problems.isEmpty()) {
            throw new Violation(problems);
        }
    }

    // the generated OCL code reports a broken invariant as WARNING, not as ERROR
    private static void collect(Diagnostic diagnostic, List<String> problems) {
        if (diagnostic.getSeverity() < Diagnostic.WARNING) {
            return;
        }
        if (diagnostic.getChildren().isEmpty()) {
            problems.add(describe(diagnostic));
        }
        for (Diagnostic child : diagnostic.getChildren()) {
            collect(child, problems);
        }
    }

    private static String describe(Diagnostic diagnostic) {
        var matcher = CONSTRAINT.matcher(diagnostic.getMessage());
        if (!matcher.find()) {
            return diagnostic.getMessage();
        }
        String rule = matcher.group(2) + " is broken for " + matcher.group(1);
        if (!diagnostic.getData().isEmpty() && diagnostic.getData().get(0) instanceof EObject object) {
            var name = object.eClass().getEStructuralFeature("name");
            if (name != null && object.eGet(name) != null) {
                rule += " \"" + object.eGet(name) + "\"";
            }
        }
        return rule;
    }
}
