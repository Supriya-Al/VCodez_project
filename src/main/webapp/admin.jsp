<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.aegis.model.User" %>
<%@ page import="com.aegis.model.Message" %>
<%@ page import="com.aegis.model.ActivityLog" %>
<%@ page import="java.util.List" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !user.isAdmin()) {
        response.sendRedirect("login");
        return;
    }
    
    List<User> users = (List<User>) request.getAttribute("users");
    List<Message> messages = (List<Message>) request.getAttribute("messages");
    List<ActivityLog> logs = (List<ActivityLog>) request.getAttribute("logs");
    Integer userCount = (Integer) request.getAttribute("userCount");
    Integer messageCount = (Integer) request.getAttribute("messageCount");
    Integer logCount = (Integer) request.getAttribute("logCount");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Panel - Aegis Gateway</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="dashboard-container">
        <header class="dashboard-header">
            <div class="header-left">
                <h1>🛡️ Aegis Gateway - Admin Panel</h1>
            </div>
            <div class="header-right">
                <div class="user-info">
                    <span class="user-name"><%= user.getFullName() %></span>
                    <span class="user-role">Administrator</span>
                </div>
                <a href="logout" class="btn btn-secondary">Logout</a>
            </div>
        </header>
        
        <main class="dashboard-main">
            <div class="admin-dashboard">
                <!-- Statistics -->
                <div class="stats-grid">
                    <div class="stat-card">
                        <h3>Total Users</h3>
                        <p class="stat-number"><%= userCount != null ? userCount : 0 %></p>
                    </div>
                    <div class="stat-card">
                        <h3>Total Messages</h3>
                        <p class="stat-number"><%= messageCount != null ? messageCount : 0 %></p>
                    </div>
                    <div class="stat-card">
                        <h3>Activity Logs</h3>
                        <p class="stat-number"><%= logCount != null ? logCount : 0 %></p>
                    </div>
                </div>
                
                <!-- Tabs -->
                <div class="admin-tabs">
                    <button class="tab-btn active" onclick="showTab('users')">Users</button>
                    <button class="tab-btn" onclick="showTab('messages')">Messages</button>
                    <button class="tab-btn" onclick="showTab('logs')">Activity Logs</button>
                </div>
                
                <!-- Users Tab -->
                <div id="users-tab" class="tab-content active">
                    <h2>All Users</h2>
                    <table class="data-table">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Username</th>
                                <th>Full Name</th>
                                <th>Email</th>
                                <th>Rank</th>
                                <th>Role</th>
                                <th>Status</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% if (users != null) { %>
                                <% for (User u : users) { %>
                                    <tr>
                                        <td><%= u.getUserId() %></td>
                                        <td><%= u.getUsername() %></td>
                                        <td><%= u.getFullName() %></td>
                                        <td><%= u.getEmail() %></td>
                                        <td><%= u.getRank() %></td>
                                        <td><span class="badge"><%= u.getRole() %></span></td>
                                        <td><%= u.isActive() ? "Active" : "Inactive" %></td>
                                    </tr>
                                <% } %>
                            <% } %>
                        </tbody>
                    </table>
                </div>
                
                <!-- Messages Tab -->
                <div id="messages-tab" class="tab-content">
                    <h2>All Messages</h2>
                    <table class="data-table">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Sender</th>
                                <th>Recipient</th>
                                <th>Subject</th>
                                <th>Type</th>
                                <th>Status</th>
                                <th>Sent Time</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% if (messages != null) { %>
                                <% for (Message m : messages) { %>
                                    <tr>
                                        <td><%= m.getMessageId() %></td>
                                        <td><%= m.getSenderName() %></td>
                                        <td><%= m.getRecipientRole() %></td>
                                        <td><%= m.getSubject() %></td>
                                        <td><span class="badge"><%= m.getMessageType() %></span></td>
                                        <td><span class="badge"><%= m.getStatus() %></span></td>
                                        <td><%= m.getSentTime() %></td>
                                    </tr>
                                <% } %>
                            <% } %>
                        </tbody>
                    </table>
                </div>
                
                <!-- Logs Tab -->
                <div id="logs-tab" class="tab-content">
                    <h2>Activity Logs</h2>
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
                            <% if (logs != null) { %>
                                <% for (ActivityLog log : logs) { %>
                                    <tr>
                                        <td><%= log.getLogId() %></td>
                                        <td><%= log.getUsername() != null ? log.getUsername() : "N/A" %></td>
                                        <td><%= log.getAction() %></td>
                                        <td><span class="badge"><%= log.getActionType() %></span></td>
                                        <td><span class="badge badge-<%= log.getStatus().toLowerCase() %>"><%= log.getStatus() %></span></td>
                                        <td><%= log.getIpAddress() %></td>
                                        <td><%= log.getTimestamp() %></td>
                                    </tr>
                                <% } %>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </main>
    </div>
    <script src="js/security-policy.js"></script>
    <script src="js/admin.js"></script>
</body>
</html>

