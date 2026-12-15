
package com.hcl.library.service;

import com.hcl.library.model.Book;
import com.hcl.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public Book addBook(String title, String author, boolean available) {
        return bookRepository.save(title, author, available);
    }

    public Optional<Book> updateBook(
            Long id, String title, String author, boolean available) {

        return bookRepository.update(id, title, author, available);
    }

    public boolean deleteBook(Long id) {
        return bookRepository.delete(id);
    }
}
