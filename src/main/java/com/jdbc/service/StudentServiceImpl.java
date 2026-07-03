package com.jdbc.service;

import com.jdbc.dao.StudentDao;
import com.jdbc.dao.StudentDaoImpl;
import com.jdbc.pojo.Student;
import com.jdbc.custom_exception.StudentNotFoundException;
import com.jdbc.custom_exception.DatabaseConnectionException;

import java.util.List;

public class StudentServiceImpl implements StudentService {
    private StudentDao dao;

    public StudentServiceImpl() throws DatabaseConnectionException {
        this.dao = new StudentDaoImpl();
    }

    @Override
    public void addStudent(Student student) {
        dao.addStudent(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return dao.getAllStudents();
    }

    @Override
    public Student getStudentById(int id) throws StudentNotFoundException {
        return dao.getStudentById(id);
    }

    @Override
    public void updateStudent(Student student) throws StudentNotFoundException {
        dao.updateStudent(student);
    }

    @Override
    public void deleteStudent(int id) throws StudentNotFoundException {
        dao.deleteStudent(id);
    }
}
