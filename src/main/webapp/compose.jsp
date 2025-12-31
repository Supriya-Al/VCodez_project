<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.aegis.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Compose Message - Aegis Gateway</title>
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
                </div>
                <a href="logout" class="btn btn-secondary">Logout</a>
            </div>
        </header>
        
        <main class="dashboard-main">
            <div class="compose-container">
                <div class="compose-header">
                    <h2>Compose New Message</h2>
                    <a href="dashboard.jsp" class="btn btn-secondary">Back</a>
                </div>
                
                <form action="message" method="POST" class="compose-form" id="composeForm">
                    <input type="hidden" name="action" value="send">
                    
                    <div class="form-group">
                        <label for="recipientRole">Recipient Level</label>
                        <select id="recipientRole" name="recipientRole" required>
                            <option value="">Select recipient level</option>
                            <option value="TOP_LEVEL">Top Level Officers</option>
                            <option value="MID_LEVEL">Mid Level Officers</option>
                            <option value="BOTTOM_LEVEL">Bottom Level Officers</option>
                            <option value="ALL">All Levels</option>
                        </select>
                    </div>
                    
                    <div class="form-group">
                        <label for="messageType">Message Type</label>
                        <select id="messageType" name="messageType" required>
                            <option value="MESSAGE">Message</option>
                            <option value="PLAN">Plan</option>
                            <option value="UPDATE">Update</option>
                        </select>
                    </div>
                    
                    <div class="form-group">
                        <label for="priority">Priority</label>
                        <select id="priority" name="priority" required>
                            <option value="LOW">Low</option>
                            <option value="MEDIUM" selected>Medium</option>
                            <option value="HIGH">High</option>
                            <option value="URGENT">Urgent</option>
                        </select>
                    </div>
                    
                    <div class="form-group">
                        <label for="subject">Subject</label>
                        <input type="text" id="subject" name="subject" required 
                               placeholder="Enter message subject" maxlength="255">
                    </div>
                    
                    <div class="form-group">
                        <label for="content">Message Content</label>
                        <textarea id="content" name="content" rows="10" required 
                                  placeholder="Enter your message here"></textarea>
                    </div>
                    
                    <div class="form-actions">
                        <button type="submit" class="btn btn-primary">Send Message</button>
                        <a href="dashboard.jsp" class="btn btn-secondary">Cancel</a>
                    </div>
                </form>
            </div>
        </main>
    </div>
    <script src="js/security-policy.js"></script>
    <script src="js/compose.js"></script>
</body>
</html>

