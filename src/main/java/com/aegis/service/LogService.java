package com.aegis.service;

import com.aegis.dao.ActivityLogDAO;
import com.aegis.model.ActivityLog;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * Log Service Layer
 * Business logic for activity logging
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */
public class LogService {
    private ActivityLogDAO logDAO;
    
    public LogService() {
        this.logDAO = new ActivityLogDAO();
    }
    
    /**
     * Log user activity
     */
    public boolean logActivity(Integer userId, String username, String action, 
                              String actionType, String description, HttpServletRequest request) {
        ActivityLog log = new ActivityLog();
        log.setUserId(userId);
        log.setUsername(username);
        log.setAction(action);
        log.setActionType(actionType);
        log.setDescription(description);
        log.setIpAddress(getClientIpAddress(request));
        log.setUserAgent(request.getHeader("User-Agent"));
        log.setStatus("SUCCESS");
        
        return logDAO.createLog(log);
    }
    
    /**
     * Log failed activity
     */
    public boolean logFailedActivity(String username, String action, String actionType, 
                                     String description, HttpServletRequest request) {
        ActivityLog log = new ActivityLog();
        log.setUserId(null);
        log.setUsername(username);
        log.setAction(action);
        log.setActionType(actionType);
        log.setDescription(description);
        log.setIpAddress(getClientIpAddress(request));
        log.setUserAgent(request.getHeader("User-Agent"));
        log.setStatus("FAILED");
        
        return logDAO.createLog(log);
    }
    
    /**
     * Get all logs
     */
    public List<ActivityLog> getAllLogs() {
        return logDAO.getAllLogs();
    }
    
    /**
     * Get logs by user ID
     */
    public List<ActivityLog> getLogsByUserId(int userId) {
        return logDAO.getLogsByUserId(userId);
    }
    
    /**
     * Get recent logs
     */
    public List<ActivityLog> getRecentLogs(int limit) {
        return logDAO.getRecentLogs(limit);
    }
    
    /**
     * Get logs by action type
     */
    public List<ActivityLog> getLogsByActionType(String actionType) {
        return logDAO.getLogsByActionType(actionType);
    }
    
    /**
     * Get client IP address from request
     */
    private String getClientIpAddress(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }
}

