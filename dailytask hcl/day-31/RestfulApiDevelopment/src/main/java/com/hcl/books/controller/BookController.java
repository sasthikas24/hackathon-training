
package com.hcl.books.controller;

import com.hcl.books.model.Book;
import com.hcl.books.service.BookService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/books")
@Tag(name = "Books", description = "Books management APIs")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    @Operation(
        summary = "Get all books",
        description = "Retrieves the complete list of available books."
    )
    @ApiResponse(
        responseCode = "200",
        description = "Books retrieved successfully"
    )
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Get book by ID",
        description = "Retrieves a specific book using its unique ID."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200",
            description = "Book found"),
        @ApiResponse(responseCode = "404",
            description = "Book not found")
    })
    public ResponseEntity<Book> getBookById(
        @Parameter(description = "Unique book ID", example = "1")
        @PathVariable Long id) {

        return bookService.getBookById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(
        summary = "Create a new book",
        description = "Adds a new book to the collection."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "201",
            description = "Book created successfully",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(value = """
                    {
                      "id": 5,
                      "title": "Spring Boot Fundamentals",
                      "author": "John Smith",
                      "price": 599.00
                    }
                    """)
            )),
        @ApiResponse(responseCode = "400",
            description = "Invalid request body")
    })
    public ResponseEntity<Book> createBook(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Book details to create",
            required = true,
            content = @Content(
                examples = @ExampleObject(value = """
                    {
                      "title": "Spring Boot Fundamentals",
                      "author": "John Smith",
                      "price": 599.00
                    }
                    """)
            )
        )
        @org.springframework.web.bind.annotation.RequestBody Book book) {

        Book createdBook = bookService.addBook(book);

        URI location = URI.create("/api/books/" + createdBook.getId());

        return ResponseEntity.created(location).body(createdBook);
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Update an existing book",
        description = "Replaces all book details for the specified ID."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200",
            description = "Book updated successfully"),
        @ApiResponse(responseCode = "404",
            description = "Book not found")
    })
    public ResponseEntity<Book> updateBook(
        @Parameter(description = "Book ID", example = "1")
        @PathVariable Long id,

        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Updated book details",
            required = true,
            content = @Content(
                examples = @ExampleObject(value = """
                    {
                      "title": "Advanced Java",
                      "author": "James Gosling",
                      "price": 799.00
                    }
                    """)
            )
        )
        @org.springframework.web.bind.annotation.RequestBody Book book) {

        return bookService.updateBook(id, book)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Delete a book",
        description = "Deletes a book using its unique ID."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204",
            description = "Book deleted successfully"),
        @ApiResponse(responseCode = "404",
            description = "Book not found")
    })
    public ResponseEntity<Void> deleteBook(
        @Parameter(description = "Book ID", example = "1")
        @PathVariable Long id) {

        if (bookService.deleteBook(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    @Operation(
        summary = "Search books",
        description = "Search books by title, author or both. "
                    + "Both parameters are optional."
    )
    @ApiResponse(
        responseCode = "200",
        description = "Search completed successfully"
    )
    public ResponseEntity<List<Book>> searchBooks(

        @Parameter(description = "Book title to search",
                   example = "Java")
        @RequestParam(required = false) String title,

        @Parameter(description = "Author name to search",
                   example = "James Gosling")
        @RequestParam(required = false) String author) {

        return ResponseEntity.ok(
                bookService.searchBooks(title, author)
        );
    }
}
