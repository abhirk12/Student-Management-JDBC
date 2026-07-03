# Student Management System (JDBC + DAO + Service Layer)

## Overview
This is a **menu-driven Student Management System** built using **Java, JDBC, DAO pattern, and a Service Layer**.  
It demonstrates CRUD operations (Create, Read, Update, Delete) with proper exception handling and SOLID principles.

## Project Structure

src/main/java/
├── com.jdbc.main.StudentManagement.java
├── com.jdbc.pojo.Student.java
├── com.jdbc.dao.StudentDao.java
├── com.jdbc.dao.StudentDaoImpl.java
├── com.jdbc.service.StudentService.java
├── com.jdbc.service.StudentServiceImpl.java
├── com.jdbc.utils.DBConnection.java
├── com.jdbc.custom_exception.StudentException.java
├── com.jdbc.custom_exception.StudentNotFoundException.java
├── com.jdbc.custom_exception.DatabaseConnectionException.java



## ⚙️ Features
- Add new student
- View all students
- Update student details
- Delete student by ID
- Search student by ID
- Robust exception handling (`StudentNotFoundException`, `DatabaseConnectionException`)
- Service layer for business logic
- Follows **SOLID principles**

## 🗄️ Database Setup
Update DB credentials inside DBConnection.java

Run the SQL script provided in `studentdb.sql` to create the database and table.

```bash
mysql -u root -p < studentdb.sql

Build and run the project:
Run StudentManagement.java as a Java application.


Author
Abhijeet Rajendra Kulkarni
B.Tech. Mechanical Engineering, VIIT, Pune
CDAC Advanced Computing (Sunbeam, Pune)