package com.student.app.studentmanagementsystem.Admin;

import com.student.app.studentmanagementsystem.student.Student;
import com.student.app.studentmanagementsystem.staffs.Staff;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private static DataManager instance;
    private List<Student> students = new ArrayList<>();
    private List<Staff> staffList = new ArrayList<>();
    private int studentCounter = 1000;
    private int staffCounter = 200;

    private DataManager() {
        loadSampleData();
    }

    public static DataManager getInstance() {
        if (instance == null) instance = new DataManager();
        return instance;
    }

    private void loadSampleData() {
        // Sample Students
        students.add(new Student("S1001","Alice","Johnson","alice@email.com","555-1001","Computer Science","Female","2002-03-15","123 Main St",3.8));
        students.add(new Student("S1002","Bob","Smith","bob@email.com","555-1002","Mathematics","Male","2001-07-22","456 Oak Ave",3.5));
        students.add(new Student("S1003","Carol","Davis","carol@email.com","555-1003","Physics","Female","2003-01-10","789 Pine Rd",3.9));
        students.add(new Student("S1004","David","Wilson","david@email.com","555-1004","Engineering","Male","2002-11-05","321 Elm St",3.2));
        students.add(new Student("S1005","Emma","Brown","emma@email.com","555-1005","Biology","Female","2001-09-18","654 Maple Dr",3.7));

        // Sample Staff
        staffList.add(new Staff("T201","Dr. James","Carter","jcarter@school.edu","555-2001","Computer Science","Professor","Male",85000));
        staffList.add(new Staff("T202","Prof. Linda","Martinez","lmartinez@school.edu","555-2002","Mathematics","Associate Professor","Female",75000));
        staffList.add(new Staff("T203","Mr. Robert","Taylor","rtaylor@school.edu","555-2003","Administration","Registrar","Male",55000));
        staffList.add(new Staff("T204","Ms. Susan","Anderson","sanderson@school.edu","555-2004","Physics","Lecturer","Female",65000));
    }

    // ─── Student CRUD ───────────────────────────────────────────────────────────
    public List<Student> getStudents()         { return students; }

    public String generateStudentId() {
        return "S" + (++studentCounter);
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public boolean updateStudent(String id, Student updated) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId().equals(id)) {
                students.set(i, updated);
                return true;
            }
        }
        return false;
    }

    public boolean deleteStudent(String id) {
        return students.removeIf(s -> s.getStudentId().equals(id));
    }

    public Student findStudentById(String id) {
        return students.stream().filter(s -> s.getStudentId().equals(id)).findFirst().orElse(null);
    }

    public List<Student> searchStudents(String query) {
        List<Student> result = new ArrayList<>();
        String q = query.toLowerCase();
        for (Student s : students) {
            if (s.getStudentId().toLowerCase().contains(q)
                    || s.getFullName().toLowerCase().contains(q)
                    || s.getCourse().toLowerCase().contains(q)
                    || s.getEmail().toLowerCase().contains(q)) {
                result.add(s);
            }
        }
        return result;
    }

    // ─── Staff CRUD ─────────────────────────────────────────────────────────────
    public List<Staff> getStaffList()          { return staffList; }

    public String generateStaffId() {
        return "T" + (++staffCounter);
    }

    public void addStaff(Staff t) {
        staffList.add(t);
    }

    public boolean updateStaff(String id, Staff updated) {
        for (int i = 0; i < staffList.size(); i++) {
            if (staffList.get(i).getStaffId().equals(id)) {
                staffList.set(i, updated);
                return true;
            }
        }
        return false;
    }

    public boolean deleteStaff(String id) {
        return staffList.removeIf(t -> t.getStaffId().equals(id));
    }

    public Staff findStaffById(String id) {
        return staffList.stream().filter(t -> t.getStaffId().equals(id)).findFirst().orElse(null);
    }

    public List<Staff> searchStaff(String query) {
        List<Staff> result = new ArrayList<>();
        String q = query.toLowerCase();
        for (Staff t : staffList) {
            if (t.getStaffId().toLowerCase().contains(q)
                    || t.getFullName().toLowerCase().contains(q)
                    || t.getDepartment().toLowerCase().contains(q)) {
                result.add(t);
            }
        }
        return result;
    }
}
