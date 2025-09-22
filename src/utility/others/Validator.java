package utility.others;

import utility.helper.Helper;
import javax.swing.JTextField;

public class Validator {

    // Check if a JTextField is empty or contains the placeholder text "Enter Username"
    public static boolean isUsernameValid(JTextField field) {
        String text = field.getText().trim();

        if (text.isEmpty() || text.equalsIgnoreCase("Enter Username")) {
            Helper.showError("Username cannot be empty!");
            field.requestFocus();
            return false;
        }

        return true;
    }

    // Check if a JPasswordField is empty or contains the placeholder text "Enter Password"
    public static boolean isPasswordValid(JTextField field) {
        String text = new String(field.getText()).trim();

        if (text.isEmpty() || text.equalsIgnoreCase("Enter Password")) {
            Helper.showError("Password cannot be empty!");
            field.requestFocus();
            return false;
        }

        return true;
    }

    // Check if a JTextField is empty
    public static boolean isFieldEmpty(JTextField field, String fieldName) {

        if (field.getText().trim().isEmpty()) {
            Helper.showError(fieldName + " cannot be empty!");
            field.requestFocus();
            return true;
        }

        return false;
    }

    // Generic null check for objects
    public static boolean isNull(Object value) {

        if (value == null) {
            Helper.showError("Some error occurred");

            return true;
        }

        return false;
    }

    // Check if input is a valid number
    public static boolean isNumeric(JTextField field, String fieldName) {
        try {
            Double.parseDouble(field.getText().trim());
            return true;
        } catch (NumberFormatException e) {
            Helper.showError(fieldName + " must be a number!");
            field.requestFocus();
            return false;
        }
    }

    // Check if email is valid
    public static boolean isValidEmail(JTextField field) {
        String email = field.getText().trim();
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            Helper.showError("Invalid email format!");
            field.requestFocus();
            return false;
        }
        return true;
    }

    // Check if a field has a minimum length
    public static boolean hasMinimumLength(JTextField field, String fieldName, int minLength) {
        if (field.getText().trim().length() < minLength) {
            Helper.showError(fieldName + " must be at least " + minLength + " characters long!");
            field.requestFocus();
            return false;
        }
        return true;
    }

}
