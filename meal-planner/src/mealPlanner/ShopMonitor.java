package mealPlanner;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public final class ShopMonitor {
    private final JFrame window = new JFrame("Meal Planner: Weekly plan");
    private final JLabel summary = new JLabel();
    private final JLabel notice = new JLabel("Watching Supermarket.xmi");
    private final DefaultTableModel rows = new DefaultTableModel(
            new String[] {"Day", "Meal", "Recipe", "Availability"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final WeeklyPlan plan;
    private byte[] lastStore;
    private WeeklyPlan.Assessment previous;

    private ShopMonitor(Path project) throws IOException {
        plan = new WeeklyPlan(project, () -> SwingUtilities.invokeLater(this::refresh));
        lastStore = Files.readAllBytes(plan.storePath());
        var table = new JTable(rows);
        table.setRowHeight(27);
        table.getColumnModel().getColumn(2).setPreferredWidth(180);
        table.getColumnModel().getColumn(3).setPreferredWidth(250);
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable source, Object value,
                    boolean selected, boolean focus, int row, int column) {
                Component cell = super.getTableCellRendererComponent(source, value, selected, focus, row, column);
                if (!selected) {
                    boolean unavailable = !"Available".equals(rows.getValueAt(row, 3));
                    cell.setBackground(unavailable ? new Color(235, 232, 229) : source.getBackground());
                    cell.setForeground(unavailable ? (column == 3 ? new Color(139, 43, 41) : Color.DARK_GRAY)
                            : source.getForeground());
                }
                return cell;
            }
        });

        var replan = new JButton("Replan");
        replan.addActionListener(event -> replan());
        var top = new JPanel(new BorderLayout(12, 8));
        top.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        top.add(summary, BorderLayout.CENTER);
        top.add(replan, BorderLayout.EAST);
        notice.setBorder(BorderFactory.createEmptyBorder(9, 12, 9, 12));
        window.add(top, BorderLayout.NORTH);
        window.add(new JScrollPane(table), BorderLayout.CENTER);
        window.add(notice, BorderLayout.SOUTH);
        window.setPreferredSize(new Dimension(860, 550));
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.pack();
        window.setLocationByPlatform(true);
        refresh();
        window.setVisible(true);
        new Timer(1000, event -> pollStore()).start();
    }

    // reload the store when the file changes on disk
    private boolean pollStore() {
        try {
            byte[] current = Files.readAllBytes(plan.storePath());
            if (!Arrays.equals(current, lastStore)) {
                plan.reloadStore(current);
                lastStore = current;
                notice.setText("Supermarket updated. Rechecking your plan…");
            }
            return true;
        } catch (Exception exception) {
            notice.setText("Waiting for a valid Supermarket.xmi save: " + exception.getMessage());
            return false;
        }
    }

    // update the cost and availability shown in the window
    private void refresh() {
        try {
            var assessment = plan.refresh();
            var text = new StringBuilder(assessment.complete() ? "Weekly total: " : "Priced items: ");
            text.append(money(assessment.pricedTotal()));
            if (assessment.budget() > 0) {
                text.append(" | Budget: ").append(money(assessment.budget()));
            }
            if (assessment.overBudget()) {
                text.append(" | Over by ").append(money(assessment.pricedTotal() - assessment.budget()));
            }
            if (!assessment.complete()) {
                text.append(" | Incomplete total");
            }
            summary.setText(text.toString());
            long missing = assessment.meals().stream().filter(meal -> meal.meal().getRecipe() == null || !meal.missing().isEmpty()).count();
            if (missing > 0) {
                notice.setText(missing + " meal slots unavailable. Review the availability column or click Replan.");
            } else if (assessment.overBudget()) {
                notice.setText("This plan exceeds your weekly budget. Click Replan to look for an affordable schedule.");
            } else if (previous != null && assessment.pricedTotal() > previous.pricedTotal()) {
                notice.setText("Weekly prices increased. The current plan still fits the configured budget.");
            } else {
                notice.setText("Watching Supermarket.xmi");
            }
            previous = assessment;
            rows.setRowCount(0);
            for (var entry : assessment.meals()) {
                var meal = entry.meal();
                var recipe = meal.getRecipe();
                String availability = "No suitable recipe";
                if (recipe != null) {
                    availability = entry.missing().isEmpty() ? "Available" : "Missing: " + String.join(", ", entry.missing());
                }
                rows.addRow(new Object[] {meal.getDay(), meal.getMealType(),
                        recipe == null ? "—" : recipe.getName(), availability});
            }
        } catch (Exception exception) {
            notice.setText("Could not check weekly plan: " + exception.getMessage());
        }
    }

    // ask before trying recipes with the lowest suitability
    private void replan() {
        if (!pollStore()) {
            return;
        }
        try {
            var result = plan.replan(List.of());
            if (!result.unsuitableMealTypes().isEmpty()) {
                String meals = String.join(", ", result.unsuitableMealTypes());
                Object[] choices = {"Give it a try", "Keep current plan"};
                int choice = JOptionPane.showOptionDialog(window,
                        "No suitable recipes match your preferences for: " + meals
                                + ".\nTry recipes rated 0 for those meal times?",
                        "No suitable recipes", JOptionPane.DEFAULT_OPTION, JOptionPane.WARNING_MESSAGE,
                        null, choices, choices[1]);
                if (choice != 0) {
                    notice.setText("No suitable recipe for " + meals + ". The current schedule was kept.");
                    return;
                }
                if (!pollStore()) {
                    return;
                }
                result = plan.replan(result.unsuitableMealTypes());
            }
            refresh();
            if (result.saved()) {
                notice.setText("Saved a new meal schedule and shopping list.");
            } else if (result.noCandidates() || !result.unsuitableMealTypes().isEmpty()) {
                notice.setText("No recipes match the current preferences and availability. The current schedule was kept.");
            } else {
                notice.setText("No available plan within budget found. The current schedule was kept.");
            }
        } catch (Exception exception) {
            notice.setText("Could not replan: " + exception.getMessage());
        }
    }

    private static String money(double value) {
        return String.format(Locale.ROOT, "%.2f kr", value);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new ShopMonitor(Path.of("").toAbsolutePath());
            } catch (Exception exception) {
                exception.printStackTrace();
                JOptionPane.showMessageDialog(null, exception.getMessage(), "Could not open weekly plan",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
