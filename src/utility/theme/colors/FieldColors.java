package utility.theme.colors;

import java.awt.*;

public class FieldColors {

    // Dark theme constants
    private static final Color INPUT_BG_COLOR_DARK = new Color(42, 50, 64);
    private static final Color INPUT_BG_HOVER_COLOR_DARK = new Color(52, 60, 75);
    private static final Color LIGHT_FG_COLOR_DARK = new Color(170, 170, 170);
    private static final Color DEFAULT_FG_COLOR_DARK = Color.WHITE;
    private static final Color BORDER_COLOR_DARK = new Color(100, 110, 120);
    private static final Color CARET_COLOR_DARK = Color.WHITE;
    private static final Color SELECTION_COLOR_DARK = new Color(130, 150, 255, 100);
    private static final Color SELECTED_TEXT_COLOR_DARK = Color.WHITE;

    private static final Color EFFECT_BLUE_DARK = new Color(100, 160, 255);
    private static final Color EFFECT_GREEN_DARK = new Color(70, 220, 150);
    private static final Color EFFECT_RED_DARK = new Color(240, 100, 100);

    // Light theme constants
    private static final Color INPUT_BG_COLOR_LIGHT = new Color(255, 255, 255);
    private static final Color INPUT_BG_HOVER_COLOR_LIGHT = new Color(245, 245, 245);
    private static final Color LIGHT_FG_COLOR_LIGHT = new Color(140, 140, 140);
    private static final Color DEFAULT_FG_COLOR_LIGHT = Color.BLACK;
    private static final Color BORDER_COLOR_LIGHT = new Color(200, 200, 200);
    private static final Color CARET_COLOR_LIGHT = Color.BLACK;
    private static final Color SELECTION_COLOR_LIGHT = new Color(150, 180, 255, 120);
    private static final Color SELECTED_TEXT_COLOR_LIGHT = Color.BLACK;

    private static final Color EFFECT_BLUE_LIGHT = new Color(0, 120, 215);
    private static final Color EFFECT_GREEN_LIGHT = new Color(40, 180, 100);
    private static final Color EFFECT_RED_LIGHT = new Color(220, 70, 70);

    // Public color values
    public static Color INPUT_BG_COLOR;
    public static Color INPUT_BG_HOVER_COLOR;
    public static Color LIGHT_FG_COLOR;
    public static Color DEFAULT_FG_COLOR;
    public static Color BORDER_COLOR;
    public static Color CARET_COLOR;
    public static Color SELECTION_COLOR;
    public static Color SELECTED_TEXT_COLOR;

    // Effect colors
    public static Color EFFECT_BLUE;
    public static Color EFFECT_GREEN;
    public static Color EFFECT_RED;

    public static void applyTheme(boolean isDarkMode) {
        INPUT_BG_COLOR = isDarkMode ? INPUT_BG_COLOR_DARK : INPUT_BG_COLOR_LIGHT;
        INPUT_BG_HOVER_COLOR = isDarkMode ? INPUT_BG_HOVER_COLOR_DARK : INPUT_BG_HOVER_COLOR_LIGHT;
        LIGHT_FG_COLOR = isDarkMode ? LIGHT_FG_COLOR_DARK : LIGHT_FG_COLOR_LIGHT;
        DEFAULT_FG_COLOR = isDarkMode ? DEFAULT_FG_COLOR_DARK : DEFAULT_FG_COLOR_LIGHT;
        BORDER_COLOR = isDarkMode ? BORDER_COLOR_DARK : BORDER_COLOR_LIGHT;
        CARET_COLOR = isDarkMode ? CARET_COLOR_DARK : CARET_COLOR_LIGHT;
        SELECTION_COLOR = isDarkMode ? SELECTION_COLOR_DARK : SELECTION_COLOR_LIGHT;
        SELECTED_TEXT_COLOR = isDarkMode ? SELECTED_TEXT_COLOR_DARK : SELECTED_TEXT_COLOR_LIGHT;

        EFFECT_BLUE = isDarkMode ? EFFECT_BLUE_DARK : EFFECT_BLUE_LIGHT;
        EFFECT_GREEN = isDarkMode ? EFFECT_GREEN_DARK : EFFECT_GREEN_LIGHT;
        EFFECT_RED = isDarkMode ? EFFECT_RED_DARK : EFFECT_RED_LIGHT;
    }

}
