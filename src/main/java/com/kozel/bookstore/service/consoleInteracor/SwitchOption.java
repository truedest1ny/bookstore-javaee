package com.kozel.bookstore.service.consoleInteracor;

import com.kozel.bookstore.data.connection.ConnectionProperties;
import com.kozel.bookstore.data.connection.DataSource;
import com.kozel.bookstore.data.dao.BookDao;
import com.kozel.bookstore.data.dao.UserDao;
import com.kozel.bookstore.data.dao.impl.BookDaoImpl;
import com.kozel.bookstore.data.dao.impl.UserDaoImpl;
import com.kozel.bookstore.service.BookService;
import com.kozel.bookstore.service.UserService;
import com.kozel.bookstore.service.impl.BookServiceImpl;
import com.kozel.bookstore.service.impl.UserServiceImpl;
import com.kozel.bookstore.service.mapper.DataMapper;
import com.kozel.bookstore.service.mapper.DataMapperImpl;

import java.io.IOException;
import java.util.Scanner;

public class SwitchOption {




    public void init(){

        try {
            DataSource dataSource = ConnectionProperties.getPropertiesRemote(
                    "URI_REMOTE",
                    "USER_REMOTE",
                    "PASSWORD_REMOTE");

            BookDao bookDao = new BookDaoImpl(dataSource);
            UserDao userDao = new UserDaoImpl(dataSource);
            DataMapper dataMapper = new DataMapperImpl();
            BookService bookService = new BookServiceImpl(bookDao, dataMapper);
            UserService userService = new UserServiceImpl(userDao, dataMapper);
            ConsoleInteractor bookConsoleInteractor = new BookConsoleInteractorImpl(bookService);
            ConsoleInteractor userConsoleInteractor = new UserConsoleInteractorImpl(userService);

            while (true) {

            Scanner scanner = new Scanner(System.in);

            System.out.println("Choose an entity to work:\n" +
                    "1. Book\n" +
                    "2. User\n"
            );

            String str = scanner.nextLine().trim();

                switch (str) {
                    case "1": {
                        bookConsoleInteractor.initialization();
                        break;
                    }
                    case "2":
                    {
                        userConsoleInteractor.initialization();
                        break;
                    }
                    default:{
                        System.out.println("Please input correct number!");
                    }
                }
            }
        } catch (IOException | RuntimeException ex) {

            System.out.println(ex.getMessage());

        }



    }

}
