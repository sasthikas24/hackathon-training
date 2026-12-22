
package com.hcl.books.service;

import com.hcl.books.dto.AuthorRequest;
import com.hcl.books.entity.Author;
import com.hcl.books.repository.AuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.hcl.books.exception.ResourceNotFoundException;
import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Transactional
    public Author createAuthor(AuthorRequest request) {
        Author author = new Author(
                request.getName(),
                request.getEmail()
        );

        return authorRepository.save(author);
    }

    @Transactional(readOnly = true)
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Author getAuthorById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Author not found: " + id));
    }
}
