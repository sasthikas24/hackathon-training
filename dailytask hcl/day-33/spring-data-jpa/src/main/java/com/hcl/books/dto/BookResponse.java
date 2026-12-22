
package com.hcl.books.dto;

public record BookResponse(
        Long id,
        String title,
        String genre,
        int totalCopies,
        int availableCopies,
        Long authorId,
        String authorName,
        Integer version
) {}
