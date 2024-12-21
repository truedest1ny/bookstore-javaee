package com.kozel.bookstore.controller.impl;

import com.kozel.bookstore.controller.ConsoleInteractor;
import com.kozel.bookstore.data.dao.BookDao;
import com.kozel.bookstore.data.entity.Book;
import org.apache.commons.lang3.EnumUtils;
import java.util.List;
import java.util.Scanner;

public class ConsoleInteractorImpl implements ConsoleInteractor {
    @Override
    public void initialization(BookDao bookDao) {
        printCommands();
        commandHandler(bookDao);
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
    public void commandHandler(BookDao bookDao) {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter a command:");
            String[] str = scanner.nextLine().trim().toUpperCase().split(" ");


            if (EnumUtils.isValidEnum(ConsoleInteractor.commands.class, str[0])) {
                switch (ConsoleInteractor.commands.valueOf(str[0])) {
                    case ALL: {
                        commandAll(bookDao);
                        break;
                    }
                    case GET: {
                        commandGet(bookDao, str);
                        break;
                    }
                    case DELETE: {
                        commandDelete(bookDao, str);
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
    public void commandAll(BookDao bookDao) {
        List<Book> books = bookDao.GetBookShort();
        for (Book book : books) {
            System.out.println(
                    "id - " + book.getId() +
                            ", name - " + book.getName() +
                            ", author -" + book.getAuthor() +
                            ", published_year - " + book.getPublishedYear());

        }
    }

    @Override
    public void commandGet(BookDao bookDao, String[] str) {
        try {
            Book book = bookDao.getById(Long.decode(str[1]));
            if (book != null) {
                System.out.println(book);
            } else {
                System.out.println("There is no book with such id");
            }

        } catch (NumberFormatException exception) {
            System.out.println("Inputted invalid value!");
        }
    }

    @Override
    public void commandDelete(BookDao bookDao, String[] str) {
        try {
            if (bookDao.deleteById(Long.decode(str[1]))) {
                System.out.println("Done!");
            } else {
                System.out.println("There is no book with such id");
            }
        } catch (NumberFormatException exception) {
            System.out.println("Inputted invalid value!");
        }
    }
}
