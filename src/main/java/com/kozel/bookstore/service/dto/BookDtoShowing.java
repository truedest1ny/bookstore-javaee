package com.kozel.bookstore.service.dto;

import java.util.Objects;

public class BookDtoShowing {

    private Long id;
    private String name;
    private String author;
    private Integer publishedYear;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BookDtoShowing that)) return false;
        return Objects.equals(getId(), that.getId()) && Objects.equals(getName(), that.getName()) && Objects.equals(getAuthor(), that.getAuthor()) && Objects.equals(getPublishedYear(), that.getPublishedYear());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getName(), getAuthor(), getPublishedYear());
    }

    @Override
    public String toString() {
        return "Book " + id +
                ": name = " + name +
                ", author = " + author +
                ", publishedYear = " + publishedYear
                + ";\n";

    }
}
