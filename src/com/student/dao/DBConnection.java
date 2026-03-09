package com.student.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

    public class DBConnection {

        private static final String URL      = "jdbc:postgresql://localhost:5432/student_db";
        private static final String USER     = "postgres";
        private static final String PASSWORD = "your_password";

        private static Connection connection;

        public static Connection get() {
            try {
                if (connection == null || connection.isClosed()) {
                    connection = DriverManager.getConnection(URL, USER, PASSWORD);
                    System.out.println("Connected to database!");
                }
            } catch (SQLException e) {
                System.out.println("ERROR: Could not connect to database.");
                System.out.println("Details: " + e.getMessage());
                System.exit(1);
            }
            return connection;
        }

        public static void close() {
            try {
                if (connection != null && !connection.isClosed()) {
                    connection.close();
                    System.out.println("Database connection closed.");
                }
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e.getMessage());
            }
        }

    }

