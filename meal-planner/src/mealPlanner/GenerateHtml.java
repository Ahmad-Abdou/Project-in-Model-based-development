package mealPlanner;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import mealSchedule.MealSchedulePackage;
import recipebook.RecipebookPackage;
import shoppingList.ShoppingListPackage;
import supermarket.SupermarketPackage;
import userPrefrences.UserPrefrencesPackage;
import yearPlan.YearPlanPackage;
import org.eclipse.acceleo.Module;
import org.eclipse.acceleo.Template;
import org.eclipse.acceleo.aql.AcceleoUtil;
import org.eclipse.acceleo.aql.evaluation.AcceleoEvaluator;
import org.eclipse.acceleo.aql.evaluation.strategy.DefaultGenerationStrategy;
import org.eclipse.acceleo.aql.evaluation.strategy.DefaultWriterFactory;
import org.eclipse.acceleo.aql.parser.AcceleoParser;
import org.eclipse.acceleo.aql.parser.ModuleLoader;
import org.eclipse.acceleo.query.runtime.impl.namespace.ClassLoaderQualifiedNameResolver;
import org.eclipse.acceleo.query.runtime.impl.namespace.JavaLoader;
import org.eclipse.emf.common.util.BasicMonitor;
import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.plugin.EcorePlugin;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

public final class GenerateHtml {
    // generate files from a saved xmi model
    public static void main(String[] args) throws Exception {
        Path project = Path.of("").toAbsolutePath();
        Path folder = Files.createDirectories(project.resolve("generated"));
        generate(args[0], project.resolve(args[1]), null, Map.of(), folder);
        System.out.println("Generated HTML in " + folder);
    }

    static String render(String module, String template, String filename, Map<String, Object> parameters)
            throws IOException {
        // keep live html with session tokens in a temporary folder
        Path folder = Files.createTempDirectory("meal-planner-html-");
        try {
            generate(module, null, template, parameters, folder);
            return Files.readString(folder.resolve(filename));
        } finally {
            try (var files = Files.newDirectoryStream(folder)) {
                for (Path file : files) {
                    Files.delete(file);
                }
            }
            Files.delete(folder);
        }
    }

 // M2T for the website Export button: Supermarket.xmi -> supermarket.csv
    static String exportCsv(Path supermarketXmi) throws IOException {
        Path folder = Files.createDirectories(Path.of("generated").toAbsolutePath());
        generate("SupermarketToCSV", supermarketXmi, null, Map.of(), folder);
        return Files.readString(folder.resolve("supermarket.csv"));
    }

    
    static String renderToGenerated(String module, String template, String filename, Map<String, Object> parameters)
            throws IOException {
        Path folder = Files.createDirectories(Path.of("generated").toAbsolutePath());
        generate(module, null, template, parameters, folder);
        return Files.readString(folder.resolve(filename));
    }

    // run the named live template or the module entry points
    private static void generate(String moduleName, Path input, String templateName,
            Map<String, Object> parameters, Path folder) {
        Path project = Path.of("").toAbsolutePath();
        URI projectUri = URI.createFileURI(project.toString()).appendSegment("");
        EcorePlugin.getPlatformResourceMap().put("meal-planner", projectUri);
        var resources = new ResourceSetImpl();
        resources.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
        var packages = new org.eclipse.emf.ecore.EPackage[] {
            RecipebookPackage.eINSTANCE, MealSchedulePackage.eINSTANCE, ShoppingListPackage.eINSTANCE,
            SupermarketPackage.eINSTANCE, UserPrefrencesPackage.eINSTANCE, YearPlanPackage.eINSTANCE
        };
        for (var modelPackage : packages) {
            resources.getPackageRegistry().put(modelPackage.getNsURI(), modelPackage);
        }

        var resolver = new ClassLoaderQualifiedNameResolver(
                GenerateHtml.class.getClassLoader(), resources.getPackageRegistry(), AcceleoParser.QUALIFIER_SEPARATOR);
        var environment = AcceleoUtil.newAcceleoQueryEnvironment(Map.of(), resolver, resources, false);
        for (var modelPackage : packages) {
            environment.registerEPackage(modelPackage);
        }

        var evaluator = new AcceleoEvaluator(environment.getLookupEngine(), "\n");
        resolver.addLoader(new ModuleLoader(new AcceleoParser(), evaluator));
        resolver.addLoader(new JavaLoader(AcceleoParser.QUALIFIER_SEPARATOR, false));
        var module = (Module) resolver.resolve(moduleName);
        URI output = URI.createFileURI(folder.toString()).appendSegment("");
        var strategy = new DefaultGenerationStrategy(resources.getURIConverter(), new DefaultWriterFactory());
        URI log = URI.createURI(moduleName + ".log").resolve(output);
        if (templateName == null) {
            var model = resources.getResource(URI.createFileURI(input.toString()), true);
            EcoreUtil.resolveAll(resources);
            AcceleoUtil.generate(evaluator, environment, module, model, strategy, output, log, new BasicMonitor());
        } else {
            var template = module.getModuleElements().stream()
                    .filter(Template.class::isInstance)
                    .map(Template.class::cast)
                    .filter(candidate -> templateName.equals(candidate.getName()))
                    .findFirst().orElseThrow(() -> new IllegalArgumentException("Unknown Acceleo template: " + templateName));
            AcceleoUtil.generate(template, parameters, evaluator, environment, strategy, output, log, new BasicMonitor());
        }
        Diagnostic diagnostic = evaluator.getGenerationResult().getDiagnostic();
        if (diagnostic.getSeverity() != Diagnostic.OK) {
            throw new IllegalStateException(diagnostic.toString(), diagnostic.getException());
        }
    }
}
