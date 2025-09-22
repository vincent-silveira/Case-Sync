package data.session;

public class ComplaintSession {

    // form related
    public static Integer complaintId;
    public static String complainantId;

    public static String topic;
    public static String type;
    public static String description;

    public static String photo;
    public static String fullName;

    // reset form values
    public static void resetFormValues() {
        complaintId = null;
        complainantId = null;
        topic = null;
        type = null;
        description = null;
        photo = null;
        fullName = null;
    }
}
