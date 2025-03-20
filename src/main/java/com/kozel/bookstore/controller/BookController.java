package com.kozel.bookstore.controller;

import com.kozel.bookstore.data.connection.ConnectionProperties;
import com.kozel.bookstore.data.connection.DataSource;
import com.kozel.bookstore.data.connection.impl.ConnectionPropertiesImpl;
import com.kozel.bookstore.data.dao.BookDao;
import com.kozel.bookstore.data.dao.impl.BookDaoImpl;
import com.kozel.bookstore.service.BookService;
import com.kozel.bookstore.service.dto.BookDto;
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
import java.time.LocalDateTime;

@WebServlet("/book")
public class BookController extends HttpServlet {

    private final BookService bookService;

    public BookController() {
        ConnectionProperties connectionProperties = new ConnectionPropertiesImpl("/application.properties");
        DataSource dataSource = connectionProperties.getProperties(
                "DRIVER_REMOTE",
                "URI_REMOTE",
                "USER_REMOTE",
                "PASSWORD_REMOTE",
                "CONNECTION_POOL_SIZE");
        BookDao bookDao = new BookDaoImpl(dataSource);
        DataMapper dataMapper = new DataMapperImpl();
        bookService = new BookServiceImpl(bookDao, dataMapper);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter writer = resp.getWriter();

        try {


            long id = Long.parseLong(req.getParameter("id"));

            BookDto book = bookService.getById(id);


            writer.printf("""
                            
                            <h1>Book #%s:</h1>
                            <h2>Name: <i>%s</i></h2>
                            <h3>ISBN: <i>%s</i></h3>
                            <h3>Cover: <i>%s</i></h3>
                            <h3>Author: <i>%s</i></h3>
                            <h3>Published Year: <i>%s</i></h3>
                            <h3>Price: <i>%s</i></h3>
                            <h3>TIME: <i>%s</i></h3>
                            
                            """,
                    book.getId(), book.getName(), book.getIsbn(),
                    book.getCover().toString(), book.getAuthor(),
                    book.getPublishedYear(), book.getPrice(),
                    LocalDateTime.now()

            );

        } catch (RuntimeException e) {
            writer.print("""
                    
                    <!DOCTYPE html>
                    <html lang="en">
                      <head>
                        <meta charset="UTF-8" />
                        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
                        <title>Not Found!</title>
                      </head>
                      <body>
                          <p>Error 404...</p>
                          <p>Requested book with such ID was not found. Adjust your request.</p>
                          <a href="/bookstore"> Back to mainpage</a>
                      </body>
                    </html>
                    
                    """);
        }
    }
}
