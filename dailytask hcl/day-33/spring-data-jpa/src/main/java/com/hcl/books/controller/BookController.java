
package com.hcl.books.controller;

import com.hcl.books.dto.BookRequest;
import com.hcl.books.dto.BookResponse;
import com.hcl.books.service.BookService;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponse createBook(@Valid @RequestBody BookRequest request) {
        return bookService.createBook(request);
    }

    @GetMapping
    public Page<BookResponse> getBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        return bookService.getBooks(page, size, sortBy, direction);
    }

    @GetMapping("/{id}")
    public BookResponse getBook(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    @PutMapping("/{id}/borrow")
    public BookResponse borrowBook(@PathVariable Long id) {
        return bookService.borrowBook(id);
    }

    @PostMapping("/{id}/borrow-rollback")
    public String borrowWithRollback(@PathVariable Long id) {
        bookService.borrowBookWithRollback(id);
        return "Borrow completed";
    }

    @PutMapping("/{id}/copies")
    public BookResponse updateCopies(
            @PathVariable Long id,
            @RequestParam int copies) {

        return bookService.updateAvailableCopies(id, copies);
    }

    @PutMapping("/{id}/version-demo")
    public BookResponse updateVersion(
            @PathVariable Long id,
            @RequestParam int copies) {

        return bookService.updateBookVersion(id, copies);
    }
}
