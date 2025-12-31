package com.aegis.model;

import java.sql.Timestamp;

/**
 * User Model Class
 * Represents a user (admin or officer) in the system
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */
public class User {
    private int userId;
    private String username;
    private String password;
    private String email;
    private String fullName;
    private String userRank; // Changed from 'rank' (reserved keyword in MySQL)
    private String role; // ADMIN, TOP_LEVEL, MID_LEVEL, BOTTOM_LEVEL
    private boolean isActive;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private Timestamp lastLogin;
    
    // Default constructor
    public User() {
    }
    
    // Constructor with parameters
    public User(String username, String password, String email, String fullName, 
                String userRank, String role) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.fullName = fullName;
        this.userRank = userRank;
        this.role = role;
        this.isActive = true;
    }
    
    // Getters and Setters
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getFullName() {
        return fullName;
    }
    
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    
    public String getUserRank() {
        return userRank;
    }
    
    public void setUserRank(String userRank) {
        this.userRank = userRank;
    }
    
    // Alias method for backward compatibility
    public String getRank() {
        return userRank;
    }
    
    public void setRank(String rank) {
        this.userRank = rank;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
    
    public Timestamp getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
    
    public Timestamp getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    public Timestamp getLastLogin() {
        return lastLogin;
    }
    
    public void setLastLogin(Timestamp lastLogin) {
        this.lastLogin = lastLogin;
    }
    
    /**
     * Check if user is admin
     */
    public boolean isAdmin() {
        return "ADMIN".equalsIgnoreCase(role);
    }
    
    /**
     * Check if user is top-level officer
     */
    public boolean isTopLevel() {
        return "TOP_LEVEL".equalsIgnoreCase(role);
    }
    
    /**
     * Check if user is mid-level officer
     */
    public boolean isMidLevel() {
        return "MID_LEVEL".equalsIgnoreCase(role);
    }
    
    /**
     * Check if user is bottom-level officer
     */
    public boolean isBottomLevel() {
        return "BOTTOM_LEVEL".equalsIgnoreCase(role);
    }
    
    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", fullName='" + fullName + '\'' +
                ", userRank='" + userRank + '\'' +
                ", role='" + role + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}

