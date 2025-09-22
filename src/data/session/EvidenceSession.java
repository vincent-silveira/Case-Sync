package data.session;

public class EvidenceSession {

    // form related
    public static Integer evidenceId;
    public static Integer complaintId;
    public static String title;
    public static String type;
    public static String storageLocation;
    public static String description;

    public static String complaintTopic;

    // reset form values
    public static void resetFormValues() {
        evidenceId = null;
        complaintId = null;
        title = null;
        type = null;
        storageLocation = null;
        description = null;
        complaintTopic = null;
    }
}
