package com.jdbc.dao;

import java.util.List;

import com.jdbc.custom_exception.StudentNotFoundException;
import com.jdbc.pojo.Student;

public interface StudentDao {
	    void addStudent(Student student);
	    List<Student> getAllStudents();
	    Student getStudentById(int id) throws StudentNotFoundException;
	    void updateStudent(Student student) throws StudentNotFoundException;
	    void deleteStudent(int id) throws StudentNotFoundException;
}
