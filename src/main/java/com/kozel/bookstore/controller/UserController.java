package com.kozel.bookstore.controller;

import com.kozel.bookstore.data.connection.ConnectionProperties;
import com.kozel.bookstore.data.connection.DataSource;
import com.kozel.bookstore.data.connection.impl.ConnectionPropertiesImpl;
import com.kozel.bookstore.data.dao.UserDao;
import com.kozel.bookstore.data.dao.impl.UserDaoImpl;
import com.kozel.bookstore.service.UserService;
import com.kozel.bookstore.service.dto.UserDto;
import com.kozel.bookstore.service.impl.UserServiceImpl;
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


@WebServlet("/user")
public class UserController extends HttpServlet {


        private final UserService userService;

        public UserController() {
            ConnectionProperties connectionProperties = new ConnectionPropertiesImpl("/application.properties");
            DataSource dataSource = connectionProperties.getProperties(
                    "DRIVER_REMOTE",
                    "URI_REMOTE",
                    "USER_REMOTE",
                    "PASSWORD_REMOTE",
                    "CONNECTION_POOL_SIZE");
            UserDao userDao = new UserDaoImpl(dataSource);
            DataMapper dataMapper = new DataMapperImpl();
            userService = new UserServiceImpl(userDao,dataMapper);
        }

        @Override
        protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

            PrintWriter writer = resp.getWriter();

            try {


                long id = Long.parseLong(req.getParameter("id"));

                UserDto user = userService.getById(id);


                writer.printf("""
                                
                                <h1>User #%s:</h1>
                                <h2>First Name: <i>%s</i></h2>
                                <h3>Last Name: <i>%s</i></h3>
                                <h3>Email: <i>%s</i></h3>
                                <h3>Login: <i>%s</i></h3>
                                <h3>Role: <i>%s</i></h3>
                                <h3>TIME: <i>%s</i></h3>
                                
                                """,
                        user.getId(), user.getFirstName(), user.getLastName(),
                        user.getEmail(), user.getLogin(),
                        user.getRole().toString(), LocalDateTime.now()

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
                              <p>Requested user with such ID was not found. Adjust your request.</p>
                              <a href="/bookstore"> Back to mainpage</a>
                          </body>
                        </html>
                        
                        """);
            }
        }
    }

