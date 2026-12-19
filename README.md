# Attendance Management System

## 1. Project Overview

The **Attendance Management System** is a web-based application developed using Java, JSP, Servlets, JDBC, and MySQL.

The main purpose of this project is to manage student attendance digitally instead of using traditional paper-based attendance registers.

The admin can add, view, update, delete, and search attendance records. The system also provides a dashboard to display total attendance records, present students today, and absent students today.

## 2. Project Objectives

- To maintain student attendance records digitally.
- To reduce manual attendance work.
- To provide easy access to attendance information.
- To allow administrators to manage attendance records.
- To search attendance records easily.
- To display attendance details through a dashboard.

## 3. Features

- Admin login and registration.
- Admin dashboard.
- View total attendance records.
- View present and absent records for today.
- Add new attendance records.
- View attendance records.
- Edit attendance records.
- Delete attendance records.
- Search attendance by student name, roll number, or status.
- Attendance statuses: PRESENT, ABSENT, and LATE.
- Logout functionality.

## 4. Technology Stack

| Technology      | Purpose                  |
| --------------- | ------------------------ |
| Java            | Backend programming      |
| JSP             | Dynamic web pages        |
| Servlets        | Request handling         |
| JDBC            | Database connectivity    |
| MySQL           | Database                 |
| HTML            | Web page structure       |
| CSS             | Web page styling         |
| JSTL            | JSP standard tag library |
| Apache Tomcat 9 | Web server               |
| Eclipse IDE     | Development environment  |

## 5. Project Architecture

The project follows a layered architecture.

**Architecture Flow:**

        USER / ADMIN
             |
             v
        JSP PAGES
             |
             v
      SERVLET CONTROLLER
             |
             v
       SERVICE LAYER
             |
             v
         DAO LAYER
             |
             v
       JDBC CONNECTION
             |
             v
       MYSQL DATABASE

### Layers

- **View Layer:** JSP pages display the user interface.
- **Controller Layer:** Servlets handle user requests.
- **Service Layer:** Handles application business logic.
- **DAO Layer:** Performs database operations.
- **Model Layer:** Contains Java model classes.
- **Utility Layer:** Handles database connectivity.

## 6. Project Modules

### Login Module

- Admin can log in using email and password.
- Validates login credentials.
- Creates a user session after successful login.

### Registration Module

- Allows users to register.
- Checks duplicate email addresses.

### Dashboard Module

- Displays total attendance records.
- Displays present students today.
- Displays absent students today.

### Attendance Management Module

- Add attendance records.
- View attendance records.
- Update attendance records.
- Delete attendance records.
- Search attendance records.

### Student Management Module

- Manages student account information.
- Provides student-related operations through the student service and DAO layers.

## 7. CRUD Operations

CRUD stands for Create, Read, Update, and Delete.

| Operation | Description                      |
| --------- | -------------------------------- |
| Create    | Add new attendance records       |
| Read      | View attendance records          |
| Update    | Edit existing attendance records |
| Delete    | Delete attendance records        |

## 8. Database Design

**Database Name:** `attendance_management`

The project uses two main tables.

### 1. students

This table stores user account information.

| Column Name | Data Type    | Description    |
| ----------- | ------------ | -------------- |
| id          | INT          | Primary key    |
| fullname    | VARCHAR(100) | Full name      |
| email       | VARCHAR(120) | Unique email   |
| password    | VARCHAR(255) | Password       |
| contact     | VARCHAR(20)  | Contact number |
| role        | VARCHAR(20)  | User role      |

### 2. attendance_records

This table stores attendance information.

| Column Name     | Data Type    | Description           |
| --------------- | ------------ | --------------------- |
| id              | INT          | Primary key           |
| student_name    | VARCHAR(100) | Student name          |
| roll_number     | VARCHAR(40)  | Student roll number   |
| attendance_date | DATE         | Attendance date       |
| status          | ENUM         | PRESENT, ABSENT, LATE |
| remarks         | VARCHAR(500) | Additional remarks    |
| created_at      | TIMESTAMP    | Record creation time  |

