
package com.hcl.books.repository;

import com.hcl.books.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Query(
        value = "SELECT b FROM Book b JOIN FETCH b.author",
        countQuery = "SELECT COUNT(b) FROM Book b"
    )
    Page<Book> findAllWithAuthor(Pageable pageable);

    @Query("SELECT b FROM Book b JOIN FETCH b.author WHERE b.id = :id")
    java.util.Optional<Book> findByIdWithAuthor(@Param("id") Long id);
}
