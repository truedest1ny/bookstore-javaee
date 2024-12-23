package com.kozel.bookstore;

import com.kozel.bookstore.controller.ConsoleInteractor;
import com.kozel.bookstore.controller.impl.ConsoleInteractorImpl;
import com.kozel.bookstore.data.connection.ConnectionProperties;
import com.kozel.bookstore.data.connection.DataSource;
import com.kozel.bookstore.data.connection.impl.DataSourceImpl;
import com.kozel.bookstore.data.dao.BookDao;
import com.kozel.bookstore.data.dao.impl.BookDaoImpl;

import java.io.IOException;


public class Main {


    public static void main(String[] args){


        try {
            DataSource dataSource = ConnectionProperties.getProperties(
                    "URL_LOCAL",
                    "USER_LOCAL",
                    "PASSWORD_LOCAL" );
            BookDao bookDao = new BookDaoImpl(dataSource);
            ConsoleInteractor consoleInteractor = new ConsoleInteractorImpl();

            consoleInteractor.initialization(bookDao);
        }
        catch (IOException ioException){
            throw new RuntimeException();
        }


    }




}
