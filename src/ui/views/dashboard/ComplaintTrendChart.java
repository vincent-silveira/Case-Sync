package ui.views.dashboard;

import utility.theme.colors.ChartsColor;
import dao.others.DashboardDAO;
import java.awt.BasicStroke;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.BoxLayout;
import javax.swing.JPanel;
import org.knowm.xchart.XChartPanel;
import org.knowm.xchart.XYChart;
import org.knowm.xchart.XYChartBuilder;
import org.knowm.xchart.XYSeries;
import org.knowm.xchart.style.markers.SeriesMarkers;

public class ComplaintTrendChart extends JPanel {

    private static final String[] MONTH_NAMES = {
        "", "Jan", "Feb", "Mar", "Apr", "May", "Jun",
        "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    };

    public ComplaintTrendChart() {
        // Get the complaint data from the database
        Map<Integer, Integer> data = DashboardDAO.getComplaintsPerMonth();

        // Check if data is empty before proceeding
        if (data.isEmpty()) {
            System.out.println("No complaint data available.");
            return; // Exit if no data is found
        }

        List<Integer> monthNums = new ArrayList<>(data.keySet());
        List<Integer> values = new ArrayList<>(data.values());

        // Now create the chart
        XYChart chart = new XYChartBuilder()
            .width(800)
            .height(500)
            .title("Complaints Over Time")
            .xAxisTitle("Month")
            .yAxisTitle("Number of Complaints")
            .build();

        chart.getStyler().setChartTitleVisible(true);
        chart.getStyler().setLegendVisible(false);
        chart.getStyler().setDefaultSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Area);
        chart.getStyler().setMarkerSize(6);

        // Set the chart background and styling
        chart.getStyler().setChartBackgroundColor(ChartsColor.SECONDARY_BG);
        chart.getStyler().setPlotBackgroundColor(ChartsColor.SECONDARY_BG);
        chart.getStyler().setChartFontColor(ChartsColor.CHART_FONT_COLOR);

        // Axis Titles & Labels
        chart.getStyler().setAxisTitleFont(ChartsColor.AXIS_TITLE_FONT);
        chart.getStyler().setAxisTickLabelsFont(ChartsColor.LABEL_FONT);
        chart.getStyler().setAxisTickLabelsColor(ChartsColor.CHART_FONT_COLOR);
        chart.getStyler().setAxisTicksLineVisible(false); // Optional: hide the axis lines

        // Grid Lines (clean & subtle)
        chart.getStyler().setPlotGridLinesVisible(true);
        chart.getStyler().setPlotGridVerticalLinesVisible(false); // Optional for minimalism
        chart.getStyler().setPlotGridLinesColor(ChartsColor.GRID_LINE_COLOR);
        chart.getStyler().setPlotGridLinesStroke(new BasicStroke(1f));

        // Series Styling
        chart.getStyler().setSeriesColors(new Color[]{ChartsColor.CHART_LINE_COLOR});

        // Add series to the chart
        XYSeries series = chart.addSeries("Complaints", monthNums, values);

        // Customize marker (point) color and shape
        series.setMarkerColor(ChartsColor.MARKER_COLOR); // Makes points white
        series.setMarker(SeriesMarkers.SQUARE); // Use circle markers

        // Set month labels
        chart.setCustomXAxisTickLabelsFormatter(month -> MONTH_NAMES[month.intValue()]);

        // Add chart to the panel
        XChartPanel<XYChart> chartPanel = new XChartPanel<>(chart);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(chartPanel);
    }
}
