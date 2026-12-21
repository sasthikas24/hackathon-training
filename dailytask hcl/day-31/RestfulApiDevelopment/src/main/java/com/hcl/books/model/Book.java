
package com.hcl.books.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Represents a book in the library")
public class Book {

    @Schema(description = "Unique book identifier", example = "1")
    private Long id;

    @Schema(description = "Title of the book",
            example = "Spring Boot Basics")
    private String title;

    @Schema(description = "Name of the book author",
            example = "Craig Walls")
    private String author;

    @Schema(description = "Price of the book",
            example = "650.00")
    private double price;

    public Book() {
    }

    public Book(Long id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
