# 🛡️ Aegis Gateway Security System

**A Contemporary Guideline Based Aegis Mechanism for Gateway**

A secure web-based communication system for hierarchical organizations, replacing insecure phone and radio communication with encrypted, tamper-proof messaging.

---

## 📋 Project Overview

This system provides secure web-based communication and data transmission for hierarchical organizations (top-level to bottom-level officers). It implements comprehensive security measures to prevent XSS attacks, SQL injection, code reuse attacks, and script injection.

### Key Features

- ✅ **Secure Authentication** - SHA-256 password hashing
- ✅ **Message Encryption** - AES encryption for all messages
- ✅ **XSS Protection** - Input sanitization and Content Security Policy
- ✅ **SQL Injection Prevention** - Parameterized queries and input validation
- ✅ **Activity Logging** - Complete audit trail of all activities
- ✅ **Role-Based Access Control** - Admin, Top-Level, Mid-Level, Bottom-Level
- ✅ **JavaScript Security Policy** - Custom JSCSP-like mechanism
- ✅ **Cookie Protection** - Secure, HTTP-only cookies
- ✅ **Central Monitoring** - Admin panel for system oversight

---

## 🛠️ Technology Stack

### Backend
- **Language**: Java 8 (JDK 1.8)
- **Framework**: J2EE (Java Servlets)
- **Build Tool**: Apache Maven
- **Server**: Apache Tomcat 8/9

### Frontend
- **HTML5** - Structure
- **CSS3** - Styling
- **JavaScript** - Client-side logic with security policies
- **JSP** - Server-side rendering

### Database
- **MySQL 5.1+**
- **Database Tool**: HeidiSQL

### Development Environment
- **IDE**: Eclipse IDE for Enterprise Java and Web Developers
- **OS**: Windows 7/8/10

---

## 📁 Project Structure

```
aegis-gateway/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/aegis/
│   │   │       ├── model/          # Model classes (User, Message, ActivityLog)
│   │   │       ├── dao/            # Data Access Objects
│   │   │       ├── service/        # Service layer (business logic)
│   │   │       ├── servlet/        # Servlets (controllers)
│   │   │       ├── filter/         # Security filters
│   │   │       └── util/           # Utility classes (Security, Database)
│   │   └── webapp/
│   │       ├── WEB-INF/
│   │       │   └── web.xml        # Deployment descriptor
│   │       ├── css/
│   │       │   └── style.css       # Main stylesheet
│   │       ├── js/
│   │       │   ├── security-policy.js  # JavaScript security policy
│   │       │   ├── login.js
│   │       │   ├── dashboard.js
│   │       │   ├── compose.js
│   │       │   └── admin.js
│   │       ├── index.jsp           # Home page
│   │       ├── login.jsp            # Login page
│   │       ├── dashboard.jsp        # User dashboard
│   │       ├── compose.jsp          # Message composer
│   │       ├── admin.jsp            # Admin panel
│   │       └── error.jsp            # Error page
├── database/
│   └── schema.sql                   # Database schema
├── pom.xml                          # Maven configuration
└── README.md                        # This file
```

---

## 🚀 Installation & Setup

### Prerequisites

1. **Java Development Kit (JDK) 8**
   - Download from: https://www.oracle.com/java/technologies/javase/javase8-archive-downloads.html
   - Set JAVA_HOME environment variable

2. **Apache Maven**
   - Download from: https://maven.apache.org/download.cgi
   - Add to PATH

3. **Apache Tomcat 8 or 9**
   - Download from: https://tomcat.apache.org/download-90.cgi
   - Extract to a directory (e.g., `C:\apache-tomcat-9.0`)

4. **MySQL Server 5.1+**
   - Download from: https://dev.mysql.com/downloads/mysql/
   - Install and start MySQL service

5. **HeidiSQL** (Database Tool)
   - Download from: https://www.heidisql.com/download.php

6. **Eclipse IDE**
   - Download Eclipse IDE for Enterprise Java and Web Developers
   - Install from: https://www.eclipse.org/downloads/

### Step 1: Database Setup

