package com.kozel.bookstore.service.mapper;

import com.kozel.bookstore.data.entity.Book;
import com.kozel.bookstore.service.dto.BookDto;
import com.kozel.bookstore.service.dto.BookDtoShowing;

public interface DataMapper {
    BookDto toDto(Book entity);
    Book toEntity(BookDto dto);
    BookDtoShowing toDtoShorted(Book entity);
}
