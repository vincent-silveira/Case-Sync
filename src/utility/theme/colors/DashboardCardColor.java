package utility.theme.colors;

import java.awt.Color;

public class DashboardCardColor {

    // DARK MODE (bright but softened slightly to suit dark background)
    public static final Color DARK_BLUE_BG = new Color(70, 160, 250);
    public static final Color DARK_GREEN_BG = new Color(80, 220, 160);
    public static final Color DARK_YELLOW_BG = new Color(255, 200, 80);
    public static final Color DARK_RED_BG = new Color(250, 100, 120);

    // LIGHT MODE (even slightly more vivid)
    public static final Color LIGHT_BLUE_BG = new Color(50, 140, 240);
    public static final Color LIGHT_GREEN_BG = new Color(60, 200, 140);
    public static final Color LIGHT_YELLOW_BG = new Color(255, 185, 60);
    public static final Color LIGHT_RED_BG = new Color(240, 80, 100);

    // Borders
    public static final Color LIGHT_BORDER = new Color(200, 200, 200);
    public static final Color DARK_BORDER = new Color(100, 100, 100);

    // Text/Icon Colors
    public static final Color LIGHT_TEXT_COLOR = new Color(20, 20, 20);
    public static final Color DARK_TEXT_COLOR = new Color(245, 245, 245);

    public static Color CARD_1_BG;
    public static Color CARD_2_BG;
    public static Color CARD_3_BG;
    public static Color CARD_4_BG;
    public static Color BORDER;
    public static Color TEXT_COLOR;
    public static Color ICON_COLOR;

    public static void applyTheme(boolean isDarkMode) {
        CARD_1_BG = isDarkMode ? DARK_BLUE_BG : LIGHT_BLUE_BG;
        CARD_2_BG = isDarkMode ? DARK_GREEN_BG : LIGHT_GREEN_BG;
        CARD_3_BG = isDarkMode ? DARK_YELLOW_BG : LIGHT_YELLOW_BG;
        CARD_4_BG = isDarkMode ? DARK_RED_BG : LIGHT_RED_BG;
        BORDER = isDarkMode ? DARK_BORDER : LIGHT_BORDER;
        TEXT_COLOR = isDarkMode ? DARK_TEXT_COLOR : LIGHT_TEXT_COLOR;
        ICON_COLOR = isDarkMode ? DARK_TEXT_COLOR : LIGHT_TEXT_COLOR;
    }

}
