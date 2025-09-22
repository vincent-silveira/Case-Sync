package utility.theme.colors;

import java.awt.Color;
import java.awt.Font;

public class ChartsColor {

    // Backgrounds
    public static final Color SECONDARY_BG_DARK = new Color(32, 41, 56);
    public static final Color SECONDARY_BG_LIGHT = new Color(235, 238, 243);

    // Font Colors
    public static final Color CHART_FONT_COLOR_DARK = new Color(255, 255, 255);
    public static final Color CHART_FONT_COLOR_LIGHT = new Color(0, 0, 0);

    // Line Color (for chart series)
    public static final Color CHART_LINE_COLOR_DARK = new Color(0, 120, 255, 150);
    public static final Color CHART_LINE_COLOR_LIGHT = new Color(33, 100, 255, 140);

    // Grid Line Colors
    public static final Color GRID_LINE_COLOR_DARK = new Color(255, 255, 255, 50);
    public static final Color GRID_LINE_COLOR_LIGHT = new Color(0, 0, 0, 40);
    
    // Marker color
    public static final Color MARKER_COLOR_DARK = new Color(255, 255, 255);
    public static final Color MARKER_COLOR_LIGHT = new Color(0, 0, 0);

    // Fonts
    public static final Font CHART_TITLE_FONT = new Font("SansSerif", Font.BOLD, 16);
    public static final Font AXIS_TITLE_FONT = new Font("SansSerif", Font.BOLD, 14);
    public static final Font LABEL_FONT = new Font("SansSerif", Font.PLAIN, 13);

    // Active Theme Colors
    public static Color SECONDARY_BG;
    public static Color CHART_FONT_COLOR;
    public static Color CHART_LINE_COLOR;
    public static Color GRID_LINE_COLOR;
    public static Color MARKER_COLOR;

    public static void applyTheme(boolean isDarkMode) {
        SECONDARY_BG = isDarkMode ? SECONDARY_BG_DARK : SECONDARY_BG_LIGHT;
        CHART_FONT_COLOR = isDarkMode ? CHART_FONT_COLOR_DARK : CHART_FONT_COLOR_LIGHT;
        CHART_LINE_COLOR = isDarkMode ? CHART_LINE_COLOR_DARK : CHART_LINE_COLOR_LIGHT;
        GRID_LINE_COLOR = isDarkMode ? GRID_LINE_COLOR_DARK : GRID_LINE_COLOR_LIGHT;
        MARKER_COLOR = isDarkMode ? MARKER_COLOR_DARK : MARKER_COLOR_LIGHT;
    }

}
