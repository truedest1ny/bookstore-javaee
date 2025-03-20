package com.kozel.bookstore.service.factory.impl;

import com.kozel.bookstore.data.connection.ConnectionProperties;
import com.kozel.bookstore.data.connection.impl.ConnectionPropertiesImpl;
import com.kozel.bookstore.data.connection.DataSource;
import com.kozel.bookstore.data.dao.BookDao;
import com.kozel.bookstore.data.dao.UserDao;
import com.kozel.bookstore.data.dao.impl.BookDaoImpl;
import com.kozel.bookstore.data.dao.impl.UserDaoImpl;
import com.kozel.bookstore.service.BookService;
import com.kozel.bookstore.service.UserService;
import com.kozel.bookstore.service.factory.SwitchOption;
import com.kozel.bookstore.service.impl.UserServiceImpl;
import com.kozel.bookstore.service.impl.BookServiceImpl;
import com.kozel.bookstore.service.mapper.DataMapper;
import com.kozel.bookstore.service.mapper.DataMapperImpl;
import lombok.RequiredArgsConstructor;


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

    }


