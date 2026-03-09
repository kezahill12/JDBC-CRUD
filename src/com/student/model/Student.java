package com.student.model;

public class Student {

    private int    id;
    private String firstName;
    private String lastName;
    private String email;
    private String dateOfBirth;

    public Student(String firstName, String lastName, String email, String dateOfBirth) {
        this.firstName   = firstName;
        this.lastName    = lastName;
        this.email       = email;
        this.dateOfBirth = dateOfBirth;
    }

    public Student(int id, String firstName, String lastName, String email, String dateOfBirth) {
        this.id          = id;
        this.firstName   = firstName;
        this.lastName    = lastName;
        this.email       = email;
        this.dateOfBirth = dateOfBirth;
    }

    public int    getId()          { return id; }
    public String getFirstName()   { return firstName; }
    public String getLastName()    { return lastName; }
    public String getEmail()       { return email; }
    public String getDateOfBirth() { return dateOfBirth; }

    public void setFirstName(String firstName)     { this.firstName = firstName; }
    public void setLastName(String lastName)       { this.lastName = lastName; }
    public void setEmail(String email)             { this.email = email; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + firstName + " " + lastName
                + " | Email: " + email + " | DOB: " + dateOfBirth;
    }
}