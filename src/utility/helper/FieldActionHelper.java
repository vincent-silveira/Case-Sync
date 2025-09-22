package utility.helper;

import utility.custom_ui_components.fields.EffectTextArea;
import utility.custom_ui_components.fields.EffectTextField;
import java.awt.Component;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JComponent;
import javax.swing.JDialog;

public class FieldActionHelper {

    // Method to handle repetitive field actions
    public static void performFieldAction(Component textField, JDialog form, Runnable updateCheckMethod) {

        switch (textField) {
            case EffectTextField effectTextField ->
                effectTextField.setBlueEffect();
            case EffectTextArea effectTextArea ->
                effectTextArea.setBlueEffect();
            default -> {
            }
        }
        form.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                updateCheckMethod.run();
            }
        });
        form.setOpacity(0);
        form.setVisible(true);
    }

    // Helper method to validate field and apply color effect for both text field and text area
    public static void applyValidationEffect(boolean isValid, JComponent textComponent) {
        if (isValid) {
            switch (textComponent) {
                case EffectTextField effectTextField ->
                    effectTextField.setGreenEffect();
                case EffectTextArea effectTextArea ->
                    effectTextArea.setGreenEffect();
                default -> {
                }
            }
        } else {
            switch (textComponent) {
                case EffectTextField effectTextField ->
                    effectTextField.setRedEffect();
                case EffectTextArea effectTextArea ->
                    effectTextArea.setRedEffect();
                default -> {
                }
            }
        }
    }

    // Helper method to handle action for text fields with form data
    public static void handleTextFieldAction(Component textField, JDialog form, Runnable loadLabels) {
        switch (textField) {
            case EffectTextField effectTextField ->
                effectTextField.setBlueEffect();
            case EffectTextArea effectTextArea ->
                effectTextArea.setBlueEffect();
            default -> {
            }
        }
        form.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                switch (textField) {
                    case EffectTextField effectTextField ->
                        effectTextField.resetEffect();
                    case EffectTextArea effectTextArea ->
                        effectTextArea.resetEffect();
                    default -> {
                    }
                }
                loadLabels.run();
            }
        });
        form.setOpacity(0);
        form.setVisible(true);

    }

}
