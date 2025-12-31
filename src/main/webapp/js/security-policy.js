/**
 * Aegis Gateway Security Policy JavaScript
 * Implements JavaScript-based security policy mechanism (JSCSP-like)
 * Protects against XSS, code injection, and dangerous JavaScript functions
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */

(function() {
    'use strict';
    
    // Security Policy Configuration
    const SECURITY_POLICY = {
        // Block dangerous JavaScript functions
        BLOCKED_FUNCTIONS: [
            'eval',
            'Function',
            'setTimeout',
            'setInterval',
            'document.write',
            'document.writeln',
            'innerHTML',
            'outerHTML',
            'insertAdjacentHTML'
        ],
        
        // Allowed domains for external resources
        ALLOWED_DOMAINS: [
            window.location.hostname
        ],
        
        // Content Security Policy
        CSP: {
            'default-src': "'self'",
            'script-src': "'self' 'unsafe-inline'",
            'style-src': "'self' 'unsafe-inline'",
            'img-src': "'self' data:",
            'font-src': "'self'",
            'connect-src': "'self'",
            'frame-ancestors': "'none'"
        }
    };
    
    /**
     * Initialize Security Policy
     */
    function initSecurityPolicy() {
        // Override dangerous functions
        overrideDangerousFunctions();
        
        // Set Content Security Policy meta tag
        setContentSecurityPolicy();
        
        // Protect cookies
        protectCookies();
        
        // Monitor DOM modifications
        monitorDOMModifications();
        
        // Validate all inputs
        validateInputs();
        
        console.log('🛡️ Aegis Security Policy Active');
    }
    
    /**
     * Override dangerous JavaScript functions
     */
    function overrideDangerousFunctions() {
        SECURITY_POLICY.BLOCKED_FUNCTIONS.forEach(function(funcName) {
            try {
                if (funcName === 'eval') {
                    window.eval = function() {
                        console.warn('Security: eval() is blocked');
                        throw new Error('Security violation: eval() is not allowed');
                    };
                } else if (funcName === 'Function') {
                    window.Function = function() {
                        console.warn('Security: Function() constructor is blocked');
                        throw new Error('Security violation: Function() is not allowed');
                    };
                } else if (funcName === 'setTimeout') {
                    const originalSetTimeout = window.setTimeout;
                    window.setTimeout = function(func, delay) {
                        if (typeof func === 'string') {
                            console.warn('Security: setTimeout with string is blocked');
                            throw new Error('Security violation: setTimeout with string is not allowed');
                        }
                        return originalSetTimeout.apply(this, arguments);
                    };
                } else if (funcName === 'setInterval') {
                    const originalSetInterval = window.setInterval;
                    window.setInterval = function(func, delay) {
                        if (typeof func === 'string') {
                            console.warn('Security: setInterval with string is blocked');
                            throw new Error('Security violation: setInterval with string is not allowed');
                        }
                        return originalSetInterval.apply(this, arguments);
                    };
                }
            } catch (e) {
                console.error('Error overriding function:', funcName, e);
            }
        });
    }
    
    /**
     * Set Content Security Policy
     */
    function setContentSecurityPolicy() {
        let cspMeta = document.querySelector('meta[http-equiv="Content-Security-Policy"]');
        if (!cspMeta) {
            cspMeta = document.createElement('meta');
            cspMeta.httpEquiv = 'Content-Security-Policy';
            document.head.appendChild(cspMeta);
        }
        
        let cspValue = '';
        for (let directive in SECURITY_POLICY.CSP) {
            cspValue += directive + ' ' + SECURITY_POLICY.CSP[directive] + '; ';
        }
        cspMeta.content = cspValue.trim();
    }
    
    /**
     * Protect cookies from XSS
     */
    function protectCookies() {
        // Override document.cookie setter
        const originalCookieDescriptor = Object.getOwnPropertyDescriptor(Document.prototype, 'cookie') ||
                                         Object.getOwnPropertyDescriptor(HTMLDocument.prototype, 'cookie');
        
        if (originalCookieDescriptor && originalCookieDescriptor.set) {
            Object.defineProperty(document, 'cookie', {
                get: function() {
                    return originalCookieDescriptor.get.call(this);
                },
                set: function(value) {
                    // Check for dangerous cookie values
                    if (value && (value.indexOf('<script') !== -1 || value.indexOf('javascript:') !== -1)) {
                        console.warn('Security: Dangerous cookie value blocked');
                        return;
                    }
                    return originalCookieDescriptor.set.call(this, value);
                }
            });
        }
    }
    
    /**
     * Monitor DOM modifications for suspicious activity
     */
    function monitorDOMModifications() {
        const observer = new MutationObserver(function(mutations) {
            mutations.forEach(function(mutation) {
                mutation.addedNodes.forEach(function(node) {
                    if (node.nodeType === 1) { // Element node
                        // Check for script tags
                        if (node.tagName === 'SCRIPT' && node.src) {
                            const url = new URL(node.src, window.location.href);
                            if (SECURITY_POLICY.ALLOWED_DOMAINS.indexOf(url.hostname) === -1) {
                                console.warn('Security: Blocked external script:', url.href);
                                node.remove();
                            }
                        }
                        
                        // Check for inline event handlers
                        if (node.attributes) {
                            for (let i = 0; i < node.attributes.length; i++) {
                                const attr = node.attributes[i];
                                if (attr.name.startsWith('on')) {
                                    console.warn('Security: Inline event handler blocked:', attr.name);
                                    node.removeAttribute(attr.name);
                                }
                            }
                        }
                    }
                });
            });
        });
        
        observer.observe(document.body, {
            childList: true,
            subtree: true,
            attributes: true,
            attributeFilter: ['onclick', 'onerror', 'onload', 'onmouseover']
        });
    }
    
    /**
     * Validate all form inputs
     */
    function validateInputs() {
        document.addEventListener('submit', function(e) {
            const form = e.target;
            const inputs = form.querySelectorAll('input, textarea, select');
            
            inputs.forEach(function(input) {
                const value = input.value;
                
                // Check for XSS patterns
                if (value && (value.indexOf('<script') !== -1 || 
                             value.indexOf('javascript:') !== -1 ||
                             value.indexOf('onerror=') !== -1 ||
                             value.indexOf('onclick=') !== -1)) {
                    e.preventDefault();
                    alert('Security: Invalid input detected. Please remove dangerous characters.');
                    input.focus();
                    return false;
                }
            });
        });
    }
    
    /**
     * Sanitize HTML content
     */
    function sanitizeHTML(html) {
        const div = document.createElement('div');
        div.textContent = html;
        return div.innerHTML;
    }
    
    /**
     * Safe DOM manipulation
     */
    function safeSetHTML(element, html) {
        if (element && html) {
            element.textContent = html; // Use textContent instead of innerHTML
        }
    }
    
    // Initialize security policy when DOM is ready
    if (document.readyState === 'loading') {
        document.addEventListener('DOMContentLoaded', initSecurityPolicy);
    } else {
        initSecurityPolicy();
    }
    
    // Export security functions
    window.AegisSecurity = {
        sanitizeHTML: sanitizeHTML,
        safeSetHTML: safeSetHTML,
        policy: SECURITY_POLICY
    };
    
})();

