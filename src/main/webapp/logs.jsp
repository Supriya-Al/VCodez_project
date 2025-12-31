<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.aegis.model.User" %>
<%@ page import="com.aegis.model.ActivityLog" %>
<%@ page import="java.util.List" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login");
        return;
    }
    
    List<ActivityLog> logs = (List<ActivityLog>) request.getAttribute("logs");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Activity Logs - Aegis Gateway</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="dashboard-container">
        <header class="dashboard-header">
            <div class="header-left">
                <h1>🛡️ Aegis Gateway</h1>
            </div>
            <div class="header-right">
                <div class="user-info">
                    <span class="user-name"><%= user.getFullName() %></span>
                    <span class="user-role"><%= user.getRank() %> - <%= user.getRole() %></span>
                </div>
                <a href="logout" class="btn btn-secondary">Logout</a>
            </div>
        </header>
        
        <main class="dashboard-main">
            <div class="dashboard-sidebar">
                <nav class="sidebar-nav">
                    <a href="dashboard.jsp" class="nav-item">📨 Messages</a>
                    <a href="compose.jsp" class="nav-item">✉️ Compose</a>
                    <% if (user.isAdmin()) { %>
                        <a href="admin" class="nav-item">⚙️ Admin Panel</a>
                    <% } %>
                    <a href="logs" class="nav-item active">📋 Activity Logs</a>
                </nav>
            </div>
            
            <div class="dashboard-content">
                <div class="content-header">
                    <h2>Activity Logs</h2>
                    <a href="dashboard.jsp" class="btn btn-secondary">Back</a>
                </div>
                
                <div class="filter-section">
                    <form action="logs" method="GET" style="display: inline-block;">
                        <select name="actionType" onchange="this.form.submit()">
                            <option value="">All Actions</option>
                            <option value="LOGIN">Login</option>
                            <option value="LOGOUT">Logout</option>
                            <option value="SEND_MESSAGE">Send Message</option>
                            <option value="VIEW_MESSAGE">View Message</option>
                            <option value="ADMIN_ACTION">Admin Action</option>
                            <option value="SECURITY_EVENT">Security Event</option>
                        </select>
                    </form>
                </div>
                
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Username</th>
                            <th>Action</th>
                            <th>Type</th>
                            <th>Status</th>
                            <th>IP Address</th>
                            <th>Timestamp</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% if (logs != null && !logs.isEmpty()) { %>
                            <% for (ActivityLog log : logs) { %>
                                <tr>
                                    <td><%= log.getLogId() %></td>
                                    <td><%= log.getUsername() != null ? log.getUsername() : "N/A" %></td>
                                    <td><%= log.getAction() %></td>
                                    <td><span class="badge"><%= log.getActionType() %></span></td>
                                    <td>
                                        <span class="badge badge-<%= log.getStatus().toLowerCase() %>">
                                            <%= log.getStatus() %>
                                        </span>
                                    </td>
                                    <td><%= log.getIpAddress() %></td>
                                    <td><%= log.getLogTime() != null ? log.getLogTime() : "N/A" %></td>
                                </tr>
                            <% } %>
                        <% } else { %>
                            <tr>
                                <td colspan="7" class="empty-state">No logs found.</td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
        </main>
    </div>
    <script src="js/security-policy.js"></script>
</body>
</html>

