package edu.cit.sevilla.hellosummer.dto;

public class StudentRegisterRequest {
    private String firstName;
    private String lastName;
    private String middleName;

    private String password;

    public StudentRegisterRequest() {
    }

    public StudentRegisterRequest(String firstName, String lastName, String middleName, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;
        this.password = password;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
