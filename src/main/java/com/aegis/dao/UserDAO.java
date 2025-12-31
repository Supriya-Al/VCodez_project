package com.aegis.dao;

import com.aegis.model.User;
import com.aegis.util.DatabaseConnection;
import com.aegis.util.SecurityUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * User Data Access Object (DAO)
 * Handles all database operations related to users
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */
public class UserDAO {
    
    /**
     * Authenticate user login
     * 
     * @param username Username
     * @param password Plain text password
     * @return User object if authentication successful, null otherwise
     */
    public User authenticate(String username, String password) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            
            // Hash the password for comparison
            String hashedPassword = SecurityUtil.hashPassword(password);
            
            String sql = "SELECT * FROM users WHERE username = ? AND password = ? AND is_active = TRUE";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, SecurityUtil.escapeSQL(username));
            pstmt.setString(2, hashedPassword);
            
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                User user = mapResultSetToUser(rs);
                
                // Update last login timestamp
                updateLastLogin(user.getUserId());
                
                return user;
            }
        } catch (SQLException e) {
            System.err.println("Error authenticating user: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        
        return null;
    }
    
    /**
     * Get user by username
     * 
     * @param username Username
     * @return User object or null if not found
     */
    public User getUserByUsername(String username) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM users WHERE username = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, SecurityUtil.escapeSQL(username));
            
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToUser(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting user by username: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        
        return null;
    }
    
    /**
     * Get user by ID
     * 
     * @param userId User ID
     * @return User object or null if not found
     */
    public User getUserById(int userId) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM users WHERE user_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToUser(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting user by ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        
        return null;
    }
    
    /**
     * Get all users
     * 
     * @return List of all users
     */
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM users ORDER BY created_at DESC";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                users.add(mapResultSetToUser(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting all users: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        
        return users;
    }
    
    /**
     * Get users by role
     * 
     * @param role User role (ADMIN, TOP_LEVEL, MID_LEVEL, BOTTOM_LEVEL)
     * @return List of users with specified role
     */
    public List<User> getUsersByRole(String role) {
        List<User> users = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM users WHERE role = ? AND is_active = TRUE ORDER BY full_name";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, role);
            
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                users.add(mapResultSetToUser(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting users by role: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        
        return users;
    }
    
    /**
     * Create new user
     * 
     * @param user User object to create
     * @return true if successful
     */
    public boolean createUser(User user) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO users (username, password, email, full_name, user_rank, role, is_active) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?)";
            
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, SecurityUtil.escapeSQL(user.getUsername()));
            pstmt.setString(2, SecurityUtil.hashPassword(user.getPassword()));
            pstmt.setString(3, SecurityUtil.escapeSQL(user.getEmail()));
            pstmt.setString(4, SecurityUtil.escapeSQL(user.getFullName()));
            pstmt.setString(5, SecurityUtil.escapeSQL(user.getUserRank()));
            pstmt.setString(6, user.getRole());
            pstmt.setBoolean(7, user.isActive());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error creating user: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeResources(conn, pstmt, null);
        }
    }
    
    /**
     * Update last login timestamp
     * 
     * @param userId User ID
     */
    private void updateLastLogin(int userId) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "UPDATE users SET last_login = NOW() WHERE user_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error updating last login: " + e.getMessage());
        } finally {
            closeResources(conn, pstmt, null);
        }
    }
    
    /**
     * Map ResultSet to User object
     * 
     * @param rs ResultSet
     * @return User object
     */
    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        User user = new User();
        user.setUserId(rs.getInt("user_id"));
        user.setUsername(rs.getString("username"));
        user.setPassword(rs.getString("password")); // Hashed password
        user.setEmail(rs.getString("email"));
        user.setFullName(rs.getString("full_name"));
        user.setUserRank(rs.getString("user_rank"));
        user.setRole(rs.getString("role"));
        user.setActive(rs.getBoolean("is_active"));
        // Handle DATETIME columns - convert to Timestamp
        java.sql.Timestamp createdAt = rs.getTimestamp("created_at");
        java.sql.Timestamp lastLogin = rs.getTimestamp("last_login");
        user.setCreatedAt(createdAt);
        user.setLastLogin(lastLogin);
        // updated_at removed from schema, so not setting it
        return user;
    }
    
    /**
     * Close database resources
     */
    private void closeResources(Connection conn, PreparedStatement pstmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            // Note: Connection is kept open for connection pooling
        } catch (SQLException e) {
            System.err.println("Error closing resources: " + e.getMessage());
        }
    }
}

