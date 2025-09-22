//package data.model;
//
//public class Person {
//
//    private String personId;
//    private String panCard;
//    private String firstName;
//    private String middleName;
//    private String lastName;
//    private String gender;
//    private String dateOfBirth;
//    private String phone;
//    private String email;
//    private String photo;
//
//    // Constructor -> empty constructor
//    public Person() {}
//    
//    // Constructor -> person id, first name, middle name, last name
//    public Person(String personId, String firstName, String middleName, String lastName) {
//        this.personId = personId;
//        this.firstName = firstName;
//        this.middleName = middleName;
//        this.lastName = lastName;
//    }
//
//    // Setters and Getters
//    public String getPersonId() {
//        return personId;
//    }
//
//    public void setPersonId(String personId) {
//        this.personId = personId;
//    }
//
//    public String getPanCard() {
//        return panCard;
//    }
//
//    public void setPanCard(String panCard) {
//        this.panCard = panCard;
//    }
//
//    public String getFirstName() {
//        return firstName;
//    }
//
//    public void setFirstName(String firstName) {
//        this.firstName = firstName;
//    }
//
//    public String getMiddleName() {
//        return middleName;
//    }
//
//    public void setMiddleName(String middleName) {
//        this.middleName = middleName;
//    }
//
//    public String getLastName() {
//        return lastName;
//    }
//
//    public void setLastName(String lastName) {
//        this.lastName = lastName;
//    }
//
//    public String getGender() {
//        return gender;
//    }
//
//    public void setGender(String gender) {
//        this.gender = gender;
//    }
//
//    public String getDateOfBirth() {
//        return dateOfBirth;
//    }
//
//    public void setDateOfBirth(String dateOfBirth) {
//        this.dateOfBirth = dateOfBirth;
//    }
//
//    public String getPhone() {
//        return phone;
//    }
//
//    public void setPhone(String phone) {
//        this.phone = phone;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public String getPhoto() {
//        return photo;
//    }
//
//    public void setPhoto(String photo) {
//        this.photo = photo;
//    }
//
//    // Function to get full name
//    public String getFullName() {
//        String fullName = (middleName == null || middleName.isEmpty()) ? firstName + " " + lastName : firstName + " " + middleName + " " + lastName;
//        return fullName;
//    }
//    
//    public String getFullName(String firstName, String middleName, String lastName) {
//        String fullName = (middleName == null || middleName.isEmpty()) ? firstName + " " + lastName : firstName + " " + middleName + " " + lastName;
//        return fullName;
//    }
//    
//    // Function to get full name + person id
//     public String getFullNameWithId() {
//        return getFullName() + " - " + personId;
//    }
//    
//    // Function to get full name + person id
//     public String getFullNameWithId(String fullName, String personId) {
//        return fullName + " ( " + personId + " )" ;
//    }
//}
