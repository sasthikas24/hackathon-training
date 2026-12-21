# Assignment 7 – Spring Security and JWT

## Project Overview

A Spring Boot REST API demonstrating authentication and role-based authorization using Spring Security and JSON Web Tokens (JWT).

## Technologies Used

- Java 17
- Spring Boot 3.5.7
- Spring Security
- JWT (JJWT 0.12.6)
- Maven
- PowerShell

## Project Structure

```text
assignment-7/
│
├── pom.xml
├── README.md
├── explanation.md
├── output.txt
│
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── hackathon/
        │           └── security/
        │               ├── SecurityApplication.java
        │               ├── SecurityConfig.java
        │               ├── JwtService.java
        │               └── AuthController.java
        │
        └── resources/
            └── application.properties
```

## Implemented Features

1. Public login endpoint.
2. JWT generation after successful authentication.
3. JWT signature validation.
4. Token expiration validation.
5. Stateless session management.
6. BCrypt password hashing.
7. STUDENT role-based authorization.
8. ADMIN role-based authorization.
9. Rejection of invalid and missing tokens.

## API Endpoints

| Method | Endpoint | Access |
|---|---|---|
| POST | /api/auth/login | Public |
| GET | /api/student/profile | STUDENT |
| GET | /api/admin/dashboard | ADMIN |

## Test Credentials

**Student**
- Username: student_test
- Password: StudentTest@123

**Admin**
- Username: admin_test
- Password: AdminTest@123

These credentials are for assignment demonstration only.

## Configuration

JWT settings in application.properties:

```properties
spring.application.name=assignment-7
server.port=8080
jwt.secret=${JWT_SECRET}
jwt.expiration=900000
```

The JWT secret is supplied through an environment variable and should not be committed to Git.

## How to Run

### 1. Generate JWT secret in PowerShell

```powershell
$bytes = New-Object byte[] 32
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$rng.GetBytes($bytes)
$rng.Dispose()
$env:JWT_SECRET = [Convert]::ToBase64String($bytes)
```

### 2. Compile the project

```powershell
mvn compile
```

### 3. Start the application

```powershell
mvn spring-boot:run
```

Application URL:

http://localhost:8080

## Testing

The following scenarios were tested:

| Test | Expected Result |
|---|---|
| Student login | 200 OK |
| Student profile with JWT | 200 OK |
| Student accessing admin endpoint | 403 Forbidden |
| Admin login | 200 OK |
| Admin dashboard with JWT | 200 OK |
| Access without JWT | 401 Unauthorized |
| Access with invalid JWT | 401 Unauthorized |

## Documentation

- `explanation.md` – JWT authentication flow, token expiry, signature validation, refresh-token risks, and security review.
- `output.txt` – API test execution results.

## Conclusion

Successfully implemented and tested a Spring Security JWT-based REST API with authentication, token validation, stateless sessions, and role-based access control.