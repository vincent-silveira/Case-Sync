package utility.theme.colors;

import java.awt.Color;

public class LabelColors {

    // Dark Theme Colors
    public static final Color PRIMARY_LABEL_COLOR_DARK = new Color(255, 255, 255, 220);
    public static final Color SECONDARY_LABEL_COLOR_DARK = new Color(255, 255, 255, 180);
    public static final Color DISABLED_LABEL_COLOR_DARK = new Color(200, 200, 200, 140);
    public static final Color SOLID_LABEL_COLOR_DARK = new Color(255, 255, 255);

    // Light Theme Colors
    public static final Color PRIMARY_LABEL_COLOR_LIGHT = new Color(20, 20, 20, 230);
    public static final Color SECONDARY_LABEL_COLOR_LIGHT = new Color(20, 20, 20, 180);
    public static final Color DISABLED_LABEL_COLOR_LIGHT = new Color(100, 100, 100, 140);
    public static final Color SOLID_LABEL_COLOR_LIGHT = new Color(0, 0, 0);

    // Active Colors (used throughout the UI)
    public static Color PRIMARY_LABEL_COLOR;
    public static Color SECONDARY_LABEL_COLOR;
    public static Color DISABLED_LABEL_COLOR;
    public static Color SOLID_LABEL_COLOR;

    // Status Colors (Dark and Light versions)
    // Active
    public static final Color ACTIVE_DARK = new Color(34, 197, 94);
    public static final Color ACTIVE_LIGHT = new Color(52, 168, 83);

    // On Leave
    public static final Color ON_LEAVE_DARK = new Color(253, 224, 71);
    public static final Color ON_LEAVE_LIGHT = new Color(234, 179, 8);

    // Retired
    public static final Color RETIRED = new Color(107, 114, 128);

    // Suspended
    public static final Color SUSPENDED_DARK = new Color(248, 113, 113);
    public static final Color SUSPENDED_LIGHT = new Color(220, 38, 38);

    // Resigned
    public static final Color RESIGNED = new Color(148, 163, 184);

    // Inactive
    public static final Color INACTIVE = new Color(156, 163, 175);

    // Under Maintenance
    public static final Color UNDER_MAINTENANCE_DARK = new Color(147, 197, 253);
    public static final Color UNDER_MAINTENANCE_LIGHT = new Color(59, 130, 246);

    // Resolved
    public static final Color RESOLVED = new Color(16, 185, 129);

    // Default
    public static final Color DEFAULT_DARK = new Color(180, 180, 180);
    public static final Color DEFAULT_LIGHT = new Color(100, 100, 100);

    // New Status Colors (Dark and Light versions)
    // Registered
    public static final Color REGISTERED_DARK = new Color(100, 181, 246);
    public static final Color REGISTERED_LIGHT = new Color(75, 137, 211);

    // Opened
    public static final Color OPENED_DARK = new Color(66, 153, 225);
    public static final Color OPENED_LIGHT = new Color(56, 126, 200);

    // In Progress
    public static final Color IN_PROGRESS_DARK = new Color(255, 165, 0);
    public static final Color IN_PROGRESS_LIGHT = new Color(255, 141, 35);

    // On Hold
    public static final Color ON_HOLD_DARK = new Color(218, 165, 32);
    public static final Color ON_HOLD_LIGHT = new Color(238, 232, 170);

    // Closed
    public static final Color CLOSED_DARK = new Color(94, 94, 94);
    public static final Color CLOSED_LIGHT = new Color(115, 115, 115);

    // Rejected
    public static final Color REJECTED_DARK = new Color(244, 67, 54);
    public static final Color REJECTED_LIGHT = new Color(239, 83, 80);

    // Theme-Aware Status Colors
    public static Color ACTIVE;
    public static Color ON_LEAVE;
    public static Color SUSPENDED;
    public static Color UNDER_MAINTENANCE;
    public static Color DEFAULT;

    // New Theme-Aware Status Colors
    public static Color REGISTERED;
    public static Color OPENED;
    public static Color IN_PROGRESS;
    public static Color ON_HOLD;
    public static Color CLOSED;
    public static Color REJECTED;

    public static void applyTheme(boolean isDarkMode) {

        PRIMARY_LABEL_COLOR = isDarkMode ? PRIMARY_LABEL_COLOR_DARK : PRIMARY_LABEL_COLOR_LIGHT;
        SECONDARY_LABEL_COLOR = isDarkMode ? SECONDARY_LABEL_COLOR_DARK : SECONDARY_LABEL_COLOR_LIGHT;
        DISABLED_LABEL_COLOR = isDarkMode ? DISABLED_LABEL_COLOR_DARK : DISABLED_LABEL_COLOR_LIGHT;
        SOLID_LABEL_COLOR = isDarkMode ? SOLID_LABEL_COLOR_DARK : SOLID_LABEL_COLOR_LIGHT;

        ACTIVE = isDarkMode ? ACTIVE_DARK : ACTIVE_LIGHT;
        ON_LEAVE = isDarkMode ? ON_LEAVE_DARK : ON_LEAVE_LIGHT;
        SUSPENDED = isDarkMode ? SUSPENDED_DARK : SUSPENDED_LIGHT;
        UNDER_MAINTENANCE = isDarkMode ? UNDER_MAINTENANCE_DARK : UNDER_MAINTENANCE_LIGHT;
        DEFAULT = isDarkMode ? DEFAULT_DARK : DEFAULT_LIGHT;

        // New Status Colors Theme-Aware
        REGISTERED = isDarkMode ? REGISTERED_DARK : REGISTERED_LIGHT;
        OPENED = isDarkMode ? OPENED_DARK : OPENED_LIGHT;
        IN_PROGRESS = isDarkMode ? IN_PROGRESS_DARK : IN_PROGRESS_LIGHT;
        ON_HOLD = isDarkMode ? ON_HOLD_DARK : ON_HOLD_LIGHT;
        CLOSED = isDarkMode ? CLOSED_DARK : CLOSED_LIGHT;
        REJECTED = isDarkMode ? REJECTED_DARK : REJECTED_LIGHT;
    }
}
