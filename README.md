#Role-Based Access Control (RBAC) System for Accessing Web Pages – Spring Boot & Spring Security

A web application demonstrating database-backed authentication and role-based authorization using **Spring Boot 4**, **Spring Security**, **BCrypt**, **Thymeleaf**, and **MySQL**.

## Overview

This project authenticates users against a MySQL database (`users` and `authorities` tables) instead of hardcoding credentials in memory. Passwords are stored using the **BCrypt** hashing algorithm. Access to specific pages is restricted based on the assigned user roles.

## Features

* **Database-Backed Authentication:** Uses Spring Security connected to MySQL (`users` and `authorities` tables).
* **BCrypt Password Hashing:** Secures user passwords using the BCrypt algorithm.
* **Role-Based Authorization (RBAC):** Restricts access to `/leaders` and `/systems` endpoints based on user roles (`EMPLOYEE`, `MANAGER`, `ADMIN`).
* **Custom Login & Logout:** Includes a custom login page (`/showLoginPage`), error handling for invalid credentials, and logout confirmation feedback.
* **Custom 403 Access Denied Page:** Displays a custom page when an authenticated user attempts to access a restricted area without the required role.
* **Server-Side Rendering:** Built with Thymeleaf templates and HTML/CSS.

## Tech Stack

* **Java**
* **Spring Boot 4**
* **Spring Security** (with BCrypt)
* **Thymeleaf**
* **MySQL**
* **HTML & CSS**

## Demo Users & Access Matrix

| Username | Roles | Accessible Pages |
| :--- | :--- | :--- |
| `aiden@sample` | `ROLE_EMPLOYEE` | Home Page (403 on restricted pages) |
| `bob@sample` | `ROLE_EMPLOYEE`, `ROLE_MANAGER` | Home Page, Leaders Portal (`/leaders`) |
| `chris@sample` | `ROLE_EMPLOYEE`, `ROLE_MANAGER`, `ROLE_ADMIN` | Home Page, Leaders Portal (`/leaders`), Systems Designs (`/systems`) |

## Database Setup

Ensure you have a MySQL database (e.g., `employee_directory`) with the following tables required by Spring Security:

```sql
CREATE TABLE `users` (
  `username` varchar(50) NOT NULL,
  `password` char(68) NOT NULL,
  `enabled` tinyint NOT NULL,
  PRIMARY KEY (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

CREATE TABLE `authorities` (
  `username` varchar(50) NOT NULL,
  `authority` varchar(50) NOT NULL,
  UNIQUE KEY `authorities_idx_1` (`username`,`authority`),
  CONSTRAINT `authorities_ibfk_1` FOREIGN KEY (`username`) REFERENCES `users` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
```

*(Store passwords in the `users` table with the `{bcrypt}` prefix followed by the BCrypt hash.)*

## How to Run

1. **Clone the repository:**

   ```bash
   git clone <your-repository-url>
   cd <repository-folder>
   ```
2. **Configure MySQL:** Update `src/main/resources/application.properties` with your MySQL database URL, username, and password.
3. **Run the application:** Run `DemosecurityApplication.java` from your IDE, or use Maven:

   ```bash
   ./mvnw spring-boot:run
   ```
4. **Access the app:** Open `http://localhost:8080/showLoginPage` in your browser.
