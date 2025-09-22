package data.session;

public class StatementSession {

    // form related   
    public static Integer statementId;
    public static Integer complaintId;
    public static String personId;
    public static String statement;

    public static String fullName;
    public static String photo;

    public static String complaintTopic;

    public static Integer recordedBy;

    // reset form values
    public static void resetFormValues() {
        statementId = null;
        complaintId = null;
        personId = null;
        statement = null;
        fullName = null;
        photo = null;
        complaintTopic = null;
        recordedBy = null;
    }
}
