# Day 37 — Secure the Books API

## Objective
Secure a Spring Boot Books REST API with database-backed users, BCrypt password hashing, `USER` and `ADMIN` roles, URL authorization, method-level authorization, and custom JSON responses for HTTP 401 and 403.

## Technology
- Java 17
- Spring Boot 3.5.6
- Spring Security
- Spring Data JPA
- H2 file database
- BCrypt
- Swagger UI / OpenAPI
- Maven

## Project structure
```text
day-37-secure-books-api/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/com/hcl/books/
        │   ├── SecureBooksApiApplication.java
        │   ├── config/SecurityConfig.java
        │   ├── controller/AuthController.java
        │   ├── controller/BookController.java
        │   ├── dto/ErrorResponse.java
        │   ├── dto/RegisterRequest.java
        │   ├── model/AppUser.java
        │   ├── model/Book.java
        │   ├── repository/AppUserRepository.java
        │   ├── repository/BookRepository.java
        │   ├── security/CustomUserDetailsService.java
        │   └── service/UserService.java
        └── resources/application.properties
```

## Run the application
From this project directory:

```powershell
mvn clean package
mvn spring-boot:run
```

The application runs at `http://localhost:8083`.

Swagger UI: `http://localhost:8083/swagger-ui/index.html`

H2 console: `http://localhost:8083/h2-console`

H2 JDBC URL: `jdbc:h2:file:./data/booksdb`  
Username: `sa`  
Password: leave blank.

## Development accounts
Two accounts are inserted at startup if they do not already exist:

| Username | Password | Role |
|---|---|---|
| admin | Admin@123 | ADMIN |
| user | User@123 | USER |

These are development-only credentials. Change them before any deployment.

## API endpoints and access

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/register` | Public; new accounts receive USER role |
| GET | `/api/books` | USER or ADMIN |
| GET | `/api/books/{id}` | USER or ADMIN |
| POST | `/api/books` | ADMIN only |
| PUT | `/api/books/{id}` | ADMIN only |
| DELETE | `/api/books/{id}` | ADMIN only |

Authentication uses HTTP Basic. In Swagger, use the Authorize control and enter the username and password.

## Example requests

Register a user:

```http
POST /api/auth/register
Content-Type: application/json

{
  "username": "student1",
  "password": "Student@123"
}
```

Create a book as ADMIN:

```http
POST /api/books
Content-Type: application/json
Authorization: Basic <admin credentials>

{
  "title": "Spring Security Basics",
  "author": "Training Team",
  "price": 499.00
}
```

## Expected security checks

1. Request a protected endpoint without credentials: `401 Unauthorized` with JSON.
2. Request `GET /api/books` as USER: `200 OK`.
3. Request `POST /api/books` as USER: `403 Forbidden` with JSON.
4. Request `POST /api/books` as ADMIN: `201 Created`.
5. Register a new account and inspect `APP_USERS`: password values are BCrypt hashes, not plain text.

## Security implementation notes
- User records are stored in the H2 database.
- Passwords are encoded using `BCryptPasswordEncoder`.
- Registration does not accept a role from the client; new users are always assigned `USER`.
- `SecurityFilterChain` configures URL-based rules.
- `@PreAuthorize` protects write methods as a second authorization layer.
- Custom handlers return JSON for unauthenticated and forbidden requests.
- CSRF is disabled for this stateless-style REST demo; do not copy that choice blindly into a browser session application.
- The default credentials are for local assignment demonstration only.

## Submission evidence
Capture screenshots of:
- Swagger UI showing the Books endpoints.
- Successful USER GET request.
- USER write request returning 403.
- ADMIN write request succeeding.
- H2 `APP_USERS` rows showing BCrypt password hashes.

Place screenshots and an `output.md` file in a `submission` folder before submitting.
