/**
 * Login Page JavaScript
 * Handles login form validation and security
 */

document.addEventListener('DOMContentLoaded', function() {
    const loginForm = document.getElementById('loginForm');
    
    if (loginForm) {
        loginForm.addEventListener('submit', function(e) {
            const username = document.getElementById('username').value;
            const password = document.getElementById('password').value;
            
            // Basic validation
            if (!username || !password) {
                e.preventDefault();
                alert('Please enter both username and password');
                return false;
            }
            
            // Check for XSS
            if (window.AegisSecurity && 
                (window.AegisSecurity.sanitizeHTML(username) !== username ||
                 window.AegisSecurity.sanitizeHTML(password) !== password)) {
                e.preventDefault();
                alert('Security: Invalid characters detected');
                return false;
            }
        });
    }
});

