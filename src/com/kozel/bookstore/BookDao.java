package com.kozel.bookstore;

import java.util.List;

public interface BookDao {

    Long addBook(Book book);

    Book getById(Long id);

    Book getByIsbn(String isbn);

    List<Book> findByAuthor(String author);

    Book update(Book book);

    boolean deleteById (Long id);

    long countAll();

    boolean updateRS(Book book);
    void createRS(Book book);

    void printTableInfo();



}
