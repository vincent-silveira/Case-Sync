package data.session;

public class OfficerSession {

    // form related
    public static Integer officerId;
    public static String personId;
    public static Integer stationId;

    public static String badgeNumber;
    public static String rank;
    public static String dateOfJoining;

    public static String fullName;
    public static String photo;

    public static String stationName;

    // reset form values
    public static void resetFormValues() {
        officerId = null;
        personId = null;
        stationId = null;
        badgeNumber = null;
        rank = null;
        dateOfJoining = null;
        fullName = null;
        photo = null;
        stationName = null;
    }
}
