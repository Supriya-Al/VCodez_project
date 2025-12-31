package com.aegis.model;

import java.sql.Timestamp;

/**
 * Activity Log Model Class
 * Tracks all system activities for monitoring and audit purposes
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */
public class ActivityLog {
    private int logId;
    private Integer userId;
    private String username;
    private String action;
    private String actionType; // LOGIN, LOGOUT, SEND_MESSAGE, VIEW_MESSAGE, ADMIN_ACTION, SECURITY_EVENT
    private String description;
    private String ipAddress;
    private String userAgent;
    private String status; // SUCCESS, FAILED, BLOCKED
    private java.util.Date logTime; // Changed from 'timestamp' and type to Date for DATETIME compatibility
    
    // Default constructor
    public ActivityLog() {
        this.status = "SUCCESS";
    }
    
    // Constructor with parameters
    public ActivityLog(Integer userId, String username, String action, 
                       String actionType, String description, String ipAddress) {
        this.userId = userId;
        this.username = username;
        this.action = action;
        this.actionType = actionType;
        this.description = description;
        this.ipAddress = ipAddress;
        this.status = "SUCCESS";
    }
    
    // Getters and Setters
    public int getLogId() {
        return logId;
    }
    
    public void setLogId(int logId) {
        this.logId = logId;
    }
    
    public Integer getUserId() {
        return userId;
    }
    
    public void setUserId(Integer userId) {
        this.userId = userId;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getAction() {
        return action;
    }
    
    public void setAction(String action) {
        this.action = action;
    }
    
    public String getActionType() {
        return actionType;
    }
    
    public void setActionType(String actionType) {
        this.actionType = actionType;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getIpAddress() {
        return ipAddress;
    }
    
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }
    
    public String getUserAgent() {
        return userAgent;
    }
    
    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public java.util.Date getLogTime() {
        return logTime;
    }
    
    public void setLogTime(java.util.Date logTime) {
        this.logTime = logTime;
    }
    
    // Alias method for backward compatibility
    public java.util.Date getTimestamp() {
        return logTime;
    }
    
    public void setTimestamp(java.util.Date timestamp) {
        this.logTime = timestamp;
    }
    
    @Override
    public String toString() {
        return "ActivityLog{" +
                "logId=" + logId +
                ", userId=" + userId +
                ", username='" + username + '\'' +
                ", action='" + action + '\'' +
                ", actionType='" + actionType + '\'' +
                ", status='" + status + '\'' +
                ", logTime=" + logTime +
                '}';
    }
}

