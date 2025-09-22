package ui.views.dashboard;

import utility.theme.colors.ChartsColor;
import dao.others.DashboardDAO;
import org.knowm.xchart.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OfficerFiledComplaintsBarChartPanel extends JPanel {

    public OfficerFiledComplaintsBarChartPanel() {
        setLayout(new BorderLayout());

        // Fetch data from DB
        Map<String, Integer> data = DashboardDAO.getPendingCasesOverTime();
        List<String> xData = new ArrayList<>(data.keySet());
        List<Integer> yData = new ArrayList<>(data.values());
        if(yData.isEmpty()){
            yData.add(0);
        }
        if(xData.isEmpty()){
            xData.add("0");
        }
        // Build the chart
        CategoryChart chart = new CategoryChartBuilder()
                .width(500)
                .height(400)
                .title("Pending Cases (Past 6 Months)")
                .xAxisTitle("Month")
                .yAxisTitle("Pending Case Count")
                .build();

        // Apply Theme
        //ChartsColor.applyTheme();
        // Styling
        chart.getStyler().setChartBackgroundColor(ChartsColor.SECONDARY_BG);
        chart.getStyler().setPlotBackgroundColor(ChartsColor.SECONDARY_BG);
        chart.getStyler().setChartFontColor(ChartsColor.CHART_FONT_COLOR);
        chart.getStyler().setChartTitleFont(ChartsColor.CHART_TITLE_FONT);
        chart.getStyler().setLegendFont(ChartsColor.LABEL_FONT);
        chart.getStyler().setAxisTitleFont(ChartsColor.AXIS_TITLE_FONT);
        chart.getStyler().setAxisTickLabelsFont(ChartsColor.LABEL_FONT);
        chart.getStyler().setAxisTickLabelsColor(ChartsColor.CHART_FONT_COLOR);
        chart.getStyler().setPlotGridLinesColor(ChartsColor.GRID_LINE_COLOR);
        chart.getStyler().setPlotGridLinesStroke(new BasicStroke(1f));
        chart.getStyler().setPlotGridLinesVisible(true);
        chart.getStyler().setPlotGridVerticalLinesVisible(false);
        chart.getStyler().setSeriesColors(new Color[]{ChartsColor.CHART_LINE_COLOR});
        chart.getStyler().setLegendVisible(false);

        // Add series
        
        chart.addSeries("Filed Complaints", xData, yData);

        // Wrap in panel
        XChartPanel<CategoryChart> chartPanel = new XChartPanel<>(chart);
        add(chartPanel, BorderLayout.CENTER);
    }

}
