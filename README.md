# 🏦 Banking Wallet System

A production-grade **Banking & Wallet REST API** built with Spring Boot, featuring JWT authentication, fund transfers, and transaction history.

## 🚀 Tech Stack

| Technology | Usage |
|---|---|
| Java 17 | Programming Language |
| Spring Boot 3.x | Backend Framework |
| Spring Security + JWT | Authentication & Authorization |
| Spring Data JPA | Database ORM |
| MySQL | Database |
| Swagger UI | API Documentation |
| Lombok | Code Generation |
| Maven | Build Tool |

## ✨ Features

- ✅ User Registration & Login with JWT
- ✅ Role-based Access Control (Admin/User)
- ✅ Account Creation & Management
- ✅ Deposit & Withdrawal
- ✅ Concurrent Fund Transfer with @Transactional
- ✅ Transaction History
- ✅ Swagger UI API Documentation


## 🔧 Setup & Installation

### Prerequisites
- Java 17+
- MySQL 8.0+
- Maven 3.x

### Steps

**1. Database setup**
```sql
CREATE DATABASE banking_db;
```

**2. Configure application.properties**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/banking_db
spring.datasource.username=root
spring.datasource.password=your_password
jwt.secret=your_secret_key
jwt.expiration=86400000
```

**3. Run the application**
```
mvn spring-boot:run
```

**4. Access Swagger UI**
```
http://localhost:8080/swagger-ui/index.html
```

## 📌 API Endpoints

### Auth APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | /api/auth/register | Register new user |
| POST | /api/auth/login | Login & get JWT token |

### Account APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | /api/accounts/create | Create new account |
| POST | /api/accounts/deposit | Deposit amount |
| POST | /api/accounts/withdraw | Withdraw amount |
| GET | /api/accounts/my-accounts | Get all accounts |

### Transaction APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | /api/transactions/transfer | Fund transfer |
| GET | /api/transactions/my-history | Transaction history |

## 🔐 Authentication

All APIs (except register/login) require JWT token:


