package com.kozel.bookstore.data.entity;

import lombok.Data;

import java.math.BigDecimal;


@Data
public class Book {
    private Long id;
    private String name;
    private String isbn;
    private Cover cover;
    private String author;
    private Integer publishedYear;
    private BigDecimal price;

    public enum Cover
    {
        SOFT,
        HARD,
        SPECIAL,
    }

    @Override
    public String toString() {
        return "Book " + id +
                ": name= " + name +
                ", isbn= " + isbn +
                ", cover = " + cover +
                ", author = " + author +
                ", publishedYear = " + publishedYear +
                ", price = " + price +
                "\n";
    }
}
