package ui.views.dashboard;

import dao.others.DashboardDAO;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.JPanel;
import org.knowm.xchart.XChartPanel;
import org.knowm.xchart.XYChart;
import org.knowm.xchart.XYChartBuilder;
import org.knowm.xchart.XYSeries;
import org.knowm.xchart.style.markers.SeriesMarkers;
import utility.theme.colors.ChartsColor;

public class OfficerEmploymentChartPanel extends JPanel {

    public OfficerEmploymentChartPanel() {
        setLayout(new BorderLayout());

        // Get monthly officer join trends (all stations combined)
        Map<String, Integer> monthlyJoins = DashboardDAO.getMonthlyOfficerJoins();

        if (monthlyJoins.isEmpty()) {
            System.out.println("No data available for officer joins.");
            return;
        }

        // Prepare last 6 months (even if empty)
        List<String> lastSixMonths = getLastSixMonths();
        List<Integer> xData = new ArrayList<>();
        List<Integer> yData = new ArrayList<>();

        for (int i = 0; i < lastSixMonths.size(); i++) {
            String month = lastSixMonths.get(i);
            int count = monthlyJoins.getOrDefault(month, 0); // fill 0 if missing
            xData.add(i); // x axis index
            yData.add(count); // y axis count
        }

        if (xData.isEmpty() || yData.isEmpty()) {
            System.out.println("X or Y data is empty.");
            return;
        }

        // Build chart
        XYChart chart = new XYChartBuilder()
                .width(800)
                .height(500)
                .title("Officer Employment Growth Over Time (Last 6 Months)")
                .xAxisTitle("Month")
                .yAxisTitle("Monthly Officer Joins")
                .build();

        chart.getStyler().setChartBackgroundColor(ChartsColor.SECONDARY_BG);
        chart.getStyler().setPlotBackgroundColor(ChartsColor.SECONDARY_BG);
        chart.getStyler().setChartFontColor(ChartsColor.CHART_FONT_COLOR);
        chart.getStyler().setAxisTitleFont(ChartsColor.AXIS_TITLE_FONT);
        chart.getStyler().setAxisTickLabelsFont(ChartsColor.LABEL_FONT);
        chart.getStyler().setAxisTickLabelsColor(ChartsColor.CHART_FONT_COLOR);
        chart.getStyler().setAxisTicksLineVisible(false);
        chart.getStyler().setPlotGridLinesVisible(true);
        chart.getStyler().setPlotGridVerticalLinesVisible(false);
        chart.getStyler().setPlotGridLinesColor(ChartsColor.GRID_LINE_COLOR);
        chart.getStyler().setPlotGridLinesStroke(new BasicStroke(1f));
        chart.getStyler().setDefaultSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Line);
        chart.getStyler().setSeriesColors(new Color[]{ChartsColor.CHART_LINE_COLOR});
        chart.getStyler().setChartTitleFont(ChartsColor.CHART_TITLE_FONT);
        chart.getStyler().setLegendVisible(false);
        chart.getStyler().setXAxisLabelRotation(45);

        // X-Axis label formatter
        chart.setCustomXAxisTickLabelsFormatter(num -> {
            int index = num.intValue();
            if (index >= 0 && index < lastSixMonths.size()) {
                return formatMonthName(lastSixMonths.get(index));
            }
            return "";
        });

        // Add series
        XYSeries series = chart.addSeries("Monthly Officer Joins", xData, yData);
        series.setMarker(SeriesMarkers.SQUARE);
        series.setMarkerColor(ChartsColor.MARKER_COLOR);

        add(new XChartPanel<>(chart), BorderLayout.CENTER);
    }

    // Helper: Get last 6 months in "yyyy-MM" format
    private List<String> getLastSixMonths() {
        List<String> months = new ArrayList<>();
        YearMonth now = YearMonth.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");

        for (int i = 5; i >= 0; i--) {
            YearMonth ym = now.minusMonths(i);
            months.add(ym.format(formatter));
        }
        return months;
    }

    // Helper: Format "2025-04" to "Apr"
    private String formatMonthName(String yearMonth) {
        try {
            YearMonth ym = YearMonth.parse(yearMonth);
            return ym.getMonth().name().substring(0, 3).charAt(0) + ym.getMonth().name().substring(1, 3).toLowerCase();
        } catch (Exception e) {
            return yearMonth;
        }
    }
}
