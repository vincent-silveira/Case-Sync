package utility.theme.colors;

import java.awt.Color;

public class ButtonColors {

    // === Blue Button ===
    public static final Color BLUE_BG_DARK = new Color(37, 99, 234);
    public static final Color BLUE_HOVER_DARK = new Color(57, 129, 255);
    public static final Color BLUE_FG_DARK = Color.WHITE;

    public static final Color BLUE_BG_LIGHT = new Color(70, 130, 255);
    public static final Color BLUE_HOVER_LIGHT = new Color(90, 150, 255);
    public static final Color BLUE_FG_LIGHT = Color.WHITE;

    public static Color BLUE_BG;
    public static Color BLUE_HOVER;
    public static Color BLUE_FG;

    // === Red Button ===
    public static final Color RED_BG_DARK = new Color(180, 40, 40);
    public static final Color RED_HOVER_DARK = new Color(220, 60, 60);
    public static final Color RED_FG_DARK = Color.WHITE;

    public static final Color RED_BG_LIGHT = new Color(220, 38, 38);
    public static final Color RED_HOVER_LIGHT = new Color(164, 30, 30);
    public static final Color RED_FG_LIGHT = Color.WHITE;

    public static Color RED_BG;
    public static Color RED_HOVER;
    public static Color RED_FG;

    // === Green Button ===
    public static final Color GREEN_BG_DARK = new Color(34, 197, 94);
    public static final Color GREEN_HOVER_DARK = new Color(52, 211, 153);
    public static final Color GREEN_FG_DARK = Color.WHITE;

    public static final Color GREEN_BG_LIGHT = new Color(34, 197, 94);
    public static final Color GREEN_HOVER_LIGHT = new Color(15, 134, 100);
    public static final Color GREEN_FG_LIGHT = Color.WHITE;

    public static Color GREEN_BG;
    public static Color GREEN_HOVER;
    public static Color GREEN_FG;

    // === Grey Button ===
    public static final Color GREY_BG_DARK = new Color(220, 220, 220);
    public static final Color GREY_HOVER_DARK = new Color(180, 180, 180);
    public static final Color GREY_FG_DARK = new Color(50, 50, 50);

    public static final Color GREY_BG_LIGHT = new Color(50, 50, 50);
    public static final Color GREY_HOVER_LIGHT = new Color(40, 40, 40);
    public static final Color GREY_FG_LIGHT = Color.WHITE;

    public static Color GREY_BG;
    public static Color GREY_HOVER;
    public static Color GREY_FG;

    // === Navigation Button ===
    public static final Color NAV_HOVER_DARK = new Color(60, 60, 60);
    public static final Color NAV_SELECTED_DARK = new Color(80, 80, 80);

    public static final Color NAV_HOVER_LIGHT = new Color(70, 140, 220);
    public static final Color NAV_SELECTED_LIGHT = new Color(50, 120, 250);

    public static Color NAV_HOVER;
    public static Color NAV_SELECTED;

    // === Toggle Theme Button ===
    public static final Color SWITCH_HOVER_DARK = new Color(255, 255, 255, 30);
    public static final Color SWITCH_FG_DARK = new Color(255, 255, 255);

    public static final Color SWITCH_HOVER_LIGHT = new Color(0, 0, 0, 20);
    public static final Color SWITCH_FG_LIGHT = new Color(0, 0, 0);

    public static Color SWITCH_HOVER;
    public static Color SWITCH_FG;

    public static final Color NAV_FG = Color.WHITE;

    // === Dashboard Button ===
    public static final Color DASHBOARD_BG_DARK = new Color(32, 41, 56);
    public static final Color DASHBOARD_HOVER_DARK = new Color(45, 55, 70);
    public static final Color DASHBOARD_FG_DARK = new Color(220, 220, 220);
    public static final Color DASHBOARD_BORDER_DARK = new Color(60, 70, 85);

    public static final Color DASHBOARD_BG_LIGHT = new Color(235, 238, 243);
    public static final Color DASHBOARD_HOVER_LIGHT = new Color(225, 230, 240);
    public static final Color DASHBOARD_FG_LIGHT = new Color(40, 40, 40);
    public static final Color DASHBOARD_BORDER_LIGHT = new Color(210, 215, 225);

    public static Color DASHBOARD_BG;
    public static Color DASHBOARD_HOVER;
    public static Color DASHBOARD_FG;
    public static Color DASHBOARD_BORDER;

    // === Transparent ===
    public static final Color TRANSPARENT = new Color(0, 0, 0, 0);

    // === Theme Switcher ===
    public static void applyTheme(boolean isDarkMode) {
        // Blue
        BLUE_BG = isDarkMode ? BLUE_BG_DARK : BLUE_BG_LIGHT;
        BLUE_HOVER = isDarkMode ? BLUE_HOVER_DARK : BLUE_HOVER_LIGHT;
        BLUE_FG = isDarkMode ? BLUE_FG_DARK : BLUE_FG_LIGHT;

        // Red
        RED_BG = isDarkMode ? RED_BG_DARK : RED_BG_LIGHT;
        RED_HOVER = isDarkMode ? RED_HOVER_DARK : RED_HOVER_LIGHT;
        RED_FG = isDarkMode ? RED_FG_DARK : RED_FG_LIGHT;

        // Green
        GREEN_BG = isDarkMode ? GREEN_BG_DARK : GREEN_BG_LIGHT;
        GREEN_HOVER = isDarkMode ? GREEN_HOVER_DARK : GREEN_HOVER_LIGHT;
        GREEN_FG = isDarkMode ? GREEN_FG_DARK : GREEN_FG_LIGHT;

        // Grey
        GREY_BG = isDarkMode ? GREY_BG_DARK : GREY_BG_LIGHT;
        GREY_HOVER = isDarkMode ? GREY_HOVER_DARK : GREY_HOVER_LIGHT;
        GREY_FG = isDarkMode ? GREY_FG_DARK : GREY_FG_LIGHT;

        // Navigation
        NAV_HOVER = isDarkMode ? NAV_HOVER_DARK : NAV_HOVER_LIGHT;
        NAV_SELECTED = isDarkMode ? NAV_SELECTED_DARK : NAV_SELECTED_LIGHT;

        // Switch/Toggle
        SWITCH_HOVER = isDarkMode ? SWITCH_HOVER_DARK : SWITCH_HOVER_LIGHT;
        SWITCH_FG = isDarkMode ? SWITCH_FG_DARK : SWITCH_FG_LIGHT;

        // Dashboard
        DASHBOARD_BG = isDarkMode ? DASHBOARD_BG_DARK : DASHBOARD_BG_LIGHT;
        DASHBOARD_HOVER = isDarkMode ? DASHBOARD_HOVER_DARK : DASHBOARD_HOVER_LIGHT;
        DASHBOARD_FG = isDarkMode ? DASHBOARD_FG_DARK : DASHBOARD_FG_LIGHT;
        DASHBOARD_BORDER = isDarkMode ? DASHBOARD_BORDER_DARK : DASHBOARD_BORDER_LIGHT;
    }
}
