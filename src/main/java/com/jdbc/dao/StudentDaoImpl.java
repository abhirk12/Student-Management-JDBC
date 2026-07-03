package com.jdbc.dao;

import com.jdbc.pojo.Student;
import com.jdbc.utils.DBConnection;
import com.jdbc.custom_exception.StudentNotFoundException;
import com.jdbc.custom_exception.DatabaseConnectionException;

import java.sql.*;
import java.util.*;

public class StudentDaoImpl implements StudentDao {
    private Connection con;

    public StudentDaoImpl() throws DatabaseConnectionException {
        this.con = DBConnection.getConnection();
        if (this.con == null) {
            throw new DatabaseConnectionException("Failed to establish database connection.");
        }
    }

    @Override
    public void addStudent(Student student) {
        String sql = "INSERT INTO students(name, course, marks) VALUES(?,?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, student.getName());
            ps.setString(2, student.getCourse());
            ps.setInt(3, student.getMarks());
            ps.executeUpdate();
            System.out.println("Student added successfully!");
        } catch (SQLException e) {
            System.err.println("Error adding student: " + e.getMessage());
        }
    }

    @Override
    public Student getStudentById(int id) throws StudentNotFoundException {
        String sql = "SELECT * FROM students WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("course"),
                    rs.getInt("marks"));
            } else {
                throw new StudentNotFoundException("No student found with ID " + id);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching student: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void updateStudent(Student student) throws StudentNotFoundException {
        String sql = "UPDATE students SET name=?, course=?, marks=? WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, student.getName());
            ps.setString(2, student.getCourse());
            ps.setInt(3, student.getMarks());
            ps.setInt(4, student.getId());
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new StudentNotFoundException("No student found with ID " + student.getId());
            }
            System.out.println("Student updated successfully!");
        } catch (SQLException e) {
            System.err.println("Error updating student: " + e.getMessage());
        }
    }

    @Override
    public void deleteStudent(int id) throws StudentNotFoundException {
        String sql = "DELETE FROM students WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new StudentNotFoundException("⚠️ No student found with ID " + id);
            }
        } catch (SQLException e) {
            System.err.println("Error deleting student: " + e.getMessage());
        }
    }

    @Override
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("course"),
                    rs.getInt("marks")));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching students: " + e.getMessage());
        }
        return list;
    }
}
