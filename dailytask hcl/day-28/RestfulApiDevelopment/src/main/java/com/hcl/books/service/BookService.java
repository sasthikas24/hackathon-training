package com.hcl.books.service;

import com.hcl.books.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public BookService() {
        addBook(new Book(null, "Java Programming", "James Gosling", 550.0));
        addBook(new Book(null, "Spring Boot Basics", "Craig Walls", 650.0));
        addBook(new Book(null, "Clean Code", "Robert Martin", 750.0));
        addBook(new Book(null, "Python for Beginners", "John Smith", 450.0));
    }

    // Get all books
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    // Get book by ID
    public Optional<Book> getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    // Create a book
    public Book addBook(Book book) {
        Long id = idGenerator.incrementAndGet();

        Book newBook = new Book(
                id,
                book.getTitle(),
                book.getAuthor(),
                book.getPrice()
        );

        books.add(newBook);
        return newBook;
    }

    // Update a book
    public Optional<Book> updateBook(Long id, Book updatedBook) {
        Optional<Book> existingBook = getBookById(id);

        if (existingBook.isEmpty()) {
            return Optional.empty();
        }

        Book book = existingBook.get();
        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        book.setPrice(updatedBook.getPrice());

        return Optional.of(book);
    }

    // Delete a book
    public boolean deleteBook(Long id) {
        return books.removeIf(book -> book.getId().equals(id));
    }

    // Search books by title or author
    public List<Book> searchBooks(String title, String author) {
        return books.stream()
                .filter(book ->
                        (title == null || title.isBlank()
                                || book.getTitle().toLowerCase()
                                .contains(title.toLowerCase()))
                        &&
                        (author == null || author.isBlank()
                                || book.getAuthor().toLowerCase()
                                .contains(author.toLowerCase()))
                )
                .collect(Collectors.toList());
    }
}
