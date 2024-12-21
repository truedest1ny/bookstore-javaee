package com.kozel.bookstore;

import com.kozel.bookstore.controller.ConsoleInteractor;
import com.kozel.bookstore.controller.impl.ConsoleInteractorImpl;
import com.kozel.bookstore.data.connection.DataSource;
import com.kozel.bookstore.data.connection.impl.DataSourceImpl;
import com.kozel.bookstore.data.dao.BookDao;
import com.kozel.bookstore.data.dao.impl.BookDaoImpl;



public class Main {


    public static void main(String[] args){

        final String URL = "jdbc:postgresql://localhost:5432/bookstore_bh";
        final String USER = "postgres";
        final String PASSWORD = "root";

        DataSource dataSource = new DataSourceImpl(URL, USER, PASSWORD);
        BookDao bookDao = new BookDaoImpl(dataSource);
        ConsoleInteractor consoleInteractor = new ConsoleInteractorImpl();

        consoleInteractor.initialization(bookDao);

    }




}
