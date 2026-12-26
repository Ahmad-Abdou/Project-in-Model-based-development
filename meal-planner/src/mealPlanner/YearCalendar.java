package mealPlanner;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.time.temporal.IsoFields;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.util.EcoreUtil;
import yearPlan.WeekPlan;
import yearPlan.YearPlan;
import yearPlan.YearPlanFactory;
import yearPlan.YearPlanPackage;

// The weeks of one ISO year. Week 1 of the first calendar keeps the files the project already had.
final class YearCalendar {
    private static final String FOLDER = "models/year-plan";
    private static final DateTimeFormatter DAY = DateTimeFormatter.ofPattern("d MMMM", Locale.ENGLISH);

    private final WeeklyPlan original;
    private final String tokenField;
    private final Resource resource;
    private final YearPlan plan;
    // week pages are created when they are first opened
    private final Map<Integer, UserChoices> pages = new TreeMap<>();

    // the first days of January can belong to the last week of the previous year
    static int currentYear() {
        return LocalDate.now().get(IsoFields.WEEK_BASED_YEAR);
    }

    YearCalendar(Path project, WeeklyPlan original, int year, String tokenField) throws IOException {
        this.original = original;
        this.tokenField = tokenField;
        String file = FOLDER + "/YearPlan-" + year + ".xmi";
        boolean created = !Files.exists(project.resolve(file));
        boolean first = created && savedYears(project).isEmpty();
        resource = original.loadOrCreate(file, () -> emptyYear(year));
        plan = (YearPlan) resource.getContents().getFirst();
        if (created) {
            // other new years are only written once one of their weeks is saved
            if (first) {
                link(week(original.schedule().getWeek()), original);
                save();
            }
        } else {
            boolean dropped = false;
            for (var week : plan.getWeeks()) {
                dropped |= dropMissingFiles(week);
            }
            if (dropped) {
                save();
            }
        }
    }

    static List<Integer> savedYears(Path project) throws IOException {
        var years = new ArrayList<Integer>();
        try (var files = Files.newDirectoryStream(project.resolve(FOLDER), "YearPlan-*.xmi")) {
            for (Path file : files) {
                String year = file.getFileName().toString().replaceAll("^YearPlan-|\\.xmi$", "");
                if (year.matches("[0-9]{4}")) {
                    years.add(Integer.parseInt(year));
                }
            }
        }
        years.sort(null);
        return years;
    }

    static String weekPath(int year, int week) {
        return "/" + year + "-week-" + week;
    }

    private static YearPlan emptyYear(int year) {
        var plan = YearPlanFactory.eINSTANCE.createYearPlan();
        plan.setYear(year);
        // 4 January is always in week 1
        long weeks = LocalDate.of(year, 1, 4).range(IsoFields.WEEK_OF_WEEK_BASED_YEAR).getMaximum();
        for (int number = 1; number <= weeks; number++) {
            var week = YearPlanFactory.eINSTANCE.createWeekPlan();
            week.setNumber(number);
            plan.getWeeks().add(week);
        }
        return plan;
    }

    // a week whose files were deleted becomes empty again
    private static boolean dropMissingFiles(WeekPlan week) {
        boolean dropped = false;
        for (var feature : List.of(YearPlanPackage.Literals.WEEK_PLAN__PREFERENCES,
                YearPlanPackage.Literals.WEEK_PLAN__SCHEDULE, YearPlanPackage.Literals.WEEK_PLAN__SHOPPING)) {
            var part = (EObject) week.eGet(feature, false);
            if (part != null && !Files.exists(Path.of(EcoreUtil.getURI(part).trimFragment().toFileString()))) {
                week.eUnset(feature);
                dropped = true;
            }
        }
        return dropped;
    }

    boolean hasWeek(int number) {
        return week(number) != null;
    }

    private WeekPlan week(int number) {
        return plan.getWeeks().stream().filter(week -> week.getNumber() == number).findFirst().orElse(null);
    }

    UserChoices page(int number) {
        return pages.computeIfAbsent(number, key -> {
            var week = week(key);
            var weekPlan = week.getPreferences() != null && week.getPreferences() == original.savedPreferences()
                    || week.getSchedule() != null && week.getSchedule() == original.savedSchedule()
                    ? original : new WeeklyPlan(original, WeeklyPlan.WeekFiles.of(plan.getYear(), key), key);
            return new UserChoices(weekPlan, plan.getYear(), dates(key), tokenField);
        });
    }

