package mealPlanner;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import csv.Cell;
import csv.CsvFactory;
import csv.CsvFile;
import csv.CsvPackage;
import csv.Row;

// T2M: supermarket.csv (text) -> ImportedCsv.xmi (model of csv.ecore)
public class CsvToModel {

    // T2M step: text lines -> CsvFile model (used by main AND by the website Import button)
    static CsvFile parse(List<String> lines) {
        // 1. The factory creates objects of our metamodel
        CsvFactory factory = CsvFactory.eINSTANCE;
        CsvFile csvFile = factory.createCsvFile();

        // 2. Read the text: every line -> Row, every value -> Cell
        for (String line : lines) {
            if (line.isBlank()) continue;
            Row row = factory.createRow();
            for (String text : line.trim().split(",", -1)) {
                Cell cell = factory.createCell();
                cell.setValue(text.trim());
                row.getCells().add(cell);
            }
            csvFile.getRows().add(row);
        }
        return csvFile;
    }

    public static void main(String[] args) throws Exception {
        CsvFile csvFile = parse(Files.readAllLines(Paths.get("generated/supermarket.csv")));

        // 3. Write the link to csv.ecore in the file (QVTo needs it)
        CsvPackage.eINSTANCE.eResource().setURI(
            URI.createFileURI(new File("models/csv.ecore").getAbsolutePath()));

        // 4. Save the model as .xmi
        ResourceSet rs = new ResourceSetImpl();
        rs.getResourceFactoryRegistry().getExtensionToFactoryMap()
          .put("xmi", new XMIResourceFactoryImpl());
        Resource out = rs.createResource(
            URI.createFileURI(new File("models/ImportedCsv.xmi").getAbsolutePath()));
        out.getContents().add(csvFile);
        out.save(Map.of(XMLResource.OPTION_SCHEMA_LOCATION, Boolean.TRUE));

        System.out.println("Done: " + csvFile.getRows().size() + " rows");
    }
}