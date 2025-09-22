package utility.database;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

public class DateUtil {

    public static java.sql.Date sqlDate(String dateString) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d-MMMM-yyyy", Locale.ENGLISH);
            LocalDate localDate = LocalDate.parse(dateString, formatter);
            return java.sql.Date.valueOf(localDate);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format: " + dateString);
            e.printStackTrace();
            return null;
        }
    }

    public static String formatToLongMonth(String dateString) {
        try {
            // Parse from dd-MM-yyyy
            DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy", Locale.ENGLISH);
            LocalDate date = LocalDate.parse(dateString, inputFormatter);

            // Format to dd-MMMM-yyyy (e.g., 21-January-2004)
            DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd-MMMM-yyyy", Locale.ENGLISH);
            return date.format(outputFormatter);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format: " + dateString);
            e.printStackTrace();
            return null;
        }
    }

}
