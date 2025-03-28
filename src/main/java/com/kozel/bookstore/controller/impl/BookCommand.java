package com.kozel.bookstore.controller.impl;
import com.kozel.bookstore.controller.Command;
import com.kozel.bookstore.service.BookService;
import com.kozel.bookstore.service.dto.BookDto;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@RequiredArgsConstructor
public class BookCommand implements Command {

    private final BookService bookService;


    @Override
    public String process(HttpServletRequest req){

            long id = Long.parseLong(req.getParameter("id"));
            BookDto book = bookService.getById(id);
            req.setAttribute("book", book);

            return ("jsp/book/book.jsp");
        }
    }

