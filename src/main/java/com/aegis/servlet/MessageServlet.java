package com.aegis.servlet;

import com.aegis.model.Message;
import com.aegis.model.User;
import com.aegis.service.LogService;
import com.aegis.service.MessageService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Message Servlet
 * Handles message operations (send, view, etc.)
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */
@WebServlet("/message")
public class MessageServlet extends HttpServlet {
    private MessageService messageService;
    private LogService logService;
    
    @Override
    public void init() throws ServletException {
        messageService = new MessageService();
        logService = new LogService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        
        try {
            // Get messages for user
            List<Message> messages = messageService.getMessagesForUser(user.getRole());
            request.setAttribute("messages", messages != null ? messages : new java.util.ArrayList<>());
            
            // Forward to dashboard
            request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error loading messages: " + e.getMessage());
            request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        String action = request.getParameter("action");
        
        if ("send".equals(action)) {
            // Send new message
            String recipientRole = request.getParameter("recipientRole");
            String subject = request.getParameter("subject");
            String content = request.getParameter("content");
            String messageType = request.getParameter("messageType");
            String priority = request.getParameter("priority");
            
            boolean success = messageService.sendMessage(
                user.getUserId(), recipientRole, subject, content, messageType, priority
            );
            
            if (success) {
                // Log message sent
                logService.logActivity(user.getUserId(), user.getUsername(), 
                    "Send message", "SEND_MESSAGE", 
                    "Message sent to: " + recipientRole, request);
                
                request.setAttribute("success", "Message sent successfully!");
            } else {
                request.setAttribute("error", "Failed to send message. Please try again.");
            }
            
            // Redirect to message composer or dashboard
            response.sendRedirect("dashboard.jsp");
        } else if ("markRead".equals(action)) {
            // Mark message as read
            String messageIdStr = request.getParameter("messageId");
            if (messageIdStr != null) {
                try {
                    int messageId = Integer.parseInt(messageIdStr);
                    messageService.markAsRead(messageId);
                    
                    logService.logActivity(user.getUserId(), user.getUsername(), 
                        "View message", "VIEW_MESSAGE", 
                        "Message ID: " + messageId, request);
                } catch (NumberFormatException e) {
                    // Invalid message ID
                }
            }
            response.sendRedirect("message");
        }
    }
}

