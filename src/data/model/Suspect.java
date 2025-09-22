package data.model;

public class Suspect {

    // suspect related details
    private Integer suspectId;
    private Integer complaintId;
    private String personId;

    // suspect personal details
    private String photo;
    private String fullName;

    // complaint details
    private String complaintTopic;
    private String complaintType;

    /*=====================Getters and Setters=====================*/
    public Integer getSuspectId() {
        return suspectId;
    }

    public void setSuspectId(Integer suspectId) {
        this.suspectId = suspectId;
    }

    public Integer getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(Integer complaintId) {
        this.complaintId = complaintId;
    }

    public String getPersonId() {
        return personId;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getComplaintTopic() {
        return complaintTopic;
    }

    public void setComplaintTopic(String complaintTopic) {
        this.complaintTopic = complaintTopic;
    }

    public String getComplaintType() {
        return complaintType;
    }

    public void setComplaintType(String complaintType) {
        this.complaintType = complaintType;
    }
}
