<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.aegis.model.User" %>
<%@ page import="com.aegis.model.Message" %>
<%@ page import="java.util.List" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login");
        return;
    }
    
    List<Message> messages = (List<Message>) request.getAttribute("messages");
    if (messages == null) {
        // Load messages if not already loaded
        try {
            com.aegis.service.MessageService messageService = new com.aegis.service.MessageService();
            messages = messageService.getMessagesForUser(user.getRole());
            request.setAttribute("messages", messages);
        } catch (Exception e) {
            messages = new java.util.ArrayList<>();
            request.setAttribute("messages", messages);
        }
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - Aegis Gateway</title>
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
                    <a href="dashboard.jsp" class="nav-item active">📨 Messages</a>
                    <a href="compose.jsp" class="nav-item">✉️ Compose</a>
                    <% if (user.isAdmin()) { %>
                        <a href="admin" class="nav-item">⚙️ Admin Panel</a>
                    <% } %>
                    <a href="logs" class="nav-item">📋 Activity Logs</a>
                </nav>
            </div>
            
            <div class="dashboard-content">
                <div class="content-header">
                    <h2>Messages</h2>
                    <a href="compose.jsp" class="btn btn-primary">New Message</a>
                </div>
                
                <% String success = (String) request.getAttribute("success"); %>
                <% if (success != null) { %>
                    <div class="alert alert-success"><%= success %></div>
                <% } %>
                
                <div class="messages-list">
                    <% if (messages.isEmpty()) { %>
                        <div class="empty-state">
                            <p>No messages found.</p>
                        </div>
                    <% } else { %>
                        <% for (Message message : messages) { %>
                            <div class="message-card">
                                <div class="message-header">
                                    <h3><%= message.getSubject() %></h3>
                                    <span class="message-type badge badge-<%= message.getMessageType().toLowerCase() %>">
                                        <%= message.getMessageType() %>
                                    </span>
                                </div>
                                <div class="message-meta">
                                    <span class="sender">From: <%= message.getSenderName() %> (<%= message.getSenderRole() %>)</span>
                                    <span class="time"><%= message.getSentTime() %></span>
                                </div>
                                <div class="message-content">
                                    <p><%= message.getContent() %></p>
                                </div>
                                <div class="message-footer">
                                    <span class="priority badge badge-<%= message.getPriority().toLowerCase() %>">
                                        <%= message.getPriority() %>
                                    </span>
                                    <span class="status">Status: <%= message.getStatus() %></span>
                                </div>
                            </div>
                        <% } %>
                    <% } %>
                </div>
            </div>
        </main>
    </div>
    <script src="js/security-policy.js"></script>
    <script src="js/dashboard.js"></script>
</body>
</html>

