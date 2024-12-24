package com.kozel.bookstore.service.dto;

import com.kozel.bookstore.data.entity.Book;

import java.math.BigDecimal;
import java.util.Objects;

public class BookDto {
    private Long id;
    private String name;
    private String isbn;
    private Cover cover;
    private String author;
    private Integer publishedYear;
    private BigDecimal price;

    public enum Cover {
        SOFT,
        HARD,
        SPECIAL,
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Cover getCover() {
        return cover;
    }

    public void setCover(Cover cover) {
        this.cover = cover;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(Integer publishedYear) {
        this.publishedYear = publishedYear;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BookDto bookDto)) return false;
        return Objects.equals(getId(), bookDto.getId()) && Objects.equals(getName(), bookDto.getName()) && Objects.equals(getIsbn(), bookDto.getIsbn()) && getCover() == bookDto.getCover() && Objects.equals(getAuthor(), bookDto.getAuthor()) && Objects.equals(getPublishedYear(), bookDto.getPublishedYear()) && Objects.equals(getPrice(), bookDto.getPrice());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getName(), getIsbn(), getCover(), getAuthor(), getPublishedYear(), getPrice());
    }

    @Override
    public String toString() {
        return "Book " + id +
                ": name = " + name +
                ", isbn = " + isbn +
                ", cover = " + cover +
                ", author = " + author +
                ", publishedYear = " + publishedYear +
                ", price = " + price;
    }
}
