package com.kozel.bookstore.service.consoleInteracor;

import com.kozel.bookstore.service.BookService;

public interface ConsoleInteractor{
    enum commands {
        ALL, GET, DELETE, EXIT
    }

    void initialization();
    void commandHandler();
    void commandAll();
    boolean commandGet (String[] str);
    boolean commandDelete(String[] str);
    void printCommands();
}
