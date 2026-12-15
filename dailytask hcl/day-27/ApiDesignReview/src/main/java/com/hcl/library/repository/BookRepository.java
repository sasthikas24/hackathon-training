
package com.hcl.library.repository;

import com.hcl.library.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class BookRepository {

    private final ConcurrentHashMap<Long, Book> books =
            new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(0);

    public BookRepository() {
        save("Java Programming", "James Gosling", true);
        save("Spring Boot Basics", "Craig Walls", true);
        save("Clean Code", "Robert Martin", false);
    }

    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }

    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(books.get(id));
    }

    public Book save(String title, String author, boolean available) {
        Long id = idGenerator.incrementAndGet();

        Book book = new Book(id, title, author, available);

        books.put(id, book);

        return book;
    }

    public Optional<Book> update(
            Long id, String title, String author, boolean available) {

        if (!books.containsKey(id)) {
            return Optional.empty();
        }

        Book updatedBook = new Book(id, title, author, available);
        books.put(id, updatedBook);

        return Optional.of(updatedBook);
    }

    public boolean delete(Long id) {
        return books.remove(id) != null;
    }
}
