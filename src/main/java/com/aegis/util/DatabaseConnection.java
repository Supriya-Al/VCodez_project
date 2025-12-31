package com.aegis.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database Connection Utility Class
 * Manages MySQL database connections using connection pooling pattern
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */
public class DatabaseConnection {
    // Database configuration constants
    private static final String DB_URL = "jdbc:mysql://localhost:3306/aegis_gateway_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "Supriya*";
    private static final String DRIVER = "com.mysql.jdbc.Driver";
    
    // Static connection instance (simple connection pooling)
    private static Connection connection = null;
    
    /**
     * Get database connection
     * Creates a new connection if one doesn't exist or is closed
     * 
     * @return Connection object
     */
    public static Connection getConnection() {
        try {
            // Load MySQL JDBC driver
            Class.forName(DRIVER);
            
            // Create connection if it doesn't exist or is closed
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                System.out.println("Database connection established successfully.");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found: " + e.getMessage());
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Database connection error: " + e.getMessage());
            e.printStackTrace();
        }
        return connection;
    }
    
    /**
     * Close database connection
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed successfully.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing database connection: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Test database connection
     * Useful for debugging and initialization checks
     * 
     * @return true if connection is successful, false otherwise
     */
    public static boolean testConnection() {
        try {
            Connection conn = getConnection();
            if (conn != null && !conn.isClosed()) {
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Connection test failed: " + e.getMessage());
        }
        return false;
    }
}

