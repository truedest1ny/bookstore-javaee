package com.kozel.bookstore.data.dao;

import com.kozel.bookstore.data.entity.Book;

import java.util.List;

public interface BookDao {

    Long addBook(Book book);
    Book getById(Long id);
    List<Book> getAll();
    List<Book> GetBookShort();
    Book getByIsbn(String isbn);
    List<Book> findByAuthor(String author);
    Book update(Book book);
    boolean deleteById (Long id);
    long countAll();
    boolean updateRS(Book book);
    void createRS(Book book);
    void printTableInfo();



}
