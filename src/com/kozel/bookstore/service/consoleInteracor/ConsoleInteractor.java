package com.kozel.bookstore.service.consoleInteracor;

import com.kozel.bookstore.service.BookService;
import com.kozel.bookstore.service.dto.BookDto;

public interface ConsoleInteractor {
    enum commands {
        ALL, GET, DELETE, EXIT
    }

    void initialization(BookService bookService);
    void printCommands();
    void commandHandler(BookService bookService);
    void commandAll(BookService bookService);
    void commandGet (BookService bookService, String[] str);
    void commandDelete(BookService bookService, String[] str);



}
