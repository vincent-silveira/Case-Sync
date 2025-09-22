package data.model;

import utility.database.DateUtil;

public class Officer {

    // officer related details
    private int officerId;
    private String personId;
    private int stationId;
    private String badgeNumber;
    private String rankName;
    private String dateOfJoining;

    // officer personal details
    private String photo;
    private String fullName;

    // station details
    private String stationName;

    // officer other information
    private boolean isOnDuty;
    private String status;

    /*=====================Getters and Setters=====================*/
    // officer related details
    public int getOfficerId() {
        return officerId;
    }

    public void setOfficerId(int officerId) {
        this.officerId = officerId;
    }

    public String getPersonId() {
        return personId;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    public int getStationId() {
        return stationId;
    }

    public void setStationId(int stationId) {
        this.stationId = stationId;
    }

    public String getBadgeNumber() {
        return badgeNumber;
    }

    public void setBadgeNumber(String badgeNumber) {
        this.badgeNumber = badgeNumber;
    }

    public String getRankName() {
        return rankName;
    }

    public void setRankName(String rankName) {
        this.rankName = rankName;
    }

    public String getDateOfJoining() {
        return dateOfJoining;
    }

    /*@test*/
    public java.sql.Date getFormattedDate() {
        String parsedDate = DateUtil.sqlDate(getDateOfJoining()).toString();
        return java.sql.Date.valueOf(parsedDate);
    }

    public void setDateOfJoining(String dateOfJoining) {
        this.dateOfJoining = dateOfJoining;
    }

    // officer personal details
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

    // station details
    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }

    // officer other information
    public boolean isIsOnDuty() {
        return isOnDuty;
    }

    public void setIsOnDuty(boolean isOnDuty) {
        this.isOnDuty = isOnDuty;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
