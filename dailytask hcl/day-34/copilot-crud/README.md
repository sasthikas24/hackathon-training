# Day 34 - Employee Management CRUD API

## Technologies Used
- Java 17
- Spring Boot 3.5.7
- Spring Web
- Spring Data JPA
- MySQL
- Jakarta Bean Validation
- Maven
- GitHub Copilot
- Visual Studio Code

## Project Description
This application provides a REST API to manage employee records, with request validation, DTO-based responses, duplicate-email handling, and centralized error responses.

## Employee Fields
- Employee ID
- Name
- Email
- Department
- Salary

## CRUD Operations
| HTTP Method | Endpoint | Operation |
|---|---|---|
| POST | /api/employees | Create employee |
| GET | /api/employees | Get all employees |
| GET | /api/employees/{id} | Get employee by ID |
| PUT | /api/employees/{id} | Update employee |
| DELETE | /api/employees/{id} | Delete employee |

## Validation Requirements
- Employee name is required and must contain at least 3 characters.
- Email is required and must be valid.
- Email must be unique.
- Department is required.
- Salary must be greater than zero.

## REST API Checklist
- Correct HTTP methods
- Appropriate HTTP status codes
- DTO-based request and response
- Input validation
- Global exception handling
- Duplicate email handling
- Resource not found handling
- Constructor injection
- Repository layer
- Service layer

## Build Verification
Command:
mvnw.cmd clean verify

## Database Configuration
The application connects to MySQL. Set `DB_PASSWORD` before starting the application. The following variables can override the default connection settings:

| Variable | Default |
|---|---|
| `DB_HOST` | `localhost` |
| `DB_PORT` | `3306` |
| `DB_NAME` | `employee_management` |
| `DB_USERNAME` | `root` |
| `DB_PASSWORD` | Required |

## API Endpoints

| HTTP Method | Endpoint | Success response |
|---|---|---|
| POST | `/api/employees` | `201 Created` with a `Location` header |
| GET | `/api/employees` | `200 OK` |
| GET | `/api/employees/{id}` | `200 OK` |
| PUT | `/api/employees/{id}` | `200 OK` |
| DELETE | `/api/employees/{id}` | `204 No Content` |

Invalid input returns `400 Bad Request`, a missing employee returns `404 Not Found`, and duplicate email returns `409 Conflict`.

## Code Review Improvements

1. Added positive employee ID validation.
2. Normalized email addresses by trimming whitespace
   and converting them to lowercase.
3. Added salary precision validation using @Digits.
4. Added handling for non-numeric employee IDs.
5. Added generic exception handling with HTTP 500 responses.

## Build Verification

- Maven clean compile: BUILD SUCCESS
- MySQL connection: Successful
- Spring Boot application startup: Successful
