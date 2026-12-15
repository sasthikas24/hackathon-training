
package com.hcl.library.controller;

import com.hcl.library.model.Book;
import com.hcl.library.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // GET: Retrieve all books
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // GET: Retrieve one book
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        return bookService.getBookById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Add a new book
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {

        Book createdBook = bookService.addBook(
                book.title(),
                book.author(),
                book.available()
        );

        return ResponseEntity
                .created(URI.create("/api/v1/books/" + createdBook.id()))
                .body(createdBook);
    }

    // PUT: Replace book details
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable Long id,
            @RequestBody Book book) {

        return bookService.updateBook(
                id,
                book.title(),
                book.author(),
                book.available()
        )
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    // DELETE: Delete a book
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {

        if (bookService.deleteBook(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
