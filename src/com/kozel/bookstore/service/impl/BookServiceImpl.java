package com.kozel.bookstore.service.impl;

import com.kozel.bookstore.data.dao.BookDao;
import com.kozel.bookstore.data.entity.Book;
import com.kozel.bookstore.service.BookService;
import com.kozel.bookstore.service.dto.BookDto;
import com.kozel.bookstore.service.dto.BookDtoShowing;
import com.kozel.bookstore.service.mapper.DataMapper;

import java.math.BigDecimal;
import java.util.List;


public class BookServiceImpl implements BookService {

    private final BookDao bookDao;
    private final DataMapper dataMapper;

    public BookServiceImpl(BookDao bookDao, DataMapper dataMapper) {
        this.bookDao = bookDao;
        this.dataMapper = dataMapper;
    }

    @Override
    public List<BookDto> getAll() {
        return bookDao.findAll()
                .stream()
                .map(dataMapper::toDto)
                .toList();
    }

    @Override
    public List<BookDtoShowing> getBooksDtoShort() {
        return bookDao.findAll()
                .stream()
                .map(dataMapper::toDtoShorted)
                .toList();
    }

    @Override
    public BookDto getById(Long id) {
        Book book = bookDao.findById(id);
        if (book == null)
        {
            throw new RuntimeException("Cannot find book by id " + id);
        }
        return dataMapper.toDto(book);
    }

    @Override
    public Long create(BookDto bookDto) {
        Book entity = dataMapper.toEntity(bookDto);
        return bookDao.save(entity);
    }

    @Override
    public BookDto update(BookDto bookDto) {
        Book entity = dataMapper.toEntity(bookDto);
        Book savedBook = bookDao.update(entity);
        return dataMapper.toDto(savedBook);
    }

    @Override
    public void delete(Long id) {
        boolean success = bookDao.deleteById(id);
        if (!success)
        {
           throw new RuntimeException("Cannot delete book (id = " + id + ")");
        }
    }

    @Override
    public BigDecimal getSumPriceByAuthor(String author) {

        BigDecimal SumPrice = BigDecimal.valueOf(0);
        List<BookDto> bookDtos = bookDao.findByAuthor(author)
                                    .stream()
                                    .map(dataMapper::toDto)
                                    .toList();
        if (bookDtos.isEmpty())
        {
            return SumPrice;
        }

        for (BookDto bookDto : bookDtos) {
            SumPrice = SumPrice.add(bookDto.getPrice());
        }
        return SumPrice;
    }
}
