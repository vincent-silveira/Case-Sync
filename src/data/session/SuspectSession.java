package data.session;

public class SuspectSession {

    public static Integer suspectId;
    public static Integer complaintId;
    public static String personId;

    public static String fullName;
    public static String photo;

    public static String complaintTopic;

    // reset form values
    public static void resetFormValues() {
        suspectId = null;
        complaintId = null;
        personId = null;
        fullName = null;
        photo = null;
        complaintTopic = null;
    }
}
