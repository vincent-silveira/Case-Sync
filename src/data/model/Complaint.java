package data.model;

public class Complaint {

    // complaint related details
    private Integer complaintId;
    private String complainantId;
    private String topic;
    private String type;
    private String description;

    // recorded details 
    private String dateRecorded;
    private String timeRecorded;
    private Integer recordedBy;
    private Integer stationId;

    // complainant details
    private String complainantPhoto;
    private String complainantName;

    // recorded by  details
    private String recordedByPhoto;
    private String recordedByName;

    // station related details
    private String stationName;

    // complaint other details
    private String status;

    /*=====================Getters and Setters=====================*/
    public Integer getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(Integer complaintId) {
        this.complaintId = complaintId;
    }

    public String getComplainantId() {
        return complainantId;
    }

    public void setComplainantId(String complainantId) {
        this.complainantId = complainantId;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDateRecorded() {
        return dateRecorded;
    }

    public void setDateRecorded(String dateRecorded) {
        this.dateRecorded = dateRecorded;
    }

    public String getTimeRecorded() {
        return timeRecorded;
    }

    public void setTimeRecorded(String timeRecorded) {
        this.timeRecorded = timeRecorded;
    }

    public Integer getRecordedBy() {
        return recordedBy;
    }

    public void setRecordedBy(Integer recordedBy) {
        this.recordedBy = recordedBy;
    }

    public Integer getStationId() {
        return stationId;
    }

    public void setStationId(Integer stationId) {
        this.stationId = stationId;
    }

    public String getComplainantPhoto() {
        return complainantPhoto;
    }

    public void setComplainantPhoto(String complainantPhoto) {
        this.complainantPhoto = complainantPhoto;
    }

    public String getComplainantName() {
        return complainantName;
    }

    public void setComplainantName(String complainantName) {
        this.complainantName = complainantName;
    }

    public String getRecordedByPhoto() {
        return recordedByPhoto;
    }

    public void setRecordedByPhoto(String recordedByPhoto) {
        this.recordedByPhoto = recordedByPhoto;
    }

    public String getRecordedByName() {
        return recordedByName;
    }

    public void setRecordedByName(String recordedByName) {
        this.recordedByName = recordedByName;
    }

    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
