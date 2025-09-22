package data.session;

public class StationSession {

    // form related
    public static Integer stationId;
    public static String stationName;

    public static String phone;
    public static String email;

    public static String state;
    public static String city;
    public static String district;
    public static String pinCode;


    // reset form values
    public static void resetFormValues() {
        stationId = null;
        stationName = null;
        phone = null;
        email = null;
        state = null;
        city = null;
        district = null;
        pinCode = null;
    }

    
}
