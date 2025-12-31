/**
 * Compose Message JavaScript
 * Handles message composition and validation
 */

document.addEventListener('DOMContentLoaded', function() {
    const composeForm = document.getElementById('composeForm');
    
    if (composeForm) {
        composeForm.addEventListener('submit', function(e) {
            const subject = document.getElementById('subject').value;
            const content = document.getElementById('content').value;
            const recipientRole = document.getElementById('recipientRole').value;
            
            // Validation
            if (!subject || !content || !recipientRole) {
                e.preventDefault();
                alert('Please fill in all required fields');
                return false;
            }
            
            // Check for XSS
            if (window.AegisSecurity) {
                const sanitizedSubject = window.AegisSecurity.sanitizeHTML(subject);
                const sanitizedContent = window.AegisSecurity.sanitizeHTML(content);
                
                if (sanitizedSubject !== subject || sanitizedContent !== content) {
                    e.preventDefault();
                    alert('Security: Invalid characters detected in message');
                    return false;
                }
            }
            
            // Confirm before sending
            if (!confirm('Are you sure you want to send this message?')) {
                e.preventDefault();
                return false;
            }
        });
    }
});