1. Open **HeidiSQL**
2. Connect to your MySQL server (usually `localhost:3306`)
3. Open the SQL file: `database/schema.sql`
4. Execute the entire script
5. Verify database `aegis_gateway_db` is created with tables:
   - `users`
   - `messages`
   - `activity_logs`
   - `security_events`

### Step 2: Configure Database Connection

Edit `src/main/java/com/aegis/util/DatabaseConnection.java`:

```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/aegis_gateway_db";
private static final String DB_USER = "root";        // Your MySQL username
private static final String DB_PASSWORD = "root";    // Your MySQL password
```

### Step 3: Build Project

#### Using Maven Command Line:
```bash
cd C:\NS\vcodes
mvn clean package
```

#### Using Eclipse:
1. Import project: **File → Import → Maven → Existing Maven Projects**
2. Select project folder
3. Right-click project → **Maven → Update Project**
4. Right-click project → **Run As → Maven build...**
5. Enter goal: `clean package`
6. Click **Run**

### Step 4: Deploy to Tomcat

#### Method 1: Eclipse Deployment
1. In Eclipse, go to **Window → Show View → Servers**
2. Right-click → **New → Server**
3. Select **Apache → Tomcat v9.0 Server**
4. Browse to your Tomcat installation directory
5. Click **Next**
6. Add your project to the server
7. Click **Finish**
8. Start the server

#### Method 2: Manual Deployment
1. Copy `target/aegis-gateway.war` to Tomcat's `webapps` folder
2. Start Tomcat: `bin/startup.bat` (Windows) or `bin/startup.sh` (Linux)
3. Wait for deployment

### Step 5: Access Application

- **URL**: `http://localhost:8080/aegis-gateway/`
- **Login Page**: `http://localhost:8080/aegis-gateway/login`

---

## 👤 Default Credentials

After running `schema.sql`, you can login with:

| Username | Password | Role |
|----------|----------|------|
| `admin` | `admin123` | ADMIN |
| `top_officer1` | `top123` | TOP_LEVEL |
| `mid_officer1` | `mid123` | MID_LEVEL |
| `bottom_officer1` | `bottom123` | BOTTOM_LEVEL |

**⚠️ Important**: Change default passwords in production!

---

## 🔐 Security Features

### 1. Input Sanitization
- All user inputs are sanitized to prevent XSS attacks
- HTML tags are escaped
- JavaScript code is blocked

### 2. SQL Injection Prevention
- Parameterized queries (PreparedStatement)
- Input validation and escaping
- Pattern detection for SQL injection attempts

### 3. Message Encryption
- AES encryption for all message content
- Encrypted storage in database
- Secure key generation

### 4. JavaScript Security Policy
- Custom JSCSP-like mechanism
- Blocks dangerous functions (eval, Function, etc.)
- Monitors DOM modifications
- Validates all inputs

### 5. Cookie Protection
- HTTP-only cookies
- Secure cookie configuration
- Protection against XSS cookie theft

### 6. Content Security Policy
- CSP headers set via filter
- Restricts resource loading
- Prevents inline script execution

### 7. Activity Logging
- Complete audit trail
- IP address tracking
- User agent logging
- Failed attempt monitoring

---

## 📊 System Architecture

### MVC Architecture

```
┌─────────────┐
│   JSP View  │  (Presentation Layer)
└──────┬──────┘
       │
┌──────▼──────┐
│   Servlet   │  (Controller Layer)
└──────┬──────┘
       │
┌──────▼──────┐
│   Service   │  (Business Logic Layer)
└──────┬──────┘
       │
┌──────▼──────┐
│     DAO     │  (Data Access Layer)
└──────┬──────┘
       │
┌──────▼──────┐
│   Database  │  (Data Layer)
└─────────────┘
```

### Layer Responsibilities

1. **View (JSP)**: User interface, form rendering
2. **Controller (Servlet)**: Request handling, session management
3. **Service**: Business logic, validation, orchestration
4. **DAO**: Database operations, SQL queries
5. **Model**: Data entities (User, Message, ActivityLog)

---

## 🔄 System Workflow

### User Login Flow
1. User enters credentials
2. SecurityFilter validates input
3. LoginServlet processes request
4. UserService authenticates user
5. UserDAO queries database
6. Session created on success
7. Redirect to dashboard

