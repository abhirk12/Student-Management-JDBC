# 🎓 Student Management System (JDBC + DAO + Service Layer)

A **menu-driven Student Management System** developed using **Java**, **JDBC**, **MySQL**, **DAO Design Pattern**, and a **Service Layer**.

This project demonstrates **CRUD (Create, Read, Update, Delete)** operations while following **Object-Oriented Programming (OOP)** concepts, **SOLID principles**, and proper **exception handling**.

---

## 🚀 Tech Stack

| Technology         | Used                  |
| ------------------ | --------------------- |
| Java               | JDK 8+                |
| JDBC               | Database Connectivity |
| MySQL              | Database              |
| DAO Pattern        | Data Access Layer     |
| Service Layer      | Business Logic        |
| Exception Handling | Custom Exceptions     |
| Eclipse / IntelliJ | IDE                   |

---

# 📂 Project Structure

```text
src
└── main
    └── java
        └── com
            └── jdbc
                ├── main
                │   └── StudentManagement.java
                │
                ├── pojo
                │   └── Student.java
                │
                ├── dao
                │   ├── StudentDao.java
                │   └── StudentDaoImpl.java
                │
                ├── service
                │   ├── StudentService.java
                │   └── StudentServiceImpl.java
                │
                ├── utils
                │   └── DBConnection.java
                │
                └── custom_exception
                    ├── StudentException.java
                    ├── StudentNotFoundException.java
                    └── DatabaseConnectionException.java
```

---

# ✨ Features

* ✅ Add New Student
* ✅ View All Students
* ✅ Search Student by ID
* ✅ Update Student Details
* ✅ Delete Student
* ✅ DAO Design Pattern
* ✅ Service Layer
* ✅ JDBC Database Connectivity
* ✅ Custom Exception Handling
* ✅ Follows SOLID Principles

---

# 🗃️ Database Schema

```sql
CREATE DATABASE studentdb;

--- Set Up the Database
Open MySQL and run the provided SQL script (studentdb.sql).
This will:
    Create the database studentdb
    Create tables: students
    Insert sample data

---

# ⚙️ Configuration

Open

```text
DBConnection.java
```

Update your database credentials.

```java
private static final String URL = "jdbc:mysql://localhost:3306/studentdb";
private static final String USERNAME = "root";
private static final String PASSWORD = "your_password"; // hence your_password = your mysql database password
```

---

# ▶️ Run the Project

### 1. Clone Repository

```bash
git clone https://github.com/yourusername/StudentManagementSystem.git
```

### 2. Create Database

```bash
mysql -u root -p < studentdb.sql
```

### 3. Open Project

Import into Eclipse or IntelliJ.

### 4. Run

Execute

```text
StudentManagement.java
```

---

# 📋 Menu

```text
========= Student Management =========

1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
```

---

# 🧱 Design Pattern

```text
Presentation Layer
        │
        ▼
Service Layer
        │
        ▼
DAO Layer
        │
        ▼
MySQL Database
```

---

# 📌 Learning Outcomes

* JDBC Programming
* DAO Pattern
* Service Layer Architecture
* Exception Handling
* MySQL Connectivity
* CRUD Operations
* SOLID Principles
* Clean Code Practices

---

# 👨‍💻 Author

**Abhijeet Rajendra Kulkarni**
* 🎓 B.Tech. Mechanical Engineering
* 🏫 Vishwakarma Institute of Information Technology (VIIT), Pune
* 💻 PG-DAC (Advanced Computing), Sunbeam Institute, Pune

