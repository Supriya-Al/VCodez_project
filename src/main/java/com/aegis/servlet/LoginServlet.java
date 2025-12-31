package com.aegis.servlet;

import com.aegis.model.User;
import com.aegis.service.LogService;
import com.aegis.service.UserService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Login Servlet
 * Handles user authentication
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private UserService userService;
    private LogService logService;
    
    @Override
    public void init() throws ServletException {
        userService = new UserService();
        logService = new LogService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Check if user is already logged in
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("user") != null) {
            User user = (User) session.getAttribute("user");
            redirectToDashboard(user, response);
            return;
        }
        
        // Forward to login page
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        // Authenticate user
        User user = userService.authenticate(username, password);
        
        if (user != null && user.isActive()) {
            // Create session
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            session.setAttribute("userId", user.getUserId());
            session.setAttribute("username", user.getUsername());
            session.setAttribute("userRole", user.getRole());
            
            // Log successful login
            logService.logActivity(user.getUserId(), user.getUsername(), 
                "User login", "LOGIN", "User logged in successfully", request);
            
            // Redirect based on role
            redirectToDashboard(user, response);
        } else {
            // Log failed login attempt
            logService.logFailedActivity(username, "Login attempt", "LOGIN", 
                "Invalid credentials", request);
            
            // Set error message and forward to login page
            request.setAttribute("error", "Invalid username or password");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
    
    /**
     * Redirect user to appropriate dashboard based on role
     */
    private void redirectToDashboard(User user, HttpServletResponse response) 
            throws IOException {
        if (user.isAdmin()) {
            response.sendRedirect("admin");
        } else {
            response.sendRedirect("message"); // Load messages first, then show dashboard
        }
    }
}

