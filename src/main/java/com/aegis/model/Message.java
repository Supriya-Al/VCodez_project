package com.aegis.model;

import java.sql.Timestamp;

/**
 * Message Model Class
 * Represents a secure message, plan, or update in the system
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */
public class Message {
    private int messageId;
    private int senderId;
    private String senderName;
    private String senderRole;
    private String recipientRole; // TOP_LEVEL, MID_LEVEL, BOTTOM_LEVEL, ALL
    private String subject;
    private String content;
    private String encryptedContent;
    private String messageType; // MESSAGE, PLAN, UPDATE
    private String priority; // LOW, MEDIUM, HIGH, URGENT
    private java.util.Date sentTime; // Changed to Date for DATETIME compatibility
    private java.util.Date deliveredTime; // Changed to Date for DATETIME compatibility
    private String status; // SENT, DELIVERED, READ
    private boolean isEncrypted;
    private String encryptionKey;
    
    // Default constructor
    public Message() {
        this.messageType = "MESSAGE";
        this.priority = "MEDIUM";
        this.status = "SENT";
        this.isEncrypted = true;
    }
    
    // Constructor with parameters
    public Message(int senderId, String senderName, String senderRole, 
                   String recipientRole, String subject, String content) {
        this.senderId = senderId;
        this.senderName = senderName;
        this.senderRole = senderRole;
        this.recipientRole = recipientRole;
        this.subject = subject;
        this.content = content;
        this.messageType = "MESSAGE";
        this.priority = "MEDIUM";
        this.status = "SENT";
        this.isEncrypted = true;
    }
    
    // Getters and Setters
    public int getMessageId() {
        return messageId;
    }
    
    public void setMessageId(int messageId) {
        this.messageId = messageId;
    }
    
    public int getSenderId() {
        return senderId;
    }
    
    public void setSenderId(int senderId) {
        this.senderId = senderId;
    }
    
    public String getSenderName() {
        return senderName;
    }
    
    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }
    
    public String getSenderRole() {
        return senderRole;
    }
    
    public void setSenderRole(String senderRole) {
        this.senderRole = senderRole;
    }
    
    public String getRecipientRole() {
        return recipientRole;
    }
    
    public void setRecipientRole(String recipientRole) {
        this.recipientRole = recipientRole;
    }
    
    public String getSubject() {
        return subject;
    }
    
    public void setSubject(String subject) {
        this.subject = subject;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public String getEncryptedContent() {
        return encryptedContent;
    }
    
    public void setEncryptedContent(String encryptedContent) {
        this.encryptedContent = encryptedContent;
    }
    
    public String getMessageType() {
        return messageType;
    }
    
    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }
    
    public String getPriority() {
        return priority;
    }
    
    public void setPriority(String priority) {
        this.priority = priority;
    }
    
    public java.util.Date getSentTime() {
        return sentTime;
    }
    
    public void setSentTime(java.util.Date sentTime) {
        this.sentTime = sentTime;
    }
    
    public java.util.Date getDeliveredTime() {
        return deliveredTime;
    }
    
    public void setDeliveredTime(java.util.Date deliveredTime) {
        this.deliveredTime = deliveredTime;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public boolean isEncrypted() {
        return isEncrypted;
    }
    
    public void setEncrypted(boolean isEncrypted) {
        this.isEncrypted = isEncrypted;
    }
    
    public String getEncryptionKey() {
        return encryptionKey;
    }
    
    public void setEncryptionKey(String encryptionKey) {
        this.encryptionKey = encryptionKey;
    }
    
    @Override
    public String toString() {
        return "Message{" +
                "messageId=" + messageId +
                ", senderId=" + senderId +
                ", senderName='" + senderName + '\'' +
                ", recipientRole='" + recipientRole + '\'' +
                ", subject='" + subject + '\'' +
                ", messageType='" + messageType + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}

