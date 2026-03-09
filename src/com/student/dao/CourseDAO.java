package com.student.dao;

import com.student.db.DBConnection;
import com.student.model.Course;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    public void addCourse(Course course) {
        String sql = "INSERT INTO courses (course_name, course_description) VALUES (?, ?)";
        try {
            PreparedStatement ps = DBConnection.get().prepareStatement(sql);
            ps.setString(1, course.getCourseName());
            ps.setString(2, course.getCourseDescription());
            ps.executeUpdate();
            System.out.println("Course added successfully!");
        } catch (SQLException e) {
            if (e.getSQLState().equals("23505")) {
                System.out.println("Error: A course with that name already exists.");
            } else {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    public List<Course> getAllCourses() {
        String sql = "SELECT * FROM courses ORDER BY id";
        List<Course> list = new ArrayList<>();
        try {
            Statement st = DBConnection.get().createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Course c = new Course(
                        rs.getInt   ("id"),
                        rs.getString("course_name"),
                        rs.getString("course_description")
                );
                list.add(c);
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return list;
    }

    public Course getCourseById(int id) {
        String sql = "SELECT * FROM courses WHERE id = ?";
        try {
            PreparedStatement ps = DBConnection.get().prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Course(
                        rs.getInt   ("id"),
                        rs.getString("course_name"),
                        rs.getString("course_description")
                );
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return null;
    }

    public void updateCourse(Course course) {
        String sql = "UPDATE courses SET course_name=?, course_description=? WHERE id=?";
        try {
            PreparedStatement ps = DBConnection.get().prepareStatement(sql);
            ps.setString(1, course.getCourseName());
            ps.setString(2, course.getCourseDescription());
            ps.setInt   (3, course.getId());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Course updated successfully!");
            } else {
                System.out.println("No course found with that ID.");
            }
        } catch (SQLException e) {
            if (e.getSQLState().equals("23505")) {
                System.out.println("Error: A course with that name already exists.");
            } else {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    public void deleteCourse(int id) {
        String sql = "DELETE FROM courses WHERE id = ?";
        try {
            PreparedStatement ps = DBConnection.get().prepareStatement(sql);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Course deleted successfully!");
            } else {
                System.out.println("No course found with that ID.");
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}