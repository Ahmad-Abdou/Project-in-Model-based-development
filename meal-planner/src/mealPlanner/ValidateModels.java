package mealPlanner;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EValidator;
import org.eclipse.emf.ecore.plugin.EcorePlugin;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.Diagnostician;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import candidateRecipes.CandidateRecipesPackage;
import mealSchedule.MealSchedulePackage;
import recipebook.RecipebookPackage;
import shoppingList.ShoppingListPackage;
import supermarket.SupermarketPackage;
import userPrefrences.UserPrefrencesPackage;
import yearPlan.YearPlanPackage;

// Run as: right-click -> Run As -> Java Application (working directory = the meal-planner project).
// Validates the model files with the OCL invariants, loading them the same way WeeklyPlan does.
public class ValidateModels {

    public static void main(String[] args) throws Exception {
        org.eclipse.ocl.pivot.model.OCLstdlib.install();
        org.eclipse.ocl.pivot.internal.delegate.OCLDelegateDomain.initialize(null);

        Path project = Path.of(args.length > 0 ? args[0] : ".").toAbsolutePath().normalize();
        URI base = URI.createFileURI(project.toString()).appendSegment("");
        EcorePlugin.getPlatformResourceMap().put("meal-planner", base);

        var resources = new ResourceSetImpl();
        resources.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());

        EPackage[] packages = {
            RecipebookPackage.eINSTANCE, UserPrefrencesPackage.eINSTANCE, CandidateRecipesPackage.eINSTANCE,
            MealSchedulePackage.eINSTANCE, SupermarketPackage.eINSTANCE, ShoppingListPackage.eINSTANCE,
            YearPlanPackage.eINSTANCE
        };
        String[] modelFiles = {
            "recipe-book/recipebook.ecore", "user-preferences/userPrefrences.ecore",
            "candidate-recipes/candidateRecipes.ecore", "meal-schedule/mealSchedule.ecore",
            "supermarket/supermarket.ecore", "shopping-list/shoppingList.ecore",
            "year-plan/yearPlan.ecore"
        };
        for (int i = 0; i < packages.length; i++) {
            resources.getPackageRegistry().put(packages[i].getNsURI(), packages[i]);
            resources.getPackageRegistry().put("platform:/resource/meal-planner/models/" + modelFiles[i], packages[i]);
        }

        var files = new ArrayList<>(List.of(
            "models/recipe-book/RecipeBook.xmi",
            "models/user-preferences/UserPrefrences.xmi",
            "models/meal-schedule/GeneratedMealSchedule.xmi",
            "models/supermarket/Supermarket.xmi",
            "models/candidate-recipes/CandidateRecipes.xmi",
            "models/shopping-list/GeneratedShoppingList.xmi"));
        // add the year plans and the files of every saved week
        for (String folder : List.of("models/year-plan", "models/weeks")) {
            if (Files.isDirectory(project.resolve(folder))) {
                try (var paths = Files.walk(project.resolve(folder))) {
                    paths.filter(path -> path.toString().endsWith(".xmi")).sorted()
                            .forEach(path -> files.add(project.relativize(path).toString()));
                }
            }
        }
        for (String file : files) {
            Resource resource = resources.getResource(
                    URI.createFileURI(project.resolve(file).toString()), true);
            EcoreUtil.resolveAll(resources);
            for (EObject root : resource.getContents()) {
                // without a generated validator the OCL rules never run, so OK would be misleading
                if (!EValidator.Registry.INSTANCE.containsKey(root.eClass().getEPackage())) {
                    System.out.println("== " + file + ": OCL NOT CHECKED, regenerate the model code from the genmodel");
                    continue;
                }
                Diagnostic diagnostic = Diagnostician.INSTANCE.validate(root);
                System.out.println("== " + file + ": "
                        + (diagnostic.getSeverity() == Diagnostic.OK ? "OK" : "PROBLEMS"));
                if (diagnostic.getSeverity() != Diagnostic.OK) {
                    print(diagnostic, "   ");
                }
            }
        }
    }

    private static void print(Diagnostic diagnostic, String indent) {
        for (Diagnostic child : diagnostic.getChildren()) {
            System.out.println(indent + child.getMessage());
            print(child, indent + "  ");
        }
    }
}
