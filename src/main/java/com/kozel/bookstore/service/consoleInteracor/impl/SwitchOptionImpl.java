package com.kozel.bookstore.service.consoleInteracor.impl;

import com.kozel.bookstore.data.connection.ConnectionProperties;
import com.kozel.bookstore.data.connection.impl.ConnectionPropertiesImpl;
import com.kozel.bookstore.data.connection.DataSource;
import com.kozel.bookstore.data.dao.BookDao;
import com.kozel.bookstore.data.dao.UserDao;
import com.kozel.bookstore.data.dao.impl.BookDaoImpl;
import com.kozel.bookstore.data.dao.impl.UserDaoImpl;
import com.kozel.bookstore.service.BookService;
import com.kozel.bookstore.service.UserService;
import com.kozel.bookstore.service.consoleInteracor.ConsoleInteractor;
import com.kozel.bookstore.service.consoleInteracor.SwitchOption;
import com.kozel.bookstore.service.impl.UserServiceImpl;
import com.kozel.bookstore.service.impl.BookServiceImpl;
import com.kozel.bookstore.service.mapper.DataMapper;
import com.kozel.bookstore.service.mapper.DataMapperImpl;
import lombok.RequiredArgsConstructor;

import java.util.Scanner;

@RequiredArgsConstructor
public class SwitchOptionImpl implements SwitchOption {
    private final ConnectionProperties connectionProperties = new ConnectionPropertiesImpl("/application.properties");
    private final DataSource dataSource = connectionProperties.getProperties(
            "DRIVER_REMOTE",
            "URI_REMOTE",
            "USER_REMOTE",
            "PASSWORD_REMOTE",
            "CONNECTION_POOL_SIZE");
    private final BookDao bookDao = new BookDaoImpl(dataSource);
    private final UserDao userDao = new UserDaoImpl(dataSource);
    private final DataMapper dataMapper = new DataMapperImpl();
    private final BookService bookService = new BookServiceImpl(bookDao,dataMapper);
    private final UserService userService = new UserServiceImpl(userDao, dataMapper);
    private final ConsoleInteractor bookConsoleInteractor = new BookConsoleInteractorImpl(bookService);
    private final ConsoleInteractor userConsoleInteractor = new UserConsoleInteractorImpl(userService);


    public void init(){

        try {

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
        } catch (RuntimeException ex) {

            System.out.println(ex.getMessage());

        }



    }

}
