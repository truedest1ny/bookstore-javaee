package com.kozel.bookstore.service.mapper;

import com.kozel.bookstore.data.entity.Book;
import com.kozel.bookstore.service.dto.BookDto;
import com.kozel.bookstore.service.dto.BookDtoShowing;

public class DataMapperImpl implements DataMapper {
    @Override
    public BookDto toDto(Book entity) {
        BookDto bookDto = new BookDto();
        bookDto.setId(entity.getId());
        bookDto.setName(entity.getName());
        bookDto.setIsbn(entity.getIsbn());
        bookDto.setCover(BookDto.Cover.valueOf(entity.getCover().toString()));
        bookDto.setAuthor(entity.getAuthor());
        bookDto.setPublishedYear(entity.getPublishedYear());
        bookDto.setPrice(entity.getPrice());
        return bookDto;
    }

    @Override
    public Book toEntity(BookDto bookDto) {
        Book book = new Book();
        book.setId(bookDto.getId());
        book.setName(bookDto.getName());
        book.setIsbn(bookDto.getIsbn());
        book.setCover(Book.Cover.valueOf(bookDto.getCover().toString()));
        book.setAuthor(bookDto.getAuthor());
        book.setPublishedYear(bookDto.getPublishedYear());
        book.setPrice(bookDto.getPrice());
        return book;
    }

    @Override
    public BookDtoShowing toDtoShorted(Book entity) {
        BookDtoShowing bookDtoShowing = new BookDtoShowing();
        bookDtoShowing.setId(entity.getId());
        bookDtoShowing.setName(entity.getName());
        bookDtoShowing.setAuthor(entity.getAuthor());
        bookDtoShowing.setPublishedYear(entity.getPublishedYear());
        return bookDtoShowing;
    }
}
