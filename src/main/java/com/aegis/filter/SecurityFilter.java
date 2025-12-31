package com.aegis.filter;

import com.aegis.util.SecurityUtil;
import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Security Filter
 * Filters all requests to prevent XSS, SQL injection, and other attacks
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */
public class SecurityFilter implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("SecurityFilter initialized");
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        // Set security headers
        httpResponse.setHeader("X-Content-Type-Options", "nosniff");
        httpResponse.setHeader("X-Frame-Options", "DENY");
        httpResponse.setHeader("X-XSS-Protection", "1; mode=block");
        httpResponse.setHeader("Content-Security-Policy", 
            "default-src 'self'; script-src 'self' 'unsafe-inline'; style-src 'self' 'unsafe-inline';");
        
        // Check for XSS attacks in request parameters (only for POST requests with form data)
        if ("POST".equalsIgnoreCase(httpRequest.getMethod()) && 
            httpRequest.getContentType() != null && 
            httpRequest.getContentType().contains("application/x-www-form-urlencoded")) {
            try {
                boolean hasXSS = checkForXSS(httpRequest);
                if (hasXSS) {
                    System.out.println("Security: XSS attempt blocked from " + httpRequest.getRemoteAddr());
                    httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Security violation detected");
                    return;
                }
                
                // Check for SQL injection
                boolean hasSQLInjection = checkForSQLInjection(httpRequest);
                if (hasSQLInjection) {
                    System.out.println("Security: SQL injection attempt blocked from " + httpRequest.getRemoteAddr());
                    httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Security violation detected");
                    return;
                }
            } catch (Exception e) {
                // If security check fails, log but don't block (to avoid false positives)
                System.err.println("Security filter error: " + e.getMessage());
            }
        }
        
        // Continue with the request
        chain.doFilter(request, response);
    }
    
    /**
     * Check request parameters for XSS attacks
     */
    private boolean checkForXSS(HttpServletRequest request) {
        java.util.Enumeration<String> paramNames = request.getParameterNames();
        while (paramNames.hasMoreElements()) {
            String paramName = paramNames.nextElement();
            String paramValue = request.getParameter(paramName);
            if (paramValue != null && SecurityUtil.containsXSS(paramValue)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Check request parameters for SQL injection
     */
    private boolean checkForSQLInjection(HttpServletRequest request) {
        java.util.Enumeration<String> paramNames = request.getParameterNames();
        while (paramNames.hasMoreElements()) {
            String paramName = paramNames.nextElement();
            String paramValue = request.getParameter(paramName);
            if (paramValue != null && SecurityUtil.containsSQLInjection(paramValue)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void destroy() {
        System.out.println("SecurityFilter destroyed");
    }
}

