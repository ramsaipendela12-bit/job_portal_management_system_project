# Job Portal Management System

A full-stack web application built with **Spring Boot**, **Spring MVC**, **Spring Data JPA**, **Spring Security**, **Thymeleaf**, and **H2/MySQL** database.

## Features

### Job Seeker (Student)
- Register/Login with role-based access
- Browse and search jobs (by keyword, category, location, type)
- View job details and apply with cover letter
- Upload resume (PDF/DOC)
- Track application status (Applied → Shortlisted / Rejected)
- Edit profile and skills

### Employer
- Post new jobs with full details
- Edit/Delete (deactivate) jobs
- View applicants for each job
- Shortlist or reject candidates
- Dashboard with analytics (total jobs, applications, shortlisted)

### Admin
- View all users (students & employers)
- View all active jobs
- Delete users or deactivate jobs
- Dashboard with aggregate statistics

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Backend | Spring Boot 3.2, Spring MVC, Spring Security |
| ORM | Spring Data JPA (Hibernate) |
| Database | H2 (default) / MySQL |
| Frontend | Thymeleaf, HTML5, CSS3 |
| Validation | Jakarta Bean Validation (@NotNull, @Size, @Email) |
| Security | BCrypt password hashing, Role-based access (STUDENT, EMPLOYER, ADMIN) |
| Exception Handling | @ControllerAdvice with global handlers |

## Prerequisites

- **Java 17** or higher
- **Maven 3.8+**
- (Optional) **MySQL 8.0** if not using H2

## How to Run

### Option 1: Using H2 Database (Default - No Setup Required)

```bash
cd job-portal
mvn spring-boot:run
```

The app starts at **http://localhost:8080**

H2 Console: **http://localhost:8080/h2-console**
- JDBC URL: `jdbc:h2:file:./data/jobportal`
- Username: `sa`
- Password: (empty)

### Option 2: Using MySQL

1. Install MySQL and create database:
```sql
CREATE DATABASE jobportal;
```

2. Edit `src/main/resources/application.properties`:
   - Comment out H2 properties
   - Uncomment MySQL properties
   - Update username/password

3. Run:
```bash
mvn spring-boot:run
```

## Demo Credentials

| Role | Email | Password |
|------|-------|----------|
| Admin | admin@jobportal.com | admin123 |
| Employer | employer@techcorp.com | employer123 |
| Student | student@college.com | student123 |

## Project Structure

```
src/main/java/com/jobportal/
├── JobPortalApplication.java          # Main class
├── config/
│   ├── SecurityConfig.java            # Spring Security config
│   └── DataInitializer.java           # Sample data seeder
├── controller/
│   ├── HomeController.java            # Home, Login, Register
│   ├── StudentController.java         # Student operations
│   ├── EmployerController.java        # Employer operations
│   ├── AdminController.java           # Admin operations
│   └── JobController.java             # Public job browsing
├── entity/
│   ├── User.java                      # @Entity with roles
│   ├── Job.java                       # @Entity with relationships
│   ├── Application.java               # @Entity (Many-to-One)
│   ├── Role.java                      # Enum (STUDENT, EMPLOYER, ADMIN)
│   └── ApplicationStatus.java         # Enum (APPLIED, SHORTLISTED, REJECTED)
├── repository/
│   ├── UserRepository.java            # JPA Repository
│   ├── JobRepository.java             # Custom queries
│   └── ApplicationRepository.java     # Aggregate functions
├── service/
│   ├── UserService.java               # Business logic
│   ├── JobService.java
│   ├── ApplicationService.java
│   ├── FileStorageService.java        # Resume upload
│   └── CustomUserDetailsService.java  # Spring Security
└── exception/
    ├── ResourceNotFoundException.java
    ├── DuplicateResourceException.java
    └── GlobalExceptionHandler.java    # @ControllerAdvice
```

## Technical Highlights

- **Dependency Injection**: @Autowired throughout services and controllers
- **Spring MVC**: @Controller and @RequestMapping for page rendering
- **REST-style URLs**: Clean URL patterns for all operations
- **Spring Data JPA**: Entity mapping (@Entity, @Id, @Table), One-to-Many and Many-to-One relationships
- **Custom Queries**: @Query with JPQL for search and filtering
- **Validation**: @NotNull, @Size, @Email on entity fields
- **Security**: BCrypt password hashing, role-based access control
- **Exception Handling**: @ControllerAdvice for global error handling
- **File Upload**: MultipartFile for resume uploads
- **Thymeleaf**: Server-side rendering with fragments for reusable components
