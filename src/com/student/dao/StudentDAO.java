package com.student.dao;

import com.student.db.DBConnection;
import com.student.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public void addStudent(Student student) {
        String sql = "INSERT INTO students (first_name, last_name, email, date_of_birth) "
                + "VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement ps = DBConnection.get().prepareStatement(sql);
            ps.setString(1, student.getFirstName());
            ps.setString(2, student.getLastName());
            ps.setString(3, student.getEmail());
            ps.setDate  (4, Date.valueOf(student.getDateOfBirth()));
            ps.executeUpdate();
            System.out.println("Student added successfully!");
        } catch (SQLException e) {
            if (e.getSQLState().equals("23505")) {
                System.out.println("Error: That email is already taken.");
            } else {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    public List<Student> getAllStudents() {
        String sql = "SELECT * FROM students ORDER BY id";
        List<Student> list = new ArrayList<>();
        try {
            Statement st = DBConnection.get().createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Student s = new Student(
                        rs.getInt   ("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getDate  ("date_of_birth").toString()
                );
                list.add(s);
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return list;
    }

    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        try {
            PreparedStatement ps = DBConnection.get().prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Student(
                        rs.getInt   ("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getDate  ("date_of_birth").toString()
                );
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return null;
    }

    public void updateStudent(Student student) {
        String sql = "UPDATE students SET first_name=?, last_name=?, email=?, date_of_birth=? "
                + "WHERE id=?";
        try {
            PreparedStatement ps = DBConnection.get().prepareStatement(sql);
            ps.setString(1, student.getFirstName());
            ps.setString(2, student.getLastName());
            ps.setString(3, student.getEmail());
            ps.setDate  (4, Date.valueOf(student.getDateOfBirth()));
            ps.setInt   (5, student.getId());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("No student found with that ID.");
            }
        } catch (SQLException e) {
            if (e.getSQLState().equals("23505")) {
                System.out.println("Error: That email is already taken.");
            } else {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try {
            PreparedStatement ps = DBConnection.get().prepareStatement(sql);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("No student found with that ID.");
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}