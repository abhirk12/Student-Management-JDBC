package com.jdbc.service;

import com.jdbc.pojo.Student;
import com.jdbc.custom_exception.StudentNotFoundException;
import java.util.List;

public interface StudentService {
    void addStudent(Student student);
    List<Student> getAllStudents();
    Student getStudentById(int id) throws StudentNotFoundException;
    void updateStudent(Student student) throws StudentNotFoundException;
    void deleteStudent(int id) throws StudentNotFoundException;
}
