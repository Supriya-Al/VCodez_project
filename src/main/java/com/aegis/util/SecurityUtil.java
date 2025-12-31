package com.aegis.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

/**
 * Security Utility Class
 * Provides encryption, hashing, and security functions
 * Protects against XSS, SQL injection, and other attacks
 * 
 * @author Aegis Gateway System
 * @version 1.0
 */
public class SecurityUtil {
    
    private static final String ALGORITHM = "AES";
    private static final String SECRET_KEY = "AegisGateway2024"; // 16 characters for AES-128
    
    /**
     * Hash password using SHA-256
     * 
     * @param password Plain text password
     * @return Hashed password
     */
    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest(password.getBytes(StandardCharsets.UTF_8));
            
            // Convert bytes to hexadecimal string
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            System.err.println("Error hashing password: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Verify password against hash
     * 
     * @param password Plain text password
     * @param hash Stored hash
     * @return true if password matches hash
     */
    public static boolean verifyPassword(String password, String hash) {
        String passwordHash = hashPassword(password);
        return passwordHash != null && passwordHash.equals(hash);
    }
    
    /**
     * Encrypt message content using AES encryption
     * 
     * @param plainText Text to encrypt
     * @return Encrypted text (Base64 encoded)
     */
    public static String encrypt(String plainText) {
        try {
            SecretKeySpec secretKey = new SecretKeySpec(SECRET_KEY.getBytes(), ALGORITHM);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            
            byte[] encryptedBytes = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(encryptedBytes);
        } catch (Exception e) {
            System.err.println("Error encrypting message: " + e.getMessage());
            return plainText; // Return original if encryption fails
        }
    }
    
    /**
     * Decrypt message content using AES decryption
     * 
     * @param encryptedText Encrypted text (Base64 encoded)
     * @return Decrypted plain text
     */
    public static String decrypt(String encryptedText) {
        try {
            SecretKeySpec secretKey = new SecretKeySpec(SECRET_KEY.getBytes(), ALGORITHM);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            
            byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedText));
            return new String(decryptedBytes, StandardCharsets.UTF_8);
        } catch (Exception e) {
            System.err.println("Error decrypting message: " + e.getMessage());
            return encryptedText; // Return original if decryption fails
        }
    }
    
    /**
     * Sanitize input to prevent XSS attacks
     * Removes or escapes dangerous HTML/JavaScript characters
     * 
     * @param input User input string
     * @return Sanitized string
     */
    public static String sanitizeInput(String input) {
        if (input == null) {
            return "";
        }
        
        // Remove HTML tags
        String sanitized = input.replaceAll("<", "&lt;")
                                .replaceAll(">", "&gt;")
                                .replaceAll("\"", "&quot;")
                                .replaceAll("'", "&#x27;")
                                .replaceAll("/", "&#x2F;");
        
        // Remove script tags and event handlers
        sanitized = sanitized.replaceAll("(?i)<script[^>]*>.*?</script>", "")
                            .replaceAll("(?i)javascript:", "")
                            .replaceAll("(?i)on\\w+\\s*=", "");
        
        return sanitized.trim();
    }
    
    /**
     * Prevent SQL injection by escaping special characters
     * 
     * @param input User input string
     * @return Escaped string safe for SQL queries
     */
    public static String escapeSQL(String input) {
        if (input == null) {
            return "";
        }
        
        return input.replace("\\", "\\\\")
                   .replace("'", "''")
                   .replace("\"", "\\\"")
                   .replace("\n", "\\n")
                   .replace("\r", "\\r")
                   .replace("\t", "\\t");
    }
    
    /**
     * Validate email format
     * 
     * @param email Email address to validate
     * @return true if email format is valid
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return email.matches(emailRegex);
    }
    
    /**
     * Validate username format (alphanumeric and underscore only)
     * 
     * @param username Username to validate
     * @return true if username format is valid
     */
    public static boolean isValidUsername(String username) {
        if (username == null || username.isEmpty() || username.length() < 3 || username.length() > 50) {
            return false;
        }
        
        return username.matches("^[a-zA-Z0-9_]+$");
    }
    
    /**
     * Generate secure random token for CSRF protection
     * 
     * @return Random token string
     */
    public static String generateToken() {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            String randomString = String.valueOf(System.currentTimeMillis()) + Math.random();
            byte[] hashBytes = md.digest(randomString.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hashBytes).substring(0, 32);
        } catch (NoSuchAlgorithmException e) {
            return String.valueOf(System.currentTimeMillis());
        }
    }
    
    /**
     * Check if string contains potential XSS attack patterns
     * 
     * @param input String to check
     * @return true if XSS pattern detected
     */
    public static boolean containsXSS(String input) {
        if (input == null) {
            return false;
        }
        
        String lowerInput = input.toLowerCase();
        return lowerInput.contains("<script") ||
               lowerInput.contains("javascript:") ||
               lowerInput.contains("onerror=") ||
               lowerInput.contains("onclick=") ||
               lowerInput.contains("onload=") ||
               lowerInput.contains("<iframe") ||
               lowerInput.contains("<img") && lowerInput.contains("onerror");
    }
    
    /**
     * Check if string contains potential SQL injection patterns
     * 
     * @param input String to check
     * @return true if SQL injection pattern detected
     */
    public static boolean containsSQLInjection(String input) {
        if (input == null) {
            return false;
        }
        
        String upperInput = input.toUpperCase();
        return upperInput.contains("' OR '1'='1") ||
               upperInput.contains("' OR 1=1") ||
               upperInput.contains("'; DROP TABLE") ||
               upperInput.contains("UNION SELECT") ||
               upperInput.contains("; --") ||
               upperInput.contains("' OR '") ||
               upperInput.contains("' AND '");
    }
}

