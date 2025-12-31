package com.aegis.servlet;

import com.aegis.model.ActivityLog;
import com.aegis.model.Message;
import com.aegis.model.User;
import com.aegis.service.LogService;
import com.aegis.service.MessageService;
import com.aegis.service.UserService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Admin Servlet
 * Handles admin panel operations (monitoring, logs, etc.)
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */
@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    private UserService userService;
    private MessageService messageService;
    private LogService logService;
    
    @Override
    public void init() throws ServletException {
        userService = new UserService();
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
        if (!user.isAdmin()) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied");
            return;
        }
        
        try {
            // Get all data for admin dashboard
            List<User> allUsers = userService.getAllUsers();
            List<Message> allMessages = messageService.getAllMessages();
            List<ActivityLog> recentLogs = logService.getRecentLogs(100);
            
            // Set attributes
            request.setAttribute("users", allUsers != null ? allUsers : new java.util.ArrayList<>());
            request.setAttribute("messages", allMessages != null ? allMessages : new java.util.ArrayList<>());
            request.setAttribute("logs", recentLogs != null ? recentLogs : new java.util.ArrayList<>());
            request.setAttribute("userCount", allUsers != null ? allUsers.size() : 0);
            request.setAttribute("messageCount", allMessages != null ? allMessages.size() : 0);
            request.setAttribute("logCount", recentLogs != null ? recentLogs.size() : 0);
            
            // Forward to admin panel
            request.getRequestDispatcher("/admin.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error loading admin data: " + e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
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
        if (!user.isAdmin()) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied");
            return;
        }
        
        String action = request.getParameter("action");
        
        if ("createUser".equals(action)) {
            // Create new user (admin only)
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String email = request.getParameter("email");
            String fullName = request.getParameter("fullName");
            String rank = request.getParameter("rank");
            String role = request.getParameter("role");
            
            User newUser = new User(username, password, email, fullName, rank, role);
            boolean success = userService.createUser(newUser);
            
            if (success) {
                logService.logActivity(user.getUserId(), user.getUsername(), 
                    "Create user", "ADMIN_ACTION", 
                    "Created user: " + username, request);
                request.setAttribute("success", "User created successfully!");
            } else {
                request.setAttribute("error", "Failed to create user.");
            }
        }
        
        // Redirect back to admin panel
        response.sendRedirect("admin");
    }
}

