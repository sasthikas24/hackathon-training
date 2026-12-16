package com.hcl.books.controller;

import com.hcl.books.dto.BookRequest;
import com.hcl.books.model.Book;
import com.hcl.books.service.BookService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    private Book toBook(BookRequest request) {

        return new Book(
                null,
                request.getAuthorId(),
                request.getTitle(),
                null,
                request.getPrice(),
                request.getIsbn()
        );
    }

    @GetMapping(produces = {"application/json", "application/xml"})
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping(value = "/{id}",
            produces = {"application/json", "application/xml"})
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        return bookService.getBookById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping(
            consumes = {"application/json", "application/xml"},
            produces = {"application/json", "application/xml"})
    public ResponseEntity<Book> createBook(
            @Valid @RequestBody BookRequest request) {

        Book createdBook = bookService.addBook(toBook(request));

        URI location = URI.create("/api/books/" + createdBook.getId());

        return ResponseEntity
                .created(location)
                .body(createdBook);
    }

    @PutMapping(
            value = "/{id}",
            consumes = {"application/json", "application/xml"},
            produces = {"application/json", "application/xml"})
    public ResponseEntity<Book> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookRequest request) {

        return bookService.updateBook(id, toBook(request))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping(
            value = "/{id}",
            consumes = "application/json",
            produces = {"application/json", "application/xml"})
    public ResponseEntity<Book> patchBook(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates) {

        return bookService.patchBook(id, updates)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {

        if (bookService.deleteBook(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping(value = "/search",
            produces = {"application/json", "application/xml"})
    public ResponseEntity<List<Book>> searchBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author) {

        return ResponseEntity.ok(
                bookService.searchBooks(title, author)
        );
    }
}
