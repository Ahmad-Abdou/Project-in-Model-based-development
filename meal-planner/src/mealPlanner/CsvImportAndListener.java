package mealPlanner;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.ecore.util.EContentAdapter;
import org.eclipse.m2m.qvt.oml.BasicModelExtent;
import org.eclipse.m2m.qvt.oml.ExecutionContextImpl;

import csv.CsvFile;
import supermarket.Product;
import supermarket.Supermarket;
import supermarket.SupermarketPackage;

// My CSV import in one file: T2M, OCL, M2M, merge, watched by my own listener
final class CsvImportAndListener {

    // what my listener saw in the last import
    private static String report = "";

    static void run(WeeklyPlan plan, String text) {
        report = "";

        // 1. T2M: CSV text to CSV model
        CsvFile csvModel = CsvToModel.parse(text.lines().toList());

        // 2. OCL 1: rules of csv.ecore
        OclCheck.check(csvModel);

        // 3. M2M: CSV model + RecipeBook to Supermarket model
        var output = plan.execute("CsvToSupermarket", new ExecutionContextImpl(),
                new BasicModelExtent(Collections.singletonList(csvModel)),
                new BasicModelExtent(plan.recipeBook().eResource().getContents()));
        Supermarket imported = (Supermarket) output.getContents().getFirst();

        // 4. Listener ON
        Supermarket store = plan.store();
        CsvListener listener = new CsvListener();
        store.eAdapters().add(listener);
        try {
            // 5. Merge
            merge(imported, store);
        } finally {
            // 6. Listener OFF
            store.eAdapters().remove(listener);
        }

        // 7. Report
        String summary = count("new product", listener.newProducts)
                + count("price changed", listener.prices)
                + count("stock changed", listener.stock)
                + count("new aisle", listener.aisles);
        report = summary.isEmpty() ? " CSV import: nothing changed." : " CSV import:" + summary;
    }

    // how many, and the first 3 names
    private static String count(String what, List<String> names) {
        if (names.isEmpty()) {
            return "";
        }
        String first = String.join(", ", names.subList(0, Math.min(3, names.size())));
        return " " + names.size() + " x " + what + " (" + first + (names.size() > 3 ? " ..." : "") + ").";
    }

    // the server takes the report once and shows it on the page
    static String takeReport() {
        String text = report;
        report = "";
        return text;
    }

    // same name and size: new price and stock, otherwise add the product
    private static void merge(Supermarket imported, Supermarket store) {
        for (Product product : List.copyOf(imported.getProducts())) {
            Product same = null;
            for (Product p : store.getProducts()) {
                if (p.getName().equalsIgnoreCase(product.getName())
                        && p.getPackageQuantity() == product.getPackageQuantity()) {
                    same = p;
                }
            }
            if (same != null) {
                same.setPrice(product.getPrice());
                same.setAvailable(product.isAvailable());
            } else {
                store.getProducts().add(product);
            }
        }
        for (String aisle : imported.getAisles()) {
            if (!store.getAisles().contains(aisle)) {
                store.getAisles().add(aisle);
            }
        }
    }

    // My listener: EMF calls notifyChanged for every change in the Supermarket
    private static final class CsvListener extends EContentAdapter {
        final List<String> newProducts = new ArrayList<>();
        final List<String> prices = new ArrayList<>();
        final List<String> stock = new ArrayList<>();
        final List<String> aisles = new ArrayList<>();

        @Override
        public void notifyChanged(Notification n) {
            super.notifyChanged(n);
            if (n.isTouch()) {
                return; // same value as before, so no real change
            }
            Object feature = n.getFeature();
            if (feature == SupermarketPackage.Literals.PRODUCT__PRICE) {
                Product p = (Product) n.getNotifier();
                prices.add(p.getName() + " " + n.getOldValue() + " -> " + n.getNewValue());
            } else if (feature == SupermarketPackage.Literals.PRODUCT__AVAILABLE) {
                Product p = (Product) n.getNotifier();
                stock.add(p.getName() + (p.isAvailable() ? " in stock" : " out of stock"));
            } else if (feature == SupermarketPackage.Literals.SUPERMARKET__PRODUCTS
                    && n.getEventType() == Notification.ADD) {
                newProducts.add(((Product) n.getNewValue()).getName());
            } else if (feature == SupermarketPackage.Literals.SUPERMARKET__AISLES
                    && n.getEventType() == Notification.ADD) {
                aisles.add((String) n.getNewValue());
            }
        }
    }
}