package com.kozel.bookstore.controller;

import com.kozel.bookstore.data.dao.BookDao;

public interface ConsoleInteractor {
    public enum commands {
        ALL, GET, DELETE, EXIT
    }

    void initialization(BookDao bookDao);
    void printCommands();
    void commandHandler(BookDao bookDao);
    void commandAll(BookDao bookDao);
    void commandGet (BookDao bookDao, String[] str);
    void commandDelete(BookDao bookDao, String[] str);



}
