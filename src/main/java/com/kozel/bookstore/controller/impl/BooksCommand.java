package com.kozel.bookstore.controller.impl;

import com.kozel.bookstore.controller.Command;
import com.kozel.bookstore.service.BookService;
import com.kozel.bookstore.service.dto.BookDtoShowing;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class BooksCommand implements Command {

    private final BookService bookService;


    @Override
    public String process(HttpServletRequest req) {


        List<BookDtoShowing> books = bookService.getBooksDtoShort();
        req.setAttribute("books", books);
        return "jsp/book/books.jsp";


    }
}

