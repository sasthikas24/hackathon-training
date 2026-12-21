# Day 31 - API Documentation

## Project Name
Books REST API Documentation

## Objective
Document REST API endpoints using OpenAPI 3.0 and Swagger UI.

## Technologies Used
- Java 17
- Spring Boot 3.5.6
- Maven 3.10.2
- Springdoc OpenAPI 2.8.14
- Swagger UI
- OpenAPI 3.0

## Features
1. Interactive Swagger UI documentation.
2. API title, description and version configuration.
3. Endpoint descriptions using @Operation.
4. Response documentation using @ApiResponse.
5. Book model documentation using @Schema.
6. Request and response JSON examples.
7. HTTP status code documentation.
8. OpenAPI JSON specification export.
9. OpenAPI specification validation.

## API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | /api/books | Get all books |
| GET | /api/books/{id} | Get book by ID |
| POST | /api/books | Create a new book |
| PUT | /api/books/{id} | Update a book |
| DELETE | /api/books/{id} | Delete a book |
| GET | /api/books/search | Search books |

## Sample Request

POST /api/books

{
  "title": "Spring Boot Fundamentals",
  "author": "John Smith",
  "price": 599.00
}

## Sample Response

{
  "id": 5,
  "title": "Spring Boot Fundamentals",
  "author": "John Smith",
  "price": 599.00
}

## HTTP Status Codes

- 200 - Successful retrieval or update.
- 201 - Book created successfully.
- 204 - Book deleted successfully.
- 400 - Invalid request input.
- 404 - Book not found.

## Swagger UI

http://localhost:8083/swagger-ui.html

## OpenAPI Specification

http://localhost:8083/v3/api-docs

Exported file: openapi.json

## Documentation Annotations

- @Operation: Describes API operations.
- @ApiResponse: Documents HTTP responses.
- @Schema: Describes model properties.
- @Parameter: Documents request parameters.
- @Tag: Groups related API endpoints.

## Documentation Approach

Code-first approach: API documentation is generated from
the existing Spring Boot controllers and model classes.

## Validation

Command:

npx --yes @redocly/cli lint openapi.json

## Deliverables

- README.md
- output.txt
- openapi.json
- Swagger UI documentation
