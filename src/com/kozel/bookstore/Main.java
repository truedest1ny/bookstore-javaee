package com.kozel.bookstore;

import com.kozel.bookstore.data.connection.DataSource;
import com.kozel.bookstore.data.connection.impl.DataSourceImpl;
import com.kozel.bookstore.data.dao.BookDao;
import com.kozel.bookstore.data.entity.Book;
import com.kozel.bookstore.data.dao.impl.BookDaoImpl;
import org.apache.commons.lang3.EnumUtils;

import java.util.List;
import java.util.Scanner;


public class Main {

    public enum commands {
        ALL, GET, DELETE, EXIT
    }


    public static void main(String[] args){

        final String URL = "jdbc:postgresql://localhost:5432/bookstore_bh";
        final String USER = "postgres";
        final String PASSWORD = "root";

        DataSource dataSource = new DataSourceImpl(URL, USER, PASSWORD);
        BookDao bookDao = new BookDaoImpl(dataSource);

        printCommands();
        commandHandler(bookDao);

    }




    private static void printCommands()
    {
        System.out.println("Available commands:\n" +
                "all - get shorted information of all books\n" +
                "get {id} - get information of book, where {id} - book id in database \n" +
                "delete {id} - delete book from database, where {id} - book id in database\n" +
                "exit - close program \n");
    }
    private static void commandALL(BookDao bookDao)
    {
        List<Book> books = bookDao.GetBookShort();
        for (Book book : books) {
            System.out.println(
                    "id - " + book.getId() +
                            ", name - " + book.getName() +
                            ", author -" + book.getAuthor() +
                            ", published_year - " + book.getPublishedYear());

        }
    }

    private static void commandGET (BookDao bookDao, String[] str)
    {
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
    private static void commandDELETE(BookDao bookDao, String[] str)
    {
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

    private static void commandHandler(BookDao bookDao){

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter a command:");
            String[] str = scanner.nextLine().trim().toUpperCase().split(" ");


            if (EnumUtils.isValidEnum(commands.class, str[0])) {
                switch (commands.valueOf(str[0])) {
                    case ALL: {
                        commandALL(bookDao);
                        break;
                    }
                    case GET: {
                        commandGET(bookDao, str);
                        break;
                    }
                    case DELETE: {
                        commandDELETE(bookDao, str);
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



}
