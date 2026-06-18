package com.student.app.studentmanagementsystem.student;

public class Student {
    private String studentId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String course;
    private String gender;
    private String dob;
    private String address;
    private double gpa;

    public Student(String studentId, String firstName, String lastName,
                   String email, String phone, String course,
                   String gender, String dob, String address, double gpa) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.course = course;
        this.gender = gender;
        this.dob = dob;
        this.address = address;
        this.gpa = gpa;
    }

    // Getters
    public String getStudentId()  { return studentId; }
    public String getFirstName()  { return firstName; }
    public String getLastName()   { return lastName; }
    public String getFullName()   { return firstName + " " + lastName; }
    public String getEmail()      { return email; }
    public String getPhone()      { return phone; }
    public String getCourse()     { return course; }
    public String getGender()     { return gender; }
    public String getDob()        { return dob; }
    public String getAddress()    { return address; }
    public double getGpa()        { return gpa; }

    // Setters
    public void setFirstName(String firstName)   { this.firstName = firstName; }
    public void setLastName(String lastName)     { this.lastName = lastName; }
    public void setEmail(String email)           { this.email = email; }
    public void setPhone(String phone)           { this.phone = phone; }
    public void setCourse(String course)         { this.course = course; }
    public void setGender(String gender)         { this.gender = gender; }
    public void setDob(String dob)               { this.dob = dob; }
    public void setAddress(String address)       { this.address = address; }
    public void setGpa(double gpa)               { this.gpa = gpa; }

    public Object[] toTableRow() {
        return new Object[]{studentId, firstName, lastName, email, phone, course, gpa};
    }

    @Override
    public String toString() {
        return studentId + " - " + getFullName();
    }
}
