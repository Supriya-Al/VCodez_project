<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page isErrorPage="true" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error - Aegis Gateway</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="error-container">
        <div class="error-box">
            <h1>⚠️ Error</h1>
            <p>An error occurred while processing your request.</p>
            <% if (exception != null) { %>
                <p style="color: #666; font-size: 12px; margin-top: 10px;">
                    Error: <%= exception.getMessage() %>
                </p>
            <% } %>
            <div style="margin-top: 20px;">
                <a href="index.jsp" class="btn btn-primary">Go to Home</a>
                <a href="login" class="btn btn-secondary" style="margin-left: 10px;">Login</a>
            </div>
        </div>
    </div>
    <script src="js/security-policy.js"></script>
</body>
</html>

