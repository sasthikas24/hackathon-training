package com.hcl.books.service;

import com.hcl.books.model.Author;
import com.hcl.books.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private final List<Author> authors = new ArrayList<>();

    private final AtomicLong bookIdGenerator = new AtomicLong(0);
    private final AtomicLong authorIdGenerator = new AtomicLong(0);

    public BookService() {

        addAuthor("James Gosling");
        addAuthor("Craig Walls");
        addAuthor("Robert Martin");
        addAuthor("John Smith");

        addBook(new Book(null, 1L, "Java Programming", "James Gosling", 550.0));
        addBook(new Book(null, 2L, "Spring Boot Basics", "Craig Walls", 650.0));
        addBook(new Book(null, 3L, "Clean Code", "Robert Martin", 750.0));
        addBook(new Book(null, 4L, "Python for Beginners", "John Smith", 450.0));
    }

    private Author addAuthor(String name) {
        Author author = new Author(
                authorIdGenerator.incrementAndGet(),
                name
        );
        authors.add(author);
        return author;
    }

    private Author resolveAuthor(Book book) {

        if (book.getAuthorId() != null) {
            return authors.stream()
                    .filter(a -> a.getId().equals(book.getAuthorId()))
                    .findFirst()
                    .orElseThrow(() ->
                            new IllegalArgumentException("Author ID not found"));
        }

        if (book.getAuthor() == null || book.getAuthor().isBlank()) {
            throw new IllegalArgumentException("Author name is required");
        }

        return authors.stream()
                .filter(a -> a.getName().equalsIgnoreCase(book.getAuthor()))
                .findFirst()
                .orElseGet(() -> addAuthor(book.getAuthor()));
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public Optional<Book> getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    public Book addBook(Book book) {

    Author author = resolveAuthor(book);

    Book newBook = new Book(
            bookIdGenerator.incrementAndGet(),
            author.getId(),
            book.getTitle(),
            author.getName(),
            book.getPrice(),
            book.getIsbn()
    );

    books.add(newBook);
    return newBook;
}

    public Optional<Book> updateBook(Long id, Book updatedBook) {

        Optional<Book> existingBook = getBookById(id);

        if (existingBook.isEmpty()) {
            return Optional.empty();
        }

        Author author = resolveAuthor(updatedBook);
        Book book = existingBook.get();

        book.setTitle(updatedBook.getTitle());
        book.setAuthorId(author.getId());
        book.setAuthor(author.getName());
        book.setPrice(updatedBook.getPrice());
        book.setIsbn(updatedBook.getIsbn());
        return Optional.of(book);
    }

    public Optional<Book> patchBook(Long id, Map<String, Object> updates) {

        Optional<Book> existingBook = getBookById(id);

        if (existingBook.isEmpty()) {
            return Optional.empty();
        }

        Book book = existingBook.get();

        if (updates.containsKey("title")) {
            book.setTitle((String) updates.get("title"));
        }

        if (updates.containsKey("authorId")) {
            Object value = updates.get("authorId");

            if (!(value instanceof Number)) {
                throw new IllegalArgumentException("authorId must be a number");
            }

            Long authorId = ((Number) value).longValue();

            Author author = authors.stream()
                    .filter(a -> a.getId().equals(authorId))
                    .findFirst()
                    .orElseThrow(() ->
                            new IllegalArgumentException("Author ID not found"));

            book.setAuthorId(author.getId());
            book.setAuthor(author.getName());

        } else if (updates.containsKey("author")) {

            String authorName = (String) updates.get("author");

            Author author = authors.stream()
                    .filter(a -> a.getName().equalsIgnoreCase(authorName))
                    .findFirst()
                    .orElseGet(() -> addAuthor(authorName));

            book.setAuthorId(author.getId());
            book.setAuthor(author.getName());
        }

        if (updates.containsKey("price")) {
            Object value = updates.get("price");

            if (!(value instanceof Number)) {
                throw new IllegalArgumentException("price must be a number");
            }

            book.setPrice(((Number) value).doubleValue());
        }

        return Optional.of(book);
    }

    public boolean deleteBook(Long id) {
        return books.removeIf(book -> book.getId().equals(id));
    }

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

    public boolean authorExists(Long id) {
        return authors.stream()
                .anyMatch(author -> author.getId().equals(id));
    }

    public List<Author> getAllAuthors() {
        return new ArrayList<>(authors);
    }

    public List<Book> getBooksByAuthorId(Long authorId) {
        return books.stream()
                .filter(book -> book.getAuthorId().equals(authorId))
                .collect(Collectors.toList());
    }
}
