package com.kozel.bookstore.service.consoleInteracor;

import com.kozel.bookstore.service.consoleInteracor.ConsoleInteractor;

import com.kozel.bookstore.service.BookService;
import com.kozel.bookstore.service.dto.BookDto;
import org.apache.commons.lang3.EnumUtils;

import java.util.Scanner;

public class ConsoleInteractorImpl implements ConsoleInteractor {
    @Override
    public void initialization(BookService bookService) {
        printCommands();
        commandHandler(bookService);
    }

    @Override
    public void printCommands() {
        System.out.println("Available commands:\n" +
                "all - get shorted information of all books\n" +
                "get {id} - get information of book, where {id} - book id in database \n" +
                "delete {id} - delete book from database, where {id} - book id in database\n" +
                "exit - close program \n");
    }

    @Override
    public void commandHandler(BookService bookService) {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter a command:");
            String[] str = scanner.nextLine().trim().toUpperCase().split(" ");


            if (EnumUtils.isValidEnum(ConsoleInteractor.commands.class, str[0])) {
                switch (ConsoleInteractor.commands.valueOf(str[0])) {
                    case ALL: {
                        commandAll(bookService);
                        break;
                    }
                    case GET: {
                        commandGet(bookService, str);
                        break;
                    }
                    case DELETE: {
                        commandDelete(bookService, str);
                        break;
                    }
                    case EXIT: {
                        System.exit(0);
                        break;
                    }
                }
            }
            else
            {
                System.out.println("Please enter a valid command");
            }
        }
    }

    @Override
    public void commandAll(BookService bookService) {
            System.out.println(bookService.getBooksDtoShort());
        }

    @Override
    public void commandGet(BookService bookService, String[] str) {
        try {
            BookDto bookDto = bookService.getById(Long.decode(str[1]));
            if (bookDto != null) {
                System.out.println(bookDto);
            } else {
                System.out.println("There is no book with such id");
            }
        } catch (NumberFormatException exception) {
            System.out.println("Inputted invalid value!");
        }
    }

    @Override
    public void commandDelete(BookService bookService, String[] str) {
        try {
            bookService.delete(Long.decode(str[1]));
        } catch (NumberFormatException exception) {
            System.out.println("Inputted invalid value!");
        }
    }
}
