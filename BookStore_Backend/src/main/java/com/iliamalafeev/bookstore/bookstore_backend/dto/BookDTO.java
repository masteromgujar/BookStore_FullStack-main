package com.iliamalafeev.bookstore.bookstore_backend.dto;

import jakarta.validation.constraints.*;

import java.util.List;

public class BookDTO {

    private Long id;

    @NotBlank(message = "Book title must be present and contain at least 1 character")
    @Size(max = 100, message = "Book title length must not exceed 100 characters")
    private String title;

    @NotBlank(message = "Author name must be present and contain at least 1 character")
    @Size(max = 100, message = "Author name length must not exceed 100 characters")
    private String author;

    @NotBlank(message = "Book description must contain at least 1 character")
    private String description;

    @NotNull(message = "Copies count must not be null")
    @Min(value = 1, message = "Copies count cannot be below 1")
    private Integer copies;

    @NotNull(message = "Available copies count must not be null")
    @Min(value = 0, message = "Available copies count cannot be below 0")
    private Integer copiesAvailable;

    @NotBlank(message = "Cover image must be present")
    private String img;

    @NotEmpty(message = "At least one genre must be assigned")
    private List<GenreDTO> genres;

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getCopies() {
        return copies;
    }

    public void setCopies(Integer copies) {
        this.copies = copies;
    }

    public Integer getCopiesAvailable() {
        return copiesAvailable;
    }

    public void setCopiesAvailable(Integer copiesAvailable) {
        this.copiesAvailable = copiesAvailable;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public List<GenreDTO> getGenres() {
        return genres;
    }

    public void setGenres(List<GenreDTO> genres) {
        this.genres = genres;
    }
}