# Day 33 – Spring Data JPA Part 2

## Project Overview

This project demonstrates advanced Spring Data JPA concepts using Spring Boot, Hibernate, and MySQL.

## Technologies Used

- Java 17
- Spring Boot 3.5.7
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Swagger / OpenAPI

## Features Implemented

1. Author and Book entity relationships.
2. One-to-Many and Many-to-One mappings.
3. Owning side and inverse side.
4. Cascade operations and orphan removal.
5. Lazy loading.
6. Fetch joins to prevent the N+1 problem.
7. Pagination using Pageable and Page.
8. Sorting using Sort.
9. Transaction management using @Transactional.
10. Transaction rollback demonstration.
11. Optimistic locking using @Version.

## Database

Database name: `spring_data_jpa_day33`

## Run the Application

```bash
mvn clean compile
mvn spring-boot:run
```

## Swagger Documentation

Open:

http://localhost:8084/swagger-ui.html

## API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | /api/authors | Create author |
| GET | /api/authors | Get all authors |
| GET | /api/authors/{id} | Get author |
| POST | /api/books | Create book |
| GET | /api/books | Paginated and sorted books |
| GET | /api/books/{id} | Get book with author |
| PUT | /api/books/{id}/borrow | Borrow book |
| POST | /api/books/{id}/borrow-rollback | Demonstrate rollback |
| PUT | /api/books/{id}/copies | Update available copies |
| PUT | /api/books/{id}/version-demo | Demonstrate versioned update |

## Pagination and Sorting

Example:

`GET /api/books?page=0&size=5&sortBy=title&direction=asc`

## Transaction Management

The borrowing operation runs inside a transaction. If an unchecked exception occurs, the transaction is rolled back.

The rollback endpoint deliberately throws an exception after modifying the available copies. The database should retain the original value.

## Optimistic Locking

The Book entity uses `@Version` to detect concurrent updates.

When two transactions attempt to update the same book using an outdated version, Hibernate detects the conflict and prevents the stale update.

## N+1 Problem

The book listing uses a JPQL fetch join to load the associated author in the same query. This avoids an additional author query for every book.

## Expected Result

- Authors and books are associated correctly.
- Book listings support pagination and sorting.
- Fetch joins reduce unnecessary database queries.
- Failed borrowing operations roll back.
- Concurrent updates are protected by optimistic locking.