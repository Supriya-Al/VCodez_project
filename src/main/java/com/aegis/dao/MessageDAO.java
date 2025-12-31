package com.aegis.dao;

import com.aegis.model.Message;
import com.aegis.util.DatabaseConnection;
import com.aegis.util.SecurityUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Message Data Access Object (DAO)
 * Handles all database operations related to messages
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */
public class MessageDAO {
    
    /**
     * Create new message
     * 
     * @param message Message object to create
     * @return true if successful
     */
    public boolean createMessage(Message message) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            
            // Encrypt message content
            String encryptedContent = SecurityUtil.encrypt(message.getContent());
            String encryptionKey = SecurityUtil.generateToken();
            
            String sql = "INSERT INTO messages (sender_id, sender_name, sender_role, recipient_role, " +
                        "subject, content, encrypted_content, message_type, priority, is_encrypted, encryption_key) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, message.getSenderId());
            pstmt.setString(2, SecurityUtil.escapeSQL(message.getSenderName()));
            pstmt.setString(3, message.getSenderRole());
            pstmt.setString(4, message.getRecipientRole());
            pstmt.setString(5, SecurityUtil.sanitizeInput(message.getSubject()));
            pstmt.setString(6, SecurityUtil.sanitizeInput(message.getContent()));
            pstmt.setString(7, encryptedContent);
            pstmt.setString(8, message.getMessageType());
            pstmt.setString(9, message.getPriority());
            pstmt.setBoolean(10, message.isEncrypted());
            pstmt.setString(11, encryptionKey);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error creating message: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeResources(conn, pstmt, null);
        }
    }
    
    /**
     * Get all messages for a user based on their role
     * 
     * @param userRole User's role
     * @return List of messages
     */
    public List<Message> getMessagesByRole(String userRole) {
        List<Message> messages = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM messages WHERE recipient_role = ? OR recipient_role = 'ALL' " +
                        "ORDER BY sent_time DESC";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, userRole);
            
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                messages.add(mapResultSetToMessage(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting messages by role: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        
        return messages;
    }
    
    /**
     * Get all messages (for admin)
     * 
     * @return List of all messages
     */
    public List<Message> getAllMessages() {
        List<Message> messages = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM messages ORDER BY sent_time DESC";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                messages.add(mapResultSetToMessage(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting all messages: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        
        return messages;
    }
    
    /**
     * Get message by ID
     * 
     * @param messageId Message ID
     * @return Message object or null
     */
    public Message getMessageById(int messageId) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM messages WHERE message_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, messageId);
            
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToMessage(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error getting message by ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        
        return null;
    }
    
    /**
     * Update message status
     * 
     * @param messageId Message ID
     * @param status New status (SENT, DELIVERED, READ)
     * @return true if successful
     */
    public boolean updateMessageStatus(int messageId, String status) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "UPDATE messages SET status = ?, delivered_time = NOW() WHERE message_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, status);
            pstmt.setInt(2, messageId);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating message status: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeResources(conn, pstmt, null);
        }
    }
    
    /**
     * Get message count by role
     * 
     * @param role User role
     * @return Message count
     */
    public int getMessageCountByRole(String role) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT COUNT(*) as count FROM messages WHERE recipient_role = ? OR recipient_role = 'ALL'";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, role);
            
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("count");
            }
        } catch (SQLException e) {
            System.err.println("Error getting message count: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        
        return 0;
    }
    
    /**
     * Map ResultSet to Message object
     */
    private Message mapResultSetToMessage(ResultSet rs) throws SQLException {
        Message message = new Message();
        message.setMessageId(rs.getInt("message_id"));
        message.setSenderId(rs.getInt("sender_id"));
        message.setSenderName(rs.getString("sender_name"));
        message.setSenderRole(rs.getString("sender_role"));
        message.setRecipientRole(rs.getString("recipient_role"));
        message.setSubject(rs.getString("subject"));
        message.setContent(rs.getString("content"));
        message.setEncryptedContent(rs.getString("encrypted_content"));
        message.setMessageType(rs.getString("message_type"));
        message.setPriority(rs.getString("priority"));
        // Handle DATETIME columns - convert to Date
        java.sql.Timestamp sentTime = rs.getTimestamp("sent_time");
        java.sql.Timestamp deliveredTime = rs.getTimestamp("delivered_time");
        message.setSentTime(sentTime != null ? new java.util.Date(sentTime.getTime()) : null);
        message.setDeliveredTime(deliveredTime != null ? new java.util.Date(deliveredTime.getTime()) : null);
        message.setStatus(rs.getString("status"));
        message.setEncrypted(rs.getBoolean("is_encrypted"));
        message.setEncryptionKey(rs.getString("encryption_key"));
        return message;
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