### Message Sending Flow
1. User composes message
2. JavaScript validates input
3. MessageServlet receives request
4. MessageService validates and encrypts
5. MessageDAO stores in database
6. ActivityLogDAO logs activity
7. Success confirmation

---

## 📝 Database Schema

### Users Table
- `user_id` (PK)
- `username` (UNIQUE)
- `password` (HASHED)
- `email`
- `full_name`
- `rank`
- `role` (ADMIN, TOP_LEVEL, MID_LEVEL, BOTTOM_LEVEL)
- `is_active`
- `created_at`, `updated_at`, `last_login`

### Messages Table
- `message_id` (PK)
- `sender_id` (FK)
- `sender_name`, `sender_role`
- `recipient_role`
- `subject`, `content`
- `encrypted_content`
- `message_type` (MESSAGE, PLAN, UPDATE)
- `priority` (LOW, MEDIUM, HIGH, URGENT)
- `status` (SENT, DELIVERED, READ)
- `sent_time`, `delivered_time`

### Activity Logs Table
- `log_id` (PK)
- `user_id` (FK, nullable)
- `username`
- `action`, `action_type`
- `description`
- `ip_address`, `user_agent`
- `status` (SUCCESS, FAILED, BLOCKED)
- `timestamp`

---

## 🧪 Testing

### Manual Testing Checklist

- [ ] User login with valid credentials
- [ ] User login with invalid credentials
- [ ] Send message to different role levels
- [ ] View messages in dashboard
- [ ] Admin panel access (admin only)
- [ ] Activity logs viewing
- [ ] Logout functionality
- [ ] XSS attack prevention
- [ ] SQL injection prevention
- [ ] Session timeout

---

## 🐛 Troubleshooting

### Problem: Database Connection Error
**Solution**: 
- Check MySQL is running
- Verify database credentials in `DatabaseConnection.java`
- Ensure database `aegis_gateway_db` exists

### Problem: Port 8080 Already in Use
**Solution**:
- Stop other applications using port 8080
- Or change Tomcat port in `server.xml`

### Problem: ClassNotFoundException
**Solution**:
- Clean and rebuild project: `mvn clean package`
- Ensure all dependencies are downloaded
- Check `pom.xml` for correct dependencies

### Problem: JSP Not Rendering
**Solution**:
- Check JSP files are in `src/main/webapp/`
- Verify `web.xml` servlet mappings
- Check Tomcat logs for errors

---

## 📈 Future Enhancements

1. **Blockchain-Based Secure Storage**
   - Immutable message records
   - Distributed ledger for audit trail
   - Tamper-proof message history

2. **Unique Key Generation**
   - Per-message encryption keys
   - Key rotation mechanism
   - Secure key distribution

3. **Handling Millions of Records**
   - Database indexing optimization
   - Pagination for large datasets
   - Caching mechanism
   - Load balancing

4. **Advanced Security Features**
   - Two-factor authentication (2FA)
   - Biometric authentication
   - Advanced threat detection
   - Real-time security monitoring

5. **Performance Improvements**
   - Connection pooling
   - Query optimization
   - CDN for static resources
   - Gzip compression

---

## 📄 License

This project is developed for educational and demonstration purposes.

---

## 👥 Development Team

**Aegis Gateway Security System Development Team**

---

## 📞 Support

For issues or questions:
1. Check the troubleshooting section
2. Review the code comments
3. Check Tomcat logs: `logs/catalina.out`

---

## ✅ SDLC Compliance

This project follows the Software Development Life Cycle (SDLC):

1. ✅ **Requirement Analysis** - Complete requirements documented
2. ✅ **Feasibility Study** - Technology stack validated
3. ✅ **System Design** - MVC architecture implemented
4. ✅ **Coding** - All modules coded with comments
5. ✅ **Testing** - Manual testing checklist provided
6. ✅ **Deployment** - Deployment guide included
7. ✅ **Maintenance** - Code structure supports maintenance

---

**🛡️ Secure. Reliable. Efficient. Aegis Gateway Security System.**

