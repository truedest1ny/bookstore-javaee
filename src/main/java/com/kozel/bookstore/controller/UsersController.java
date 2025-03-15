package com.kozel.bookstore.controller;

import com.kozel.bookstore.data.connection.ConnectionProperties;
import com.kozel.bookstore.data.connection.DataSource;
import com.kozel.bookstore.data.connection.impl.ConnectionPropertiesImpl;
import com.kozel.bookstore.data.dao.UserDao;
import com.kozel.bookstore.data.dao.impl.UserDaoImpl;
import com.kozel.bookstore.service.UserService;
import com.kozel.bookstore.service.dto.UserDtoShowing;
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
import java.util.List;

@WebServlet("/users")
public class UsersController extends HttpServlet {

    private final UserService userService;

    public UsersController() {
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


        List<UserDtoShowing> users = userService.getUsersDtoShort();


        PrintWriter writer = resp.getWriter();

        for (UserDtoShowing user : users)


            writer.printf("""
                            
                            <table>
                                <tbody>
                            
                            <tr><a href = "/user?id=%s">User #%s: <i>%s</i></a><tr>
                            
                                </tbody>
                            </table>
                            
                            """,
                    user.getId(), user.getId(), user.getLogin()

            );

    }
}
