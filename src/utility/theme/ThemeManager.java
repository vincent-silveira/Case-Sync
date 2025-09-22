package utility.theme;

import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import com.formdev.flatlaf.themes.FlatMacLightLaf;
import java.awt.Color;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import utility.theme.colors.ButtonColors;
import utility.theme.colors.ChartsColor;
import utility.theme.colors.DashboardCardColor;
import utility.theme.colors.FieldColors;
import utility.theme.colors.LabelColors;

public class ThemeManager {

    public static boolean IS_DARK_MODE = true;
    public static String THEME = IS_DARK_MODE ? "dark" : "light";

    // PRIMARY BACKGROUND (Main window background)
    private static final Color PRIMARY_BG_DARK = new Color(17, 24, 40);
    private static final Color PRIMARY_BG_LIGHT = new Color(245, 247, 250);

    // SMALL COMPONENTS (Panels, text fields)
    private static final Color SMALL_COMPONENTS_BG_DARK = new Color(32, 41, 56);
    private static final Color SMALL_COMPONENTS_BG_LIGHT = new Color(235, 238, 243);

    private static final Color SMALL_COMPONENTS_BG_BORDER_DARK = new Color(255, 255, 255, 40);
    private static final Color SMALL_COMPONENTS_BG_BORDER_LIGHT = new Color(0, 0, 0, 30);

    // FORM BACKGROUND (overlay forms)
    private static final Color FORM_BACKGROUND_DARK = new Color(28, 35, 45);
    private static final Color FORM_BACKGROUND_LIGHT = new Color(250, 250, 252);

    private static final Color FORM_BORDER_DARK = new Color(130, 140, 150);
    private static final Color FORM_BORDER_LIGHT = new Color(210, 210, 220);

    // INNER/NESTED DIALOG (inside forms)
    private static final Color INNER_DIALOG_BACKGROUND_DARK = new Color(50, 60, 75, 255);
    private static final Color INNER_DIALOG_BACKGROUND_LIGHT = new Color(240, 243, 247, 255);

    private static final Color INNER_DIALOG_BORDER_DARK = new Color(130, 140, 160);
    private static final Color INNER_DIALOG_BORDER_LIGHT = new Color(190, 195, 200);

    // POPUP (add/edit modals)
    private static final Color POPUP_BACKGROUND_DARK = new Color(37, 45, 60);
    private static final Color POPUP_BACKGROUND_LIGHT = new Color(255, 255, 255);

    private static final Color POPUP_BORDER_DARK = new Color(120, 130, 150);
    private static final Color POPUP_BORDER_LIGHT = new Color(215, 215, 215);

    // ERROR DIALOG
    private static final Color ERROR_DIALOG_BACKGROUND_DARK = new Color(60, 20, 20);
    private static final Color ERROR_DIALOG_BACKGROUND_LIGHT = new Color(255, 240, 240);

    private static final Color ERROR_DIALOG_BORDER_DARK = new Color(255, 90, 90);
    private static final Color ERROR_DIALOG_BORDER_LIGHT = new Color(220, 80, 80);

    // NAVIGATION BAR
    private static final Color NAV_BAR_BG_DARK = new Color(32, 41, 56);
    private static final Color NAV_BAR_BG_LIGHT = new Color(22, 28, 45);

    // GENERIC BORDER COLORS
    private static final Color BORDER_COLOR_DARK = new Color(70, 70, 70);
    private static final Color BORDER_COLOR_LIGHT = new Color(200, 200, 210);

    // Theme toggles
    public static Color PRIMARY_BG;
    public static Color SMALL_COMPONENTS_BG;
    public static Color SMALL_COMPONENTS_BG_BORDER;
    public static Color NAV_BAR_BG;
    public static Color BORDER_COLOR;

    public static Color FORM_BACKGROUND;
    public static Color FORM_BORDER;

    public static Color INNER_DIALOG_BACKGROUND;
    public static Color INNER_DIALOG_BORDER;

    public static Color POPUP_BACKGROUND;
    public static Color POPUP_BORDER;

    public static Color ERROR_DIALOG_BACKGROUND;
    public static Color ERROR_DIALOG_BORDER;

    public static Color TRANSPARENT_BG = new Color(17, 24, 40, 110);

    public static void toggleTheme() {
        IS_DARK_MODE = !IS_DARK_MODE;
        THEME = IS_DARK_MODE ? "dark" : "light";
        updateTheme();
    }

    public static void updateTheme() {
        applyFlatLafTheme();

        PRIMARY_BG = IS_DARK_MODE ? PRIMARY_BG_DARK : PRIMARY_BG_LIGHT;

        SMALL_COMPONENTS_BG = IS_DARK_MODE ? SMALL_COMPONENTS_BG_DARK : SMALL_COMPONENTS_BG_LIGHT;
        SMALL_COMPONENTS_BG_BORDER = IS_DARK_MODE ? SMALL_COMPONENTS_BG_BORDER_DARK : SMALL_COMPONENTS_BG_BORDER_LIGHT;

        NAV_BAR_BG = IS_DARK_MODE ? NAV_BAR_BG_DARK : NAV_BAR_BG_LIGHT;
        BORDER_COLOR = IS_DARK_MODE ? BORDER_COLOR_DARK : BORDER_COLOR_LIGHT;

        FORM_BACKGROUND = IS_DARK_MODE ? FORM_BACKGROUND_DARK : FORM_BACKGROUND_LIGHT;
        FORM_BORDER = IS_DARK_MODE ? FORM_BORDER_DARK : FORM_BORDER_LIGHT;

        INNER_DIALOG_BACKGROUND = IS_DARK_MODE ? INNER_DIALOG_BACKGROUND_DARK : INNER_DIALOG_BACKGROUND_LIGHT;
        INNER_DIALOG_BORDER = IS_DARK_MODE ? INNER_DIALOG_BORDER_DARK : INNER_DIALOG_BORDER_LIGHT;

        POPUP_BACKGROUND = IS_DARK_MODE ? POPUP_BACKGROUND_DARK : POPUP_BACKGROUND_LIGHT;
        POPUP_BORDER = IS_DARK_MODE ? POPUP_BORDER_DARK : POPUP_BORDER_LIGHT;

        ERROR_DIALOG_BACKGROUND = IS_DARK_MODE ? ERROR_DIALOG_BACKGROUND_DARK : ERROR_DIALOG_BACKGROUND_LIGHT;
        ERROR_DIALOG_BORDER = IS_DARK_MODE ? ERROR_DIALOG_BORDER_DARK : ERROR_DIALOG_BORDER_LIGHT;

        LabelColors.applyTheme(IS_DARK_MODE);
        FieldColors.applyTheme(IS_DARK_MODE);

        ButtonColors.applyTheme(IS_DARK_MODE);
        ChartsColor.applyTheme(IS_DARK_MODE);
        DashboardCardColor.applyTheme(IS_DARK_MODE);
    }

    // Apply FlatLaf UI theme
    public static void applyFlatLafTheme() {
        try {
            if (IS_DARK_MODE) {
                UIManager.setLookAndFeel(new FlatMacDarkLaf());
            } else {
                UIManager.setLookAndFeel(new FlatMacLightLaf());
            }
        } catch (UnsupportedLookAndFeelException e) {
            System.out.println("Error in FlatLafTheme");
        }
    }
}