## 9. Application URL Mappings

| URL                   | Method   | Purpose                  |
| --------------------- | -------- | ------------------------ |
| /login                | POST     | User login               |
| /register             | POST     | User registration        |
| /logout               | POST     | User logout              |
| /attendance/dashboard | GET      | Display dashboard        |
| /attendance/list      | GET      | View attendance records  |
| /attendance/new       | GET      | Open attendance form     |
| /attendance/edit?id=  | GET      | Edit attendance record   |
| /attendance/save      | POST     | Save attendance record   |
| /attendance/update    | POST     | Update attendance record |
| /attendance/delete    | POST     | Delete attendance record |
| /students/\*          | GET/POST | Student management       |

## 10. Security and Error Handling

- Session-based authentication.
- Authentication filter protects restricted pages.
- Admin role is checked for attendance management.
- PreparedStatement is used for database queries.
- Try-with-resources is used for database resources.
- JSTL c\:out is used for output escaping.
- HTTP-only cookies are used.
- Session timeout is set to 20 minutes.
- Error handling is implemented using exception classes and an error page.

## 11. Installation and Execution

### Requirements

- Java JDK 17
- Eclipse IDE
- Apache Tomcat 9
- MySQL Server
- MySQL Workbench
- MySQL Connector/J
- JSTL library

### Steps to Run the Project

1. Open Eclipse IDE.
2. Import the project using **Existing Projects into Workspace**.
3. Open MySQL Workbench.
4. Execute the `database/attendance_management.sql` file.
5. Open `DBConnection.java`.
6. Update the MySQL password according to your local database configuration.
7. Configure Apache Tomcat 9 in Eclipse.
8. Make sure the required MySQL Connector/J and JSTL JAR files are available in `WEB-INF/lib`.
9. Run the project on the Tomcat server.
10. Open the application in your browser.
11. Log in using the admin credentials.

## 12. Demo Login Credentials

**Email:** `admi`n\@portal.com

**Password:** Admin\@123

Change the demo credentials after logging in.

## 13. Testing

The following test cases are used to check the application:

- Verify login with valid credentials.
- Verify login with invalid credentials.
- Check duplicate email registration.
- Check access to protected pages.
- Add a new attendance record.
- Update an attendance record.
- Delete an attendance record.
- Search attendance using roll number.
- Check attendance status.
- Verify session timeout.
- Verify logout functionality.

## 14. Limitations

- Passwords are stored in plain text in this starter project.
- Database credentials are configured in DBConnection.java.
- Attendance records are not linked through a foreign key to the students table.
- Attendance management is handled by the admin.
- Attendance percentage and report generation are not implemented.

## 15. Future Enhancements

- Implement BCrypt or Argon2 password hashing.
- Add student self-service functionality.
- Add attendance percentage calculation.
- Generate monthly and subject-wise reports.
- Export reports to Excel and PDF.
- Add notification functionality.
- Add dashboard charts.
- Use connection pooling and external database configuration.
- Develop Spring Boot REST APIs.

## 16. Conclusion

The Attendance Management System provides a digital solution for managing student attendance records. It helps administrators add, view, update, delete, and search attendance information easily.

The project uses Java, JSP, Servlets, JDBC, and MySQL to manage attendance records and user information.

## 17. References

- Oracle Java SE 17 Documentation
- Java Servlet 4.0 Specification
- JavaServer Pages Documentation
- Apache Tomcat 9 Documentation
- MySQL Documentation
- MySQL Connector/J Documentation

## 18. Project Credits

**Developed By:** Boya Mounika
**Roll Number:** CGH3753
**Batch Number:** JFS-058
**Training Institute:** Codegnan Hyderabad
**Under the Guidance of:** Sathya Sir

**Project:** Attendance Management System
