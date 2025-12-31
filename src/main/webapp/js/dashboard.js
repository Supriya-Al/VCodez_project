/**
 * Dashboard JavaScript
 * Handles dashboard interactions
 */

document.addEventListener('DOMContentLoaded', function() {
    // Auto-refresh messages every 30 seconds
    setInterval(function() {
        // Only refresh if user is on dashboard
        if (window.location.pathname.includes('dashboard')) {
            window.location.reload();
        }
    }, 30000);
    
    // Mark messages as read when viewed
    const messageCards = document.querySelectorAll('.message-card');
    messageCards.forEach(function(card) {
        card.addEventListener('click', function() {
            // Could implement AJAX call to mark as read
            console.log('Message viewed');
        });
    });
});

