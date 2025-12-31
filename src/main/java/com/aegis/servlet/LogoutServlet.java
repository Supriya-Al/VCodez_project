package com.aegis.servlet;

import com.aegis.model.User;
import com.aegis.service.LogService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Logout Servlet
 * Handles user logout
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    private LogService logService;
    
    @Override
    public void init() throws ServletException {
        logService = new LogService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        
        if (session != null) {
            User user = (User) session.getAttribute("user");
            
            // Log logout activity
            if (user != null) {
                logService.logActivity(user.getUserId(), user.getUsername(), 
                    "User logout", "LOGOUT", "User logged out", request);
            }
            
            // Invalidate session
            session.invalidate();
        }
        
        // Redirect to login page
        response.sendRedirect("login");
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}

