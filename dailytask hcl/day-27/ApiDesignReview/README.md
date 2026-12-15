# Day 27 - API Design Review

## School Library REST API

### Objective
Design RESTful APIs for a school library and identify and correct poorly designed endpoints.

### Technologies
- Java 17
- Spring Boot 3.5.6
- Spring Web
- Maven
- REST API
- PowerShell for API testing

### Project Structure
```text
ApiDesignReview/
├── pom.xml
├── README.md
├── api-design-review.md
├── output.txt
└── src/
    └── main/
        ├── java/com/hcl/library/
        │   ├── LibraryApplication.java
        │   ├── model/Book.java
        │   ├── repository/BookRepository.java
        │   ├── service/BookService.java
        │   └── controller/BookController.java
        └── resources/application.properties
```

### REST API Endpoints

| Method | Endpoint | Purpose | Status |
|---|---|---|---|
| GET | /api/v1/books | Get all books | 200 |
| GET | /api/v1/books/{id} | Get book by ID | 200 |
| POST | /api/v1/books | Create a book | 201 |
| PUT | /api/v1/books/{id} | Update a book | 200 |
| DELETE | /api/v1/books/{id} | Delete a book | 204 |

A nonexistent book returns **404 Not Found**.

### Architecture

- **Controller:** Receives HTTP requests and returns responses.
- **Service:** Contains business logic.
- **Repository:** Stores and retrieves book data.
- **Model:** Represents a book resource.

### Testing

The following operations were tested using PowerShell:
- Retrieve all books.
- Retrieve a book by ID.
- Create a book.
- Update a book.
- Delete a book.
- Request a nonexistent book.

See `output.txt` for the test summary.

### API Design Review

See `api-design-review.md` for the school library API design, HTTP status codes, and corrections to 10 poorly designed endpoints.

### Conclusion

Implemented a working Spring Boot REST API and practiced REST resource naming, HTTP methods, CRUD operations, and appropriate HTTP status codes.