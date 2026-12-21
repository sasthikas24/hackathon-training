# Day 32 - Spring Data JPA Part 1

## Objective
Integrate Spring Data JPA with the Books REST API using MySQL and Flyway.

## Technologies
- Java 17
- Spring Boot 3.5.6
- Spring Data JPA
- Hibernate
- MySQL 8.0.40
- Flyway
- Maven

## Implementation
1. Created Book entity using @Entity, @Id, @GeneratedValue and @Column.
2. Created BookRepository extending JpaRepository.
3. Implemented derived query methods:
   - findByAuthorContainingIgnoreCase
   - findByTitleContainingIgnoreCase
   - findByTitleContainingIgnoreCaseAndAuthorContainingIgnoreCase
4. Implemented custom JPQL query findBooksAbovePrice.
5. Replaced in-memory storage with repository-based CRUD operations.
6. Created Flyway migration V1__create_books_table.sql.
7. Configured MySQL and Hibernate schema validation.

## Verification
- Maven compile: Successful.
- Maven package: Successful.
- MySQL connection: Successful.
- Flyway migration validation: Successful.
- Hibernate initialization: Successful.
- Spring Boot startup on port 8083: Successful.

API CRUD and persistence across restarts remain unverified.

## Run
mvn spring-boot:run

API: http://localhost:8083/api/books
Swagger: http://localhost:8083/swagger-ui.html
