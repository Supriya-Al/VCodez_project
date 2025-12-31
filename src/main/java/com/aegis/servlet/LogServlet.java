package com.aegis.servlet;

import com.aegis.model.ActivityLog;
import com.aegis.model.User;
import com.aegis.service.LogService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Log Servlet
 * Handles activity log viewing
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */
@WebServlet("/logs")
public class LogServlet extends HttpServlet {
    private LogService logService;
    
    @Override
    public void init() throws ServletException {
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
        
        // Get logs
        String actionType = request.getParameter("actionType");
        List<ActivityLog> logs;
        
        if (actionType != null && !actionType.isEmpty()) {
            logs = logService.getLogsByActionType(actionType);
        } else {
            logs = logService.getRecentLogs(500);
        }
        
        request.setAttribute("logs", logs);
        request.getRequestDispatcher("/logs.jsp").forward(request, response);
    }
}

