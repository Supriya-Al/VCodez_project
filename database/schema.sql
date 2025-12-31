-- =====================================================
-- Aegis Gateway Security System - Database Schema
-- MySQL Version: 5.1 SAFE (Fully Compatible)
-- =====================================================

-- Step 1: Create and Use Database
CREATE DATABASE IF NOT EXISTS aegis_gateway_db;
USE aegis_gateway_db;

-- ===================== USERS TABLE ===================
DROP TABLE IF EXISTS users;

CREATE TABLE users (
    user_id INT NOT NULL AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100),
    full_name VARCHAR(100),
    user_rank VARCHAR(50),
    role VARCHAR(20),
    is_active TINYINT(1) DEFAULT 1,
    created_at DATETIME,
    last_login DATETIME,
    PRIMARY KEY (user_id),
    INDEX idx_username (username),
    INDEX idx_role (role)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ===================== MESSAGES TABLE ================
DROP TABLE IF EXISTS messages;

CREATE TABLE messages (
    message_id INT NOT NULL AUTO_INCREMENT,
    sender_id INT NOT NULL,
    sender_name VARCHAR(100),
    sender_role VARCHAR(20),
    recipient_role VARCHAR(20),
    subject VARCHAR(255),
    content TEXT,
    encrypted_content TEXT,
    message_type VARCHAR(20),
    priority VARCHAR(20),
    sent_time DATETIME,
    delivered_time DATETIME,
    status VARCHAR(20),
    is_encrypted TINYINT(1) DEFAULT 1,
    encryption_key VARCHAR(255),
    PRIMARY KEY (message_id),
    FOREIGN KEY (sender_id) REFERENCES users(user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ===================== ACTIVITY LOGS TABLE ===========
DROP TABLE IF EXISTS activity_logs;

CREATE TABLE activity_logs (
    log_id INT NOT NULL AUTO_INCREMENT,
    user_id INT,
    username VARCHAR(50),
    action VARCHAR(100),
    action_type VARCHAR(50),
    description TEXT,
    ip_address VARCHAR(45),
    user_agent VARCHAR(255),
    status VARCHAR(20),
    log_time DATETIME,
    PRIMARY KEY (log_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ===================== SECURITY EVENTS TABLE =========
DROP TABLE IF EXISTS security_events;

CREATE TABLE security_events (
    event_id INT NOT NULL AUTO_INCREMENT,
    event_type VARCHAR(50),
    ip_address VARCHAR(45),
    user_agent VARCHAR(255),
    request_url VARCHAR(500),
    description TEXT,
    severity VARCHAR(20),
    is_blocked TINYINT(1) DEFAULT 0,
    event_time DATETIME,
    PRIMARY KEY (event_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ===================== INSERT USERS ==================
INSERT INTO users (username, password, email, full_name, user_rank, role, is_active)
VALUES
('admin', SHA2('admin123', 256), 'admin@aegis.mil', 'System Administrator', 'General', 'ADMIN', 1),
('top_officer1', SHA2('top123', 256), 'top1@aegis.mil', 'Colonel John Smith', 'Colonel', 'TOP_LEVEL', 1),
('mid_officer1', SHA2('mid123', 256), 'mid1@aegis.mil', 'Major Jane Doe', 'Major', 'MID_LEVEL', 1),
('bottom_officer1', SHA2('bottom123', 256), 'bottom1@aegis.mil', 'Captain Bob Wilson', 'Captain', 'BOTTOM_LEVEL', 1);

-- =====================================================
-- Verification Query (Run this to verify)
-- =====================================================
-- SHOW TABLES;
-- SELECT username, role, user_rank FROM users;
-- =====================================================
