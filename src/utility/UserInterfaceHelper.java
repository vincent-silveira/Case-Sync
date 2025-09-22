package utility;

import utility.helper.AnimatedFormHelper;
import utility.custom_ui_components.background.CustomBackground;
import utility.custom_ui_components.labels.BoldLabel;
import utility.custom_ui_components.labels.StatusLabel;
import utility.custom_ui_components.labels.LabelWithIcon;
import utility.custom_ui_components.labels.WrappingTextArea;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Toolkit;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import utility.theme.ThemeManager;

public class UserInterfaceHelper {

    // Helper function to set the screen settings
    public static void setFullScreen(Component comp) {

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        comp.setMinimumSize(screenSize);
        comp.setLocation(0, 0);
        
        switch (comp) {
            case JFrame frame -> {
                AnimatedFormHelper.fadeInFrame(frame);
            }
            case JDialog dialog -> {
                AnimatedFormHelper.fadeInDialog(dialog);
            }
            default -> {
            }
        }
    }

    // Helper function to apply background and form settings
    public static void applyBackgroundForForms(CustomBackground formContainer, JPanel background) {
        // Set background
        background.setFocusable(true);
        background.setBackground(ThemeManager.TRANSPARENT_BG);

        // Set form container background and border
        ((CustomBackground) formContainer).setCustomBackground(ThemeManager.FORM_BACKGROUND, ThemeManager.FORM_BORDER);
        formContainer.setSize(formContainer.getPreferredSize());
    }

    // Helper function to apply background and form settings
    public static void applyBackgroundForFromFields(CustomBackground formContainer, JPanel background) {
        // Set background
        background.setFocusable(true);
        background.setBackground(ThemeManager.TRANSPARENT_BG);

        // Set form container background and border
        ((CustomBackground) formContainer).setCustomBackground(ThemeManager.INNER_DIALOG_BACKGROUND, ThemeManager.INNER_DIALOG_BORDER);
        formContainer.setSize(formContainer.getPreferredSize());
    }

    // Helper function to set bold label style
    public static void applyBoldLabel(JLabel label, String text, int fontSize, Color fontColor) {
        ((BoldLabel) label).setTextContent(text);
        ((BoldLabel) label).setFontSize(fontSize);
        ((BoldLabel) label).setFontColor(fontColor);
    }

    // Helper function to set label with icon style
    public static void applyLabelWithIcon(JLabel label, String text, String iconName, int fontSize, Color fontColor) {
        ((LabelWithIcon) label).setTextAndIcon(text, iconName);
        ((LabelWithIcon) label).setFontSize(fontSize);
        ((LabelWithIcon) label).setFontColor(fontColor);
    }

    // Helper function to set status label
    public static void applyStatusLabel(JLabel label, String status, int fontSize) {
        ((StatusLabel) label).setStatus(status);
        ((StatusLabel) label).setFontSize(fontSize);
    }

    // Helper function to set wrapping text area 
    public static void applyWrappingTextArea(JLabel textArea, String text, int fontSize, Color fontColor) {
        ((WrappingTextArea) textArea).setTextContent(text);
        ((WrappingTextArea) textArea).setFontSize(fontSize);
        ((WrappingTextArea) textArea).setFontColor(fontColor);
    }

    public static void handleFormMode(String type, JPanel buttonPanel, JButton saveButton, JButton clearButton) {
        if (type != null && type.equalsIgnoreCase("Edit")) {
            buttonPanel.setSize(buttonPanel.getWidth(), 0);
            saveButton.setVisible(false);
            clearButton.setVisible(false);
        } else {
            buttonPanel.setSize(buttonPanel.getWidth(), 50); // or your default height
            saveButton.setVisible(true);
            clearButton.setVisible(true);
        }
    }

}
