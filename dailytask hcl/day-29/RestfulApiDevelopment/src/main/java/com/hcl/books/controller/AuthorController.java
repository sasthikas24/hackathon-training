package com.hcl.books.controller;

import com.hcl.books.model.Book;
import com.hcl.books.service.BookService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final BookService bookService;

    public AuthorController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping(
            value = "/{id}/books",
            produces = {"application/json", "application/xml"})
    public ResponseEntity<List<Book>> getBooksByAuthor(
            @PathVariable Long id) {

        if (!bookService.authorExists(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                bookService.getBooksByAuthorId(id)
        );
    }
}
