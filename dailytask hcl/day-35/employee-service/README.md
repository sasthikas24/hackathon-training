# Day 35 — Service 1

## Overview
This project continues the Employee REST API work from Day 34. It demonstrates a layered Spring Boot service with REST endpoints, request validation, Spring Data JPA, Swagger UI, exception handling, and transaction management.

## Technology
- Java 17
- Spring Boot 3.5.7
- Maven
- Spring Web
- Spring Data JPA
- Jakarta Bean Validation
- H2 in-memory database
- Springdoc OpenAPI / Swagger UI

H2 is used so the project can start without installing or configuring MySQL. The database is in memory and resets when the application stops.

## Project structure
```text
employee-service/
├── pom.xml
├── README.md
├── output.txt
├── code-review.md
└── src/
    └── main/
        ├── java/com/hackathon/day35/
        │   ├── EmployeeServiceApplication.java
        │   ├── Employee.java
        │   ├── EmployeeRequest.java
        │   ├── EmployeeRepository.java
        │   ├── EmployeeService.java
        │   ├── EmployeeController.java
        │   ├── EmployeeNotFoundException.java
        │   ├── DuplicateEmailException.java
        │   └── GlobalExceptionHandler.java
        └── resources/application.properties
```

## Run the application
Open PowerShell in this folder and run:

```powershell
mvn clean package
mvn spring-boot:run
```

The application runs at `http://localhost:8080`.

## Swagger
Open `http://localhost:8080/swagger-ui.html` to view and try the endpoints.

## REST endpoints

| Method | Endpoint | Purpose | Success |
|---|---|---|---|
| GET | `/api/employees` | List employees | 200 |
| GET | `/api/employees/{id}` | Get one employee | 200 |
| POST | `/api/employees` | Create employee | 201 |
| PUT | `/api/employees/{id}` | Update employee | 200 |
| DELETE | `/api/employees/{id}` | Delete employee | 204 |

### Example request body
```json
{
  "name": "Ananya Kumar",
  "email": "ananya@example.com",
  "department": "Engineering",
  "salary": 45000.00
}
```

## Validation and error handling
- Name, email, and department are mandatory.
- Email must have a valid email format and must be unique.
- Salary is mandatory and must be greater than zero.
- Missing employee returns HTTP 404.
- Duplicate email returns HTTP 409.
- Invalid request fields return HTTP 400.
- Database constraint conflicts return a generic HTTP 409 response.

## Layer responsibilities
- Controller: maps HTTP requests and validates request DTOs.
- Service: contains business rules and transaction boundaries.
- Repository: performs database operations through `JpaRepository`.
- Entity: maps the Employee object to the `employees` table.
- Request DTO: defines and validates incoming data.
- Global exception handler: converts expected errors into consistent HTTP responses.

## Transaction management
The service class uses `@Transactional(readOnly = true)` by default for read operations. Create, update, and delete methods override this with `@Transactional`. If a runtime exception occurs during a write operation, Spring rolls the transaction back.

## Database console
H2 console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:day35db`
- Username: `sa`
- Password: leave blank

## Verification
Run `mvn clean test` or `mvn clean package`. Follow `output.txt` for the verification checklist and example requests. Replace its pending status entries with actual terminal/API results after running the project.
