# Day 30 - REST API Validation and Global Exception Handling

## Objective

Add request validation to the Books REST API, implement a custom ISBN validator, and return structured validation errors using Spring Boot ProblemDetail.

## Technologies

- Java 17
- Spring Boot 3.5.6
- Maven
- Jakarta Bean Validation
- REST API
- JSON and XML

## Features Implemented

### 1. DTO Validation

Created `BookRequest` to receive and validate incoming book data.

| Field | Validation |
|---|---|
| title | Must not be blank; maximum 200 characters |
| authorId | Required and must be positive |
| isbn | Required and must be a valid ISBN-10 or ISBN-13 |
| price | Must be greater than zero |

### 2. Custom ISBN Validation

Created:
- `ValidIsbn.java` - Custom validation annotation.
- `IsbnValidator.java` - Implements ISBN validation logic.

The validator:
- Supports ISBN-10 and ISBN-13.
- Accepts spaces and hyphens by removing them before validation.
- Checks ISBN length and permitted characters.
- Validates the ISBN checksum.

### 3. Global Exception Handling

Created `GlobalExceptionHandler` using `@RestControllerAdvice`.

It handles `MethodArgumentNotValidException` and returns:
- HTTP status 400
- ProblemDetail response
- A list of field errors containing field names and validation messages.

### 4. API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | /api/books | Get all books |
| GET | /api/books/{id} | Get a book |
| POST | /api/books | Create a book |
| PUT | /api/books/{id} | Update a book |
| PATCH | /api/books/{id} | Partially update a book |
| DELETE | /api/books/{id} | Delete a book |
| GET | /api/books/search | Search books |

Note: DTO validation is applied to POST and PUT. PATCH continues to use its existing Map-based request implementation.

## Validation Response Example

An invalid POST request returns HTTP 400 with a response similar to:

    {
      "type": "about:blank",
      "title": "Validation Failed",
      "status": 400,
      "detail": "One or more fields contain invalid values.",
      "fieldErrors": [
        {
          "field": "price",
          "message": "Price must be greater than zero."
        },
        {
          "field": "isbn",
          "message": "Invalid ISBN format."
        }
      ]
    }

## Run the Application

    mvn spring-boot:run

Server: http://localhost:8083

## Compile and Package

    mvn clean package

## Dependencies

- spring-boot-starter-web
- jackson-dataformat-xml
- spring-boot-starter-validation

