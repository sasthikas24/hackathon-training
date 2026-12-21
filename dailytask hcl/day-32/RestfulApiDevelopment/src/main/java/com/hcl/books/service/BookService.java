package com.hcl.books.service;

import com.hcl.books.model.Book;
import com.hcl.books.repository.BookRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Retrieve all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Retrieve book by ID
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    // Add a new book
    public Book addBook(Book book) {
        book.setId(null);
        return bookRepository.save(book);
    }

    // Update an existing book
    @Transactional
    public Optional<Book> updateBook(Long id, Book updatedBook) {

        return bookRepository.findById(id)
                .map(book -> {
                    book.setTitle(updatedBook.getTitle());
                    book.setAuthor(updatedBook.getAuthor());
                    book.setPrice(updatedBook.getPrice());

                    return bookRepository.save(book);
                });
    }

    // Delete book by ID
    public boolean deleteBook(Long id) {

        if (!bookRepository.existsById(id)) {
            return false;
        }

        bookRepository.deleteById(id);
        return true;
    }

    // Search books by title and/or author
    public List<Book> searchBooks(String title, String author) {

        boolean hasTitle = title != null && !title.isBlank();
        boolean hasAuthor = author != null && !author.isBlank();

        if (hasTitle && hasAuthor) {
            return bookRepository
                    .findByTitleContainingIgnoreCaseAndAuthorContainingIgnoreCase(
                            title, author);
        }

        if (hasTitle) {
            return bookRepository.findByTitleContainingIgnoreCase(title);
        }

        if (hasAuthor) {
            return bookRepository.findByAuthorContainingIgnoreCase(author);
        }

        return bookRepository.findAll();
    }

    // Custom JPQL query: Find books above a specified price
    public List<Book> getBooksAbovePrice(BigDecimal price) {
        return bookRepository.findBooksAbovePrice(price);
    }
}