    // the pages of all weeks that have scheduled meals
    Map<Integer, UserChoices> planned() {
        var planned = new TreeMap<Integer, UserChoices>();
        for (var week : plan.getWeeks()) {
            if (mealCount(week) > 0) {
                planned.put(week.getNumber(), page(week.getNumber()));
            }
        }
        return planned;
    }

    // connect the year to the files that the week has saved
    void saved(int number) throws IOException {
        if (link(week(number), page(number).plan())) {
            save();
        }
    }

    private static boolean link(WeekPlan week, WeeklyPlan files) throws IOException {
        var before = parts(week);
        week.setPreferences(files.savedPreferences());
        week.setSchedule(files.savedSchedule());
        week.setShopping(files.savedShopping());
        return !before.equals(parts(week));
    }

    // which files the week refers to
    private static List<Boolean> parts(WeekPlan week) {
        return java.util.stream.Stream.of(week.getPreferences(), week.getSchedule(), week.getShopping())
                .map(Objects::nonNull).toList();
    }

    private void save() throws IOException {
        original.writeModel(resource, plan);
    }

    private static int mealCount(WeekPlan week) {
        return week.getSchedule() == null ? 0 : week.getSchedule().getMeals().size();
    }

    private LocalDate monday(int number) {
        return LocalDate.of(plan.getYear(), 1, 4).with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
                .plusWeeks(number - 1);
    }

    private String dates(int number) {
        var monday = monday(number);
        return DAY.format(monday) + " to " + DAY.format(monday.plusDays(6)) + " " + monday.plusDays(6).getYear();
    }

    String html() throws IOException {
        var today = LocalDate.now();
        var problems = new TreeMap<Integer, String>();
        planned().forEach((number, page) -> problems.put(number, page.problems()));
        var months = new StringBuilder();
        for (var month : Month.values()) {
            months.append(month(month, today, problems));
        }
        int year = plan.getYear();
        String thisWeek = weekPath(today.get(IsoFields.WEEK_BASED_YEAR), today.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR));
        return GenerateHtml.render("YearPlanToHTML", "renderCalendar", "calendar.html",
                Map.of("plan", plan, "planned", Integer.toString(problems.size()), "previousYear", Integer.toString(year - 1),
                        "nextYear", Integer.toString(year + 1), "thisWeek", thisWeek, "months", months.toString()));
    }

    // one row per week; a week that spans two months appears in both
    private String month(Month month, LocalDate today, Map<Integer, String> problems) {
        var rows = new StringBuilder();
        var first = LocalDate.of(plan.getYear(), month, 1);
        for (var monday = first.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
                monday.isBefore(first.plusMonths(1)); monday = monday.plusWeeks(1)) {
            int number = monday.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR);
            boolean open = monday.get(IsoFields.WEEK_BASED_YEAR) == plan.getYear();
            if (open) {
                var week = week(number);
                int meals = mealCount(week);
                String label = meals > 0 ? meals + (meals == 1 ? " meal planned" : " meals planned") : "not planned";
                String problem = problems.getOrDefault(number, "");
                rows.append("<a class=\"week%s\" href=\"%s\" aria-label=\"Week %d, %s, %s%s\"%s>"
                        .formatted(!problem.isEmpty() ? " problem" : meals > 0 ? " planned" : "",
                                weekPath(plan.getYear(), number), number, dates(number), label,
                                problem.isEmpty() ? "" : ". " + problem,
                                problem.isEmpty() ? "" : " title=\"" + problem + "\""));
            } else {
                rows.append("<div class=\"week other-year\">");
            }
            rows.append("<span class=\"number\">").append(number).append("</span>");
            for (int i = 0; i < 7; i++) {
                var day = monday.plusDays(i);
                rows.append("<span").append(day.equals(today) && day.getMonth() == month ? " class=\"today\""
                        : day.getMonth() != month ? " class=\"outside\"" : "")
                        .append(">").append(day.getDayOfMonth()).append("</span>");
            }
            rows.append(open ? "</a>\n" : "</div>\n");
        }
        return """
                <section class="month"><h2>%s</h2>
                <div class="week head" aria-hidden="true"><span class="number">Wk</span><span>Mo</span><span>Tu</span><span>We</span><span>Th</span><span>Fr</span><span>Sa</span><span>Su</span></div>
                %s</section>
                """.formatted(month.getDisplayName(TextStyle.FULL, Locale.ENGLISH), rows);
    }
}
