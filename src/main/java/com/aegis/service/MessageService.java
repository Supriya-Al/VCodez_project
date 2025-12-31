package com.aegis.service;

import com.aegis.dao.MessageDAO;
import com.aegis.dao.UserDAO;
import com.aegis.model.Message;
import com.aegis.model.User;
import com.aegis.util.SecurityUtil;
import java.util.List;

/**
 * Message Service Layer
 * Business logic for message operations
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */
public class MessageService {
    private MessageDAO messageDAO;
    private UserDAO userDAO;
    
    public MessageService() {
        this.messageDAO = new MessageDAO();
        this.userDAO = new UserDAO();
    }
    
    /**
     * Send message
     * 
     * @param senderId Sender user ID
     * @param recipientRole Recipient role
     * @param subject Message subject
     * @param content Message content
     * @param messageType Message type (MESSAGE, PLAN, UPDATE)
     * @param priority Priority level
     * @return true if successful
     */
    public boolean sendMessage(int senderId, String recipientRole, String subject, 
                               String content, String messageType, String priority) {
        // Validate input
        if (subject == null || subject.trim().isEmpty() ||
            content == null || content.trim().isEmpty()) {
            return false;
        }
        
        // Check for XSS attacks
        if (SecurityUtil.containsXSS(subject) || SecurityUtil.containsXSS(content)) {
            return false;
        }
        
        // Get sender information
        User sender = userDAO.getUserById(senderId);
        if (sender == null) {
            return false;
        }
        
        // Create message object
        Message message = new Message();
        message.setSenderId(senderId);
        message.setSenderName(sender.getFullName());
        message.setSenderRole(sender.getRole());
        message.setRecipientRole(recipientRole);
        message.setSubject(SecurityUtil.sanitizeInput(subject));
        message.setContent(SecurityUtil.sanitizeInput(content));
        message.setMessageType(messageType != null ? messageType : "MESSAGE");
        message.setPriority(priority != null ? priority : "MEDIUM");
        
        return messageDAO.createMessage(message);
    }
    
    /**
     * Get messages for user based on role
     */
    public List<Message> getMessagesForUser(String userRole) {
        return messageDAO.getMessagesByRole(userRole);
    }
    
    /**
     * Get all messages (admin only)
     */
    public List<Message> getAllMessages() {
        return messageDAO.getAllMessages();
    }
    
    /**
     * Get message by ID
     */
    public Message getMessageById(int messageId) {
        return messageDAO.getMessageById(messageId);
    }
    
    /**
     * Mark message as delivered
     */
    public boolean markAsDelivered(int messageId) {
        return messageDAO.updateMessageStatus(messageId, "DELIVERED");
    }
    
    /**
     * Mark message as read
     */
    public boolean markAsRead(int messageId) {
        return messageDAO.updateMessageStatus(messageId, "READ");
    }
}

