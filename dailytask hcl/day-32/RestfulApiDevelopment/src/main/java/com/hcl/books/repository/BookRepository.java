package com.hcl.books.repository;

import com.hcl.books.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    // Derived query method
    List<Book> findByAuthorContainingIgnoreCase(String author);

    // Derived query method
    List<Book> findByTitleContainingIgnoreCase(String title);

    List<Book> findByTitleContainingIgnoreCaseAndAuthorContainingIgnoreCase(
            String title, String author);
    // Custom JPQL query
    @Query("SELECT b FROM Book b WHERE b.price > :price")
    List<Book> findBooksAbovePrice(@Param("price") BigDecimal price);
}

