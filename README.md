# 🎓 Student Management System
### Java Swing / AWT Desktop Application

---

## 📁 Project Structure

```
studentmanagementsystem/
├── src/
│   └── com/student/app/studentmanagementsystem/
│       ├── StartApp.java                        ← Main entry point
│       │
│       ├── Admin/
│       │   ├── LoginFrame.java                  ← Login screen
│       │   ├── DashboardFrame.java              ← Main dashboard + sidebar
│       │   └── DataManager.java                 ← In-memory data store (singleton)
│       │
│       ├── student/
│       │   ├── Student.java                     ← Student model
│       │   └── StudentPanel.java                ← Student CRUD panel
│       │
│       └── staffs/
│           ├── Staff.java                       ← Staff model
│           └── StaffPanel.java                  ← Staff CRUD panel
│
├── nbproject/
│   ├── project.xml
│   └── project.properties
└── build.xml
```

---

## 🚀 How to Open in NetBeans

1. Open **NetBeans IDE**
2. Go to **File → Open Project**
3. Browse to the `studentmanagementsystem` folder
4. Click **Open Project**
5. Right-click the project → **Run** (or press F6)

---

## 🔐 Login Credentials

| Username | Password  |
|----------|-----------|
| `admin`  | `admin123` |

---

## ✨ Features

### Dashboard
- Live clock in sidebar
- Stat cards: Total Students, Total Staff, Courses, Departments
- Recent students quick-view table

### Student Management
- ➕ Add new student (ID auto-generated)
- ✏️ Edit student details
- 🗑️ Delete student
- 👁️ View full details
- 🔍 Search by name, ID, course, or email

### Staff Management
- ➕ Add new staff member
- ✏️ Edit staff details
- 🗑️ Delete staff
- 👁️ View full details
- 🔍 Search by name, ID, or department

### Reports
- Total counts summary
- Average student GPA
- Students grouped by course
- Staff grouped by department

---

## 📦 Fields Captured

### Student
- ID (auto), First Name, Last Name, Email, Phone
- Course, Gender, Date of Birth, Address, GPA

### Staff
- ID (auto), First Name, Last Name, Email, Phone
- Department, Role, Gender, Salary

---

## 🛠️ Requirements
- Java JDK 8 or higher
- NetBeans IDE (any version supporting Java SE)
- No external libraries needed — pure Java Swing/AWT
