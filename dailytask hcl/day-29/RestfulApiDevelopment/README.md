# Day 29 - Extended Books REST API

## Objective
Extend the existing Books REST API with JSON/XML content negotiation, PATCH support, and nested author-book resources.

## Technologies
- Java 17
- Spring Boot 3.5.6
- Spring Web
- Maven
- Jackson XML

## Features

### 1. JSON and XML Support
The API supports JSON and XML responses using the HTTP Accept header.

Example:
- Accept: application/json
- Accept: application/xml

### 2. PATCH - Partial Update
Endpoint: PATCH /api/books/{id}

Allows updating selected fields without replacing the entire book.

Example:
{
  "price": 599
}

### 3. Nested Author Endpoint
Endpoint: GET /authors/{id}/books

Returns all books belonging to the specified author.

### Existing Endpoints
- GET /api/books
- GET /api/books/{id}
- POST /api/books
- PUT /api/books/{id}
- PATCH /api/books/{id}
- DELETE /api/books/{id}
- GET /api/books/search

## Sample Author IDs
1 - James Gosling
2 - Craig Walls
3 - Robert Martin
4 - John Smith

## Test Results
- JSON response: Passed
- XML response: Passed
- PATCH partial update: Passed
- Nested author-books JSON: Passed
- Nested author-books XML: Passed
- Unknown author returns 404: Passed

## Run Application
mvn spring-boot:run

## Compile
mvn compile

## Server
http://localhost:8083
