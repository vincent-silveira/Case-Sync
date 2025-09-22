package utility.helper;

import ui.views.ViewPanel;
import javax.swing.JOptionPane;
import data.session.GlobalSession;

public class Helper {

    // Generic function to handle success or failure messages
    public static void handleDatabaseOperation(String entity, String entityName, boolean success, String action, Runnable clearAction) {
        if (success) {
            showSuccess(entityName + " " + action + " successfully!");
            clearAction.run();
            if (GlobalSession.currentPanelName.equalsIgnoreCase(entity)) {
                ViewPanel.initDisplayCardPanel();
            }
        } else {
            showError("Couldn't " + action + " " + entityName + "!, try again later");
        }
    }

    // Function to handle after deletion funcitons
    public static void handleAfterDeletion(boolean deleted, Runnable afterDeleteAction, String successMessage, String errorMessage) {
        if (deleted) {
            if (afterDeleteAction != null) {
                afterDeleteAction.run();
            }
            Helper.showSuccess(successMessage);
        } else {
            Helper.showError(errorMessage);
        }
    }

    // Helper method for null or empty checks
    public static boolean isNullOrEmpty(String value, String errorMessage) {
        if (value == null || value.trim().isEmpty()) {
            Helper.showError(errorMessage);
            return true;
        }
        return false;
    }

    // Show error message
    public static void showError(String message) {
        JOptionPane.showMessageDialog(null, message, null, JOptionPane.ERROR_MESSAGE);
    }

    // Show success message
    public static void showSuccess(String message) {
        JOptionPane.showMessageDialog(null, message, null, JOptionPane.INFORMATION_MESSAGE);
    }

    // Show warning message
    public static void showWarning(String message) {
        JOptionPane.showMessageDialog(null, message, null, JOptionPane.WARNING_MESSAGE);
    }

    // Show confirmation dialog (Yes/No)
    public static boolean showConfirmation(String message) {
        int result = JOptionPane.showConfirmDialog(null, message, "Confirmation", JOptionPane.YES_NO_OPTION);
        return result == JOptionPane.YES_OPTION;
    }
}
