package com.aegis.service;

import com.aegis.dao.UserDAO;
import com.aegis.model.User;
import com.aegis.util.SecurityUtil;
import java.util.List;

/**
 * User Service Layer
 * Business logic for user operations
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */
public class UserService {
    private UserDAO userDAO;
    
    public UserService() {
        this.userDAO = new UserDAO();
    }
    
    /**
     * Authenticate user
     * 
     * @param username Username
     * @param password Password
     * @return User object if authenticated, null otherwise
     */
    public User authenticate(String username, String password) {
        // Validate input
        if (username == null || username.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            return null;
        }
        
        // Check for SQL injection
        if (SecurityUtil.containsSQLInjection(username) || 
            SecurityUtil.containsSQLInjection(password)) {
            return null;
        }
        
        return userDAO.authenticate(username.trim(), password);
    }
    
    /**
     * Get user by username
     */
    public User getUserByUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return null;
        }
        return userDAO.getUserByUsername(username.trim());
    }
    
    /**
     * Get user by ID
     */
    public User getUserById(int userId) {
        return userDAO.getUserById(userId);
    }
    
    /**
     * Get all users
     */
    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }
    
    /**
     * Get users by role
     */
    public List<User> getUsersByRole(String role) {
        return userDAO.getUsersByRole(role);
    }
    
    /**
     * Create new user
     */
    public boolean createUser(User user) {
        // Validate user data
        if (user == null) {
            return false;
        }
        
        if (!SecurityUtil.isValidUsername(user.getUsername())) {
            return false;
        }
        
        if (!SecurityUtil.isValidEmail(user.getEmail())) {
            return false;
        }
        
        if (user.getPassword() == null || user.getPassword().length() < 6) {
            return false;
        }
        
        // Check if username already exists
        if (getUserByUsername(user.getUsername()) != null) {
            return false;
        }
        
        return userDAO.createUser(user);
    }
}

