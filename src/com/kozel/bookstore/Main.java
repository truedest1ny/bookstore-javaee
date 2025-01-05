package com.kozel.bookstore;

import com.kozel.bookstore.data.dao.UserDao;
import com.kozel.bookstore.data.dao.impl.UserDaoImpl;
import com.kozel.bookstore.service.consoleInteracor.ConsoleInteractor;
import com.kozel.bookstore.service.consoleInteracor.ConsoleInteractorImpl;
import com.kozel.bookstore.data.connection.ConnectionProperties;
import com.kozel.bookstore.data.connection.DataSource;
import com.kozel.bookstore.data.dao.BookDao;
import com.kozel.bookstore.data.dao.impl.BookDaoImpl;
import com.kozel.bookstore.service.BookService;
import com.kozel.bookstore.service.impl.BookServiceImpl;
import com.kozel.bookstore.service.mapper.DataMapper;
import com.kozel.bookstore.service.mapper.DataMapperImpl;

import java.io.IOException;


public class Main {


    public static void main(String[] args){

    while (true) {
        try {
            DataSource dataSource = ConnectionProperties.getPropertiesRemote(
                    "URI_REMOTE",
                    "USER_REMOTE",
                    "PASSWORD_REMOTE");

            BookDao bookDao = new BookDaoImpl(dataSource);
            UserDao userDao = new UserDaoImpl(dataSource);
            DataMapper dataMapper = new DataMapperImpl();

            BookService bookService = new BookServiceImpl(bookDao, dataMapper);
            ConsoleInteractor consoleInteractor = new ConsoleInteractorImpl();



            consoleInteractor.initialization(bookService);

            break;
        } catch (IOException | RuntimeException ex) {

            System.out.println(ex.getMessage());

        }
    }

    }




}
