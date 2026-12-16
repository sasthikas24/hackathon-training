package com.hcl.books.dto;

import com.hcl.books.validation.ValidIsbn;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class BookRequest {

    @NotBlank(message = "Title must not be blank.")
    @Size(max = 200, message = "Title cannot exceed 200 characters.")
    private String title;

    @NotNull(message = "Author ID is required.")
    @Positive(message = "Author ID must be positive.")
    private Long authorId;

    @NotBlank(message = "ISBN must not be blank.")
    @ValidIsbn
    private String isbn;

    @Positive(message = "Price must be greater than zero.")
    private double price;

    public BookRequest() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
