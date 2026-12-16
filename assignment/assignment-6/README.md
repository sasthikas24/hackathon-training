# Student Management REST API

## Project Overview
Spring Boot REST API for managing student records.

## Technologies
- Java 17
- Spring Boot 3.5.7
- Spring Web
- Spring Data JPA
- Bean Validation
- H2 Database
- Maven
- OpenAPI / Swagger UI

## Architecture
- Entity: Student
- DTO: StudentRequest, StudentResponse
- Repository: StudentRepository
- Service: StudentService
- Controller: StudentController
- Exception: GlobalExceptionHandler
- Configuration: OpenAPIConfig

## REST Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/students | Create student |
| GET | /api/students | Get all students |
| GET | /api/students/{id} | Get student by ID |
| PUT | /api/students/{id} | Full update |
| PATCH | /api/students/{id} | Partial update |
| DELETE | /api/students/{id} | Delete student |

## Validation
- Name: required, 2-50 characters
- Email: valid and unique
- Age: between 16 and 60
- Course: required

## Exception Handling
GlobalExceptionHandler handles validation errors, missing students, duplicate records, and unexpected errors.

## API Documentation
Swagger UI: http://localhost:8085/swagger-ui.html

OpenAPI JSON: http://localhost:8085/api-docs

## Database
H2 in-memory database.

JDBC URL: jdbc:h2:mem:studentdb

H2 Console: http://localhost:8085/h2-console

Username: sa
Password: blank

## Run Application
mvn spring-boot:run

## Build
mvn clean package

## Test Results
POST, GET, PUT, PATCH, DELETE, validation, and exception handling tested.
