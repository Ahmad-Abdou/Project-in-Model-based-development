package mealPlanner;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import mealSchedule.MealSchedulePackage;
import recipebook.RecipebookPackage;
import shoppingList.ShoppingListPackage;
import supermarket.SupermarketPackage;
import org.eclipse.acceleo.Module;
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
    public static void main(String[] args) throws Exception {
        Path project = Path.of("").toAbsolutePath();
        URI projectUri = URI.createFileURI(project.toString()).appendSegment("");
        EcorePlugin.getPlatformResourceMap().put("meal-planner", projectUri);
        var resources = new ResourceSetImpl();
        resources.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
        var packages = new org.eclipse.emf.ecore.EPackage[] {
            RecipebookPackage.eINSTANCE, MealSchedulePackage.eINSTANCE, ShoppingListPackage.eINSTANCE,
            SupermarketPackage.eINSTANCE
        };
        for (var modelPackage : packages) {
            resources.getPackageRegistry().put(modelPackage.getNsURI(), modelPackage);
        }

        Path input = project.resolve(args[1]);
        var model = resources.getResource(URI.createFileURI(input.toString()), true);
        EcoreUtil.resolveAll(resources);
        var resolver = new ClassLoaderQualifiedNameResolver(
                GenerateHtml.class.getClassLoader(), resources.getPackageRegistry(), AcceleoParser.QUALIFIER_SEPARATOR);
        var environment = AcceleoUtil.newAcceleoQueryEnvironment(Map.of(), resolver, resources, false);
        for (var modelPackage : packages) {
            environment.registerEPackage(modelPackage);
        }

        var evaluator = new AcceleoEvaluator(environment.getLookupEngine(), "\n");
        resolver.addLoader(new ModuleLoader(new AcceleoParser(), evaluator));
        resolver.addLoader(new JavaLoader(AcceleoParser.QUALIFIER_SEPARATOR, false));
        var module = (Module) resolver.resolve(args[0]);
        Path folder = Files.createDirectories(project.resolve("generated"));
        URI output = URI.createFileURI(folder.toString()).appendSegment("");
        var strategy = new DefaultGenerationStrategy(resources.getURIConverter(), new DefaultWriterFactory());
        AcceleoUtil.generate(evaluator, environment, module, model, strategy, output,
                URI.createURI(args[0] + ".log").resolve(output), new BasicMonitor());
        Diagnostic diagnostic = evaluator.getGenerationResult().getDiagnostic();
        if (diagnostic.getSeverity() != Diagnostic.OK) {
            throw new IllegalStateException(diagnostic.toString(), diagnostic.getException());
        }
        System.out.println("Generated HTML in " + folder);
    }
}
