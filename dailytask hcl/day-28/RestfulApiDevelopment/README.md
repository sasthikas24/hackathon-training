# Day 28 - RESTful API Development

## Project: Books REST API

### Objective
Build a RESTful Books API using Spring Boot with in-memory storage. Implement CRUD operations, search using query parameters, and appropriate HTTP response status codes.

### Technologies Used
- Java 17
- Spring Boot 3.5.6
- Spring Web
- Maven
- Postman
- In-memory storage using ArrayList

### Project Structure

```text
RestfulApiDevelopment/
├── pom.xml
├── README.md
├── output.txt
└── src/
    └── main/
        ├── java/
        │   └── com/hcl/books/
        │       ├── LibraryApplication.java
        │       ├── controller/
        │       │   └── BookController.java
        │       ├── model/
        │       │   └── Book.java
        │       └── service/
        │           └── BookService.java
        └── resources/
            └── application.properties
```

### Book Model

Each book contains:
- ID
- Title
- Author
- Price

### API Endpoints

| HTTP Method | Endpoint | Description | Status Code |
|---|---|---|---|
| GET | `/api/books` | Retrieve all books | 200 OK |
| GET | `/api/books/{id}` | Retrieve book by ID | 200 OK |
| POST | `/api/books` | Create a new book | 201 Created |
| PUT | `/api/books/{id}` | Update an existing book | 200 OK |
| DELETE | `/api/books/{id}` | Delete a book | 204 No Content |
| GET | `/api/books/search?title=java` | Search books by title | 200 OK |
| GET | `/api/books/search?author=James` | Search books by author | 200 OK |

### Important REST API Features

1. **CRUD Operations:** Create, Read, Update and Delete books.
2. **In-Memory Storage:** Uses ArrayList instead of a database.
3. **Query Parameters:** Supports searching books by title and author.
4. **201 Created:** Returned when a new book is created.
5. **Location Header:** Provides the URL of the newly created book.
6. **204 No Content:** Returned after successful deletion.
7. **404 Not Found:** Returned when a requested book does not exist.

### Sample POST Request

Endpoint:
`POST /api/books`

Request Body:

```json
{
    "title": "Microservices in Action",
    "author": "John Smith",
    "price": 850.0
}
```

Expected response: `201 Created`

### Sample Search Requests

Search by title:

`GET /api/books/search?title=java`

Search by author:

`GET /api/books/search?author=James`

Search by title and author:

`GET /api/books/search?title=java&author=James`

### How to Run the Application

1. Open the project directory in VS Code.
2. Open the terminal.
3. Build the project:

```powershell
mvn clean package
```

4. Start the application:

```powershell
mvn spring-boot:run
```

5. Application runs at:

`http://localhost:8083`

### API Testing

All API endpoints are tested using Postman.

Test cases include:
- Retrieve all books.
- Retrieve a book by ID.
- Create a new book.
- Update an existing book.
- Delete a book.
- Search by title.
- Search by author.
- Search using multiple query parameters.
- Verify 404 responses for nonexistent books.
- Verify 201 Created with Location header.
- Verify 204 No Content after deletion.

### Important Note

Books are stored in application memory using ArrayList. Data is temporary and resets whenever the application restarts.

### Conclusion

Successfully developed a Spring Boot REST API with in-memory storage, CRUD functionality, query parameter-based searching, appropriate HTTP status codes, and Postman testing.