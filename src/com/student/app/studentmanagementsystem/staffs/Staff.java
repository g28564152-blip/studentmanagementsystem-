package com.student.app.studentmanagementsystem.staffs;

public class Staff {
    private String staffId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String department;
    private String role;
    private String gender;
    private double salary;

    public Staff(String staffId, String firstName, String lastName,
                 String email, String phone, String department,
                 String role, String gender, double salary) {
        this.staffId = staffId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.role = role;
        this.gender = gender;
        this.salary = salary;
    }

    // Getters
    public String getStaffId()    { return staffId; }
    public String getFirstName()  { return firstName; }
    public String getLastName()   { return lastName; }
    public String getFullName()   { return firstName + " " + lastName; }
    public String getEmail()      { return email; }
    public String getPhone()      { return phone; }
    public String getDepartment() { return department; }
    public String getRole()       { return role; }
    public String getGender()     { return gender; }
    public double getSalary()     { return salary; }

    // Setters
    public void setFirstName(String firstName)     { this.firstName = firstName; }
    public void setLastName(String lastName)       { this.lastName = lastName; }
    public void setEmail(String email)             { this.email = email; }
    public void setPhone(String phone)             { this.phone = phone; }
    public void setDepartment(String department)   { this.department = department; }
    public void setRole(String role)               { this.role = role; }
    public void setGender(String gender)           { this.gender = gender; }
    public void setSalary(double salary)           { this.salary = salary; }

    public Object[] toTableRow() {
        return new Object[]{staffId, firstName, lastName, email, phone, department, role, salary};
    }
}
