package com.kozel.bookstore.service.consoleInteracor;


public interface ConsoleInteractor{
    enum commands {
        ALL, GET, DELETE, EXIT
    }

    void initialization();
    void commandHandler();
    void commandAll();
    void commandGet (String[] str);
    void commandDelete(String[] str);
    void printCommands();
}
