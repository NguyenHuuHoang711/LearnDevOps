package com.hoang.devops;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    
    // MySQL Database Configuration
    private static final String DB_URL = "jdbc:mysql://localhost:3306/devops_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "password";
    
    public static Connection getConnection() throws SQLException {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Establish and return connection
            return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
            throw new SQLException("Driver loading failed", e);
        }
    }
    
    // Test connection method
    public static void testConnection() {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("Successfully connected to MySQL Database!");
            }
        } catch (SQLException e) {
            System.err.println("Failed to connect to MySQL Database!");
            e.printStackTrace();
        }
    }
}
