package data.model;

public class Station {

    // station related details
    private Integer stationId;
    private String stationName;

    // station contact details
    private String phone;
    private String email;

    // station location/address details
    private String state;
    private String city;
    private String district;
    private String pinCode;

    // station other information
    private String status;

    /*=====================Getters and Setters=====================*/
    public Integer getStationId() {
        return stationId;
    }

    public void setStationId(Integer stationId) {
        this.stationId = stationId;
    }

    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    /*=====================Custom functions=====================*/
    // function to get full address in a single string
    public String getFullAddress() {
        StringBuilder sb = new StringBuilder();

        if (district != null && !district.isEmpty()) {
            sb.append(district).append(", ");
        }
        if (city != null && !city.isEmpty()) {
            sb.append(city).append(", ");
        }
        if (state != null && !state.isEmpty()) {
            sb.append(state).append(" - ");
        }
        if (pinCode != null && !pinCode.isEmpty()) {
            sb.append(pinCode);
        }

        return sb.toString().replaceAll(", $", "");
    }
}
