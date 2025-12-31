package com.aegis.dao;

import com.aegis.model.ActivityLog;
import com.aegis.util.DatabaseConnection;
import com.aegis.util.SecurityUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Activity Log Data Access Object (DAO)
 * Handles all database operations related to activity logs
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */
public class ActivityLogDAO {
    
    /**
     * Create activity log entry
     * 
     * @param log ActivityLog object
     * @return true if successful
     */
    public boolean createLog(ActivityLog log) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO activity_logs (user_id, username, action, action_type, " +
                        "description, ip_address, user_agent, status) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            
            pstmt = conn.prepareStatement(sql);
            pstmt.setObject(1, log.getUserId(), Types.INTEGER);
            pstmt.setString(2, SecurityUtil.escapeSQL(log.getUsername()));
            pstmt.setString(3, SecurityUtil.escapeSQL(log.getAction()));
            pstmt.setString(4, log.getActionType());
            pstmt.setString(5, SecurityUtil.escapeSQL(log.getDescription()));
            pstmt.setString(6, log.getIpAddress());
            pstmt.setString(7, log.getUserAgent());
            pstmt.setString(8, log.getStatus());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error creating activity log: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeResources(conn, pstmt, null);
        }
    }
    
    /**
     * Get all activity logs
     * 
     * @return List of all activity logs
     */
    public List<ActivityLog> getAllLogs() {
        List<ActivityLog> logs = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM activity_logs ORDER BY log_time DESC LIMIT 1000";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                logs.add(mapResultSetToLog(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting all logs: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        
        return logs;
    }
    
    /**
     * Get logs by user ID
     * 
     * @param userId User ID
     * @return List of activity logs
     */
    public List<ActivityLog> getLogsByUserId(int userId) {
        List<ActivityLog> logs = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM activity_logs WHERE user_id = ? ORDER BY log_time DESC";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                logs.add(mapResultSetToLog(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting logs by user ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        
        return logs;
    }
    
    /**
     * Get logs by action type
     * 
     * @param actionType Action type (LOGIN, LOGOUT, SEND_MESSAGE, etc.)
     * @return List of activity logs
     */
    public List<ActivityLog> getLogsByActionType(String actionType) {
        List<ActivityLog> logs = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM activity_logs WHERE action_type = ? ORDER BY log_time DESC";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, actionType);
            
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                logs.add(mapResultSetToLog(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting logs by action type: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        
        return logs;
    }
    
    /**
     * Get recent logs (last N records)
     * 
     * @param limit Number of records to retrieve
     * @return List of recent activity logs
     */
    public List<ActivityLog> getRecentLogs(int limit) {
        List<ActivityLog> logs = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM activity_logs ORDER BY log_time DESC LIMIT ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, limit);
            
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                logs.add(mapResultSetToLog(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting recent logs: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        
        return logs;
    }
    
    /**
     * Map ResultSet to ActivityLog object
     */
    private ActivityLog mapResultSetToLog(ResultSet rs) throws SQLException {
        ActivityLog log = new ActivityLog();
        log.setLogId(rs.getInt("log_id"));
        
        Integer userId = rs.getObject("user_id", Integer.class);
        log.setUserId(userId);
        
        log.setUsername(rs.getString("username"));
        log.setAction(rs.getString("action"));
        log.setActionType(rs.getString("action_type"));
        log.setDescription(rs.getString("description"));
        log.setIpAddress(rs.getString("ip_address"));
        log.setUserAgent(rs.getString("user_agent"));
        log.setStatus(rs.getString("status"));
        // Handle DATETIME column - convert to Date
        java.sql.Timestamp logTime = rs.getTimestamp("log_time");
        log.setLogTime(logTime != null ? new java.util.Date(logTime.getTime()) : null);
        return log;
    }
    
    /**
     * Close database resources
     */
    private void closeResources(Connection conn, PreparedStatement pstmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
        } catch (SQLException e) {
            System.err.println("Error closing resources: " + e.getMessage());
        }
    }
}

