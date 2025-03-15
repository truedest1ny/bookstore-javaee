package com.kozel.bookstore.controller;

import com.kozel.bookstore.data.connection.ConnectionProperties;
import com.kozel.bookstore.data.connection.DataSource;
import com.kozel.bookstore.data.connection.impl.ConnectionPropertiesImpl;
import com.kozel.bookstore.data.dao.BookDao;
import com.kozel.bookstore.data.dao.impl.BookDaoImpl;
import com.kozel.bookstore.service.BookService;
import com.kozel.bookstore.service.dto.BookDtoShowing;
import com.kozel.bookstore.service.impl.BookServiceImpl;
import com.kozel.bookstore.service.mapper.DataMapper;
import com.kozel.bookstore.service.mapper.DataMapperImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/books")
public class BooksController extends HttpServlet {

    private final BookService bookService;

    public BooksController() {
        ConnectionProperties connectionProperties = new ConnectionPropertiesImpl("/application.properties");
        DataSource dataSource = connectionProperties.getProperties(
                "DRIVER_REMOTE",
                "URI_REMOTE",
                "USER_REMOTE",
                "PASSWORD_REMOTE",
                "CONNECTION_POOL_SIZE");
        BookDao bookDao = new BookDaoImpl(dataSource);
        DataMapper dataMapper = new DataMapperImpl();
        bookService = new BookServiceImpl(bookDao,dataMapper);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


        List<BookDtoShowing> books = bookService.getBooksDtoShort();


        PrintWriter writer = resp.getWriter();

        for (BookDtoShowing book : books)


            writer.printf("""
                            
                            <table>
                                <tbody>
                            
                            <tr><a href = "/book?id=%s">Book #%s: <i>%s</i></a><tr>
                            
                                </tbody>
                            </table>
                            
                            """,
                    book.getId(), book.getId(), book.getName()

            );

        }
    }

