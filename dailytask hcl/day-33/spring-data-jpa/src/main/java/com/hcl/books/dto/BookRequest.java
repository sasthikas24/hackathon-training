
package com.hcl.books.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BookRequest {

    @NotBlank
    private String title;

    @NotBlank
    private String genre;

    @Min(1)
    private int totalCopies;

    @NotNull
    private Long authorId;

    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public int getTotalCopies() { return totalCopies; }
    public Long getAuthorId() { return authorId; }

    public void setTitle(String title) { this.title = title; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setTotalCopies(int totalCopies) { this.totalCopies = totalCopies; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
}
