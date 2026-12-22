
package com.hcl.books.service;

import com.hcl.books.dto.BookRequest;
import com.hcl.books.dto.BookResponse;
import com.hcl.books.entity.Author;
import com.hcl.books.entity.Book;
import com.hcl.books.exception.ResourceNotFoundException;
import com.hcl.books.repository.AuthorRepository;
import com.hcl.books.repository.BookRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository,
                       AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    private BookResponse toResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getGenre(),
                book.getTotalCopies(),
                book.getAvailableCopies(),
                book.getAuthor().getId(),
                book.getAuthor().getName(),
                book.getVersion()
        );
    }

    // Create a book and associate it with an author
    @Transactional
    public BookResponse createBook(BookRequest request) {

        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Author not found: " + request.getAuthorId()
                        ));

        Book book = new Book(
                request.getTitle(),
                request.getGenre(),
                request.getTotalCopies()
        );

        book.setAuthor(author);

        Book savedBook = bookRepository.save(book);

        return toResponse(savedBook);
    }

    // Pagination and sorting with fetch join
    @Transactional(readOnly = true)
    public Page<BookResponse> getBooks(int page, int size,
                                       String sortBy, String direction) {

        if (page < 0 || size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Invalid pagination values"
            );
        }

        if (!"id".equals(sortBy) &&
            !"title".equals(sortBy) &&
            !"genre".equals(sortBy)) {
            throw new IllegalArgumentException(
                    "Invalid sort field"
            );
        }

        Sort.Direction sortDirection;

        try {
            sortDirection = Sort.Direction.fromString(direction);
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException(
                    "Direction must be asc or desc"
            );
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortDirection, sortBy)
        );

        return bookRepository.findAllWithAuthor(pageable)
                .map(this::toResponse);
    }

    // Get a single book with its author
    @Transactional(readOnly = true)
    public BookResponse getBookById(Long id) {

        Book book = bookRepository.findByIdWithAuthor(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Book not found: " + id
                        ));

        return toResponse(book);
    }

    // Transactional borrowing operation
    @Transactional
    public BookResponse borrowBook(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Book not found: " + id
                        ));

        if (book.getAvailableCopies() <= 0) {
            throw new IllegalStateException(
                    "No copies available"
            );
        }

        book.setAvailableCopies(
                book.getAvailableCopies() - 1
        );

        return toResponse(book);
    }

    // Demonstrate transaction rollback
    @Transactional(rollbackFor = Exception.class)
    public void borrowBookWithRollback(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Book not found: " + id
                        ));

        if (book.getAvailableCopies() <= 0) {
            throw new IllegalStateException(
                    "No copies available"
            );
        }

        book.setAvailableCopies(
                book.getAvailableCopies() - 1
        );

        // Simulate failure after modifying the entity.
        // Spring rolls back the transaction.
        throw new RuntimeException(
                "Simulated borrowing failure - transaction rolled back"
        );
    }

    // Update available copies
    @Transactional
    public BookResponse updateAvailableCopies(Long id, int copies) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Book not found: " + id
                        ));

        if (copies < 0 || copies > book.getTotalCopies()) {
            throw new IllegalArgumentException(
                    "Invalid copy count"
            );
        }

        book.setAvailableCopies(copies);

        return toResponse(book);
    }

    // Update using optimistic locking (@Version)
    @Transactional
    public BookResponse updateBookVersion(Long id, int copies) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Book not found: " + id
                        ));

        if (copies < 0 || copies > book.getTotalCopies()) {
            throw new IllegalArgumentException(
                    "Invalid copy count"
            );
        }

        book.setAvailableCopies(copies);

        // Hibernate checks and increments @Version during update.
        return toResponse(book);
    }
}
