# Day 27 – API Design Review
## School Library Management System

## 1. Objective

Design a RESTful API for a School Library Management System.

The system manages:
- Books
- Library members (students)
- Book loans
- Book reservations

The API follows REST principles by using resource-based URLs, appropriate HTTP methods, and meaningful HTTP status codes.

---

## 2. API Base URL

```text
https://api.schoollibrary.com/api/v1
```

## 3. Resources

| Resource | Description |
|---|---|
| Books | Stores library book details |
| Members | Stores student/member information |
| Loans | Tracks borrowed and returned books |
| Reservations | Manages book reservations |

## 4. REST API Endpoint Design

### A. Book APIs

| Method | Endpoint | Description | Success Status |
|---|---|---|---|
| GET | /books | Get all books | 200 OK |
| GET | /books/{bookId} | Get a book by ID | 200 OK |
| POST | /books | Add a new book | 201 Created |
| PUT | /books/{bookId} | Replace book details | 200 OK |
| PATCH | /books/{bookId} | Update selected book details | 200 OK |
| DELETE | /books/{bookId} | Delete a book | 204 No Content |

### B. Member APIs

| Method | Endpoint | Description | Success Status |
|---|---|---|---|
| GET | /members | Get all members | 200 OK |
| GET | /members/{memberId} | Get a member by ID | 200 OK |
| POST | /members | Register a member | 201 Created |
| PUT | /members/{memberId} | Replace member details | 200 OK |
| PATCH | /members/{memberId} | Update selected member details | 200 OK |
| DELETE | /members/{memberId} | Delete a member | 204 No Content |

### C. Loan APIs

| Method | Endpoint | Description | Success Status |
|---|---|---|---|
| GET | /loans | Get all loans | 200 OK |
| GET | /loans/{loanId} | Get loan details | 200 OK |
| POST | /loans | Issue a book to a member | 201 Created |
| PATCH | /loans/{loanId}/return | Return a borrowed book | 200 OK |

### D. Reservation APIs

| Method | Endpoint | Description | Success Status |
|---|---|---|---|
| GET | /reservations | Get all reservations | 200 OK |
| GET | /reservations/{reservationId} | Get reservation details | 200 OK |
| POST | /reservations | Reserve a book | 201 Created |
| DELETE | /reservations/{reservationId} | Cancel a reservation | 204 No Content |

---

## 5. HTTP Status Codes

| Status Code | Name | When to Use |
|---|---|---|
| 200 | OK | Request completed successfully |
| 201 | Created | A new resource was created |
| 204 | No Content | Request succeeded without a response body |
| 400 | Bad Request | Invalid request data |
| 401 | Unauthorized | Authentication is required or invalid |
| 403 | Forbidden | User does not have permission |
| 404 | Not Found | Requested resource does not exist |
| 409 | Conflict | Business rule conflict, such as reserving an unavailable book |
| 500 | Internal Server Error | Unexpected server error |

---

## 6. Ten Badly Designed API Endpoints and Their Corrections

### Example 1

**Bad endpoint:**
```http
GET /deleteBook?id=5
```

**Problem:** GET should retrieve data, not delete resources.

**Correct endpoint:**
```http
DELETE /books/5
```

**Expected status:** 204 No Content

### Example 2

**Bad endpoint:**
```http
GET /getAllBooks
```

**Problem:** The URL contains an unnecessary action. GET already describes retrieval.

**Correct endpoint:**
```http
GET /books
```

**Expected status:** 200 OK

### Example 3

**Bad endpoint:**
```http
POST /createNewStudent
```

**Problem:** The endpoint uses an action-based URL instead of a resource name.

**Correct endpoint:**
```http
POST /members
```

**Expected status:** 201 Created

### Example 4

**Bad endpoint:**
```http
GET /updateBook?id=10&title=Java
```

**Problem:** GET should not modify data. Updating information through query parameters is inappropriate.

**Correct endpoint:**
```http
PATCH /books/10
```

**Expected status:** 200 OK

### Example 5

**Bad endpoint:**
```http
POST /books/delete/10
```

**Problem:** The URL uses an action and POST instead of the appropriate HTTP method.

**Correct endpoint:**
```http
DELETE /books/10
```

**Expected status:** 204 No Content

### Example 6

**Bad endpoint:**
```http
GET /book?id=10
```

**Problem:** The resource uses a singular name and an unnecessary query parameter for retrieving a specific resource.

**Correct endpoint:**
```http
GET /books/10
```

**Expected status:** 200 OK

### Example 7

**Bad endpoint:**
```http
POST /books/10/borrowBook
```

**Problem:** The action-based name is unnecessary and does not clearly represent the loan resource.

**Correct endpoint:**
```http
POST /loans
```

**Request body example:**
```json
{
  "bookId": 10,
  "memberId": 25
}
```

**Expected status:** 201 Created

### Example 8

**Bad endpoint:**
```http
GET /returnBook?loanId=15
```

**Problem:** GET should not change the loan status.

**Correct endpoint:**
```http
PATCH /loans/15/return
```

**Expected status:** 200 OK

### Example 9

**Bad endpoint:**
```http
POST /books/10/updateTitle
```

**Problem:** The endpoint uses an action-based URL for a partial update.

**Correct endpoint:**
```http
PATCH /books/10
```

**Request body example:**
```json
{
  "title": "Advanced Java Programming"
}
```

**Expected status:** 200 OK

### Example 10

**Bad endpoint:**
```http
GET /searchBooksByAuthor?author=James
```

**Problem:** The URL uses an action-based name. Filtering should use query parameters on the collection resource.

**Correct endpoint:**
```http
GET /books?author=James
```

**Expected status:** 200 OK

---

## 7. API Design Best Practices

1. Use nouns instead of verbs in resource URLs.
2. Use plural resource names, such as `/books` and `/members`.
3. Use HTTP methods according to their intended purpose.
4. Use path parameters to identify individual resources.
5. Use query parameters for filtering, searching, sorting, and pagination.
6. Return meaningful HTTP status codes.
7. Validate request data before processing.
8. Use consistent JSON request and response formats.
9. Apply authentication and authorization where required.
10. Version APIs to support future changes.

## 8. Example JSON Responses

### Successful response

```json
{
  "bookId": 10,
  "title": "Java Programming",
  "author": "James",
  "available": true
}
```

### Error response

```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Book with ID 100 was not found"
}
```

## 9. Conclusion

The School Library Management System API uses REST principles to create a consistent and understandable interface.

The 10 badly designed endpoints were reviewed and corrected using suitable resource names, HTTP methods, and status codes.

This design improves readability, maintainability, consistency, and client-server communication.