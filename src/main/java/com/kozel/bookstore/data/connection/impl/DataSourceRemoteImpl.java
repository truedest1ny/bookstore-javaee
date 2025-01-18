package com.kozel.bookstore.data.connection.impl;

import com.kozel.bookstore.data.connection.DataSource;

import java.net.URI;
import java.net.URISyntaxException;
import java.sql.*;


public class DataSourceRemoteImpl implements DataSource {

    private final String uri;
    private final String user;
    private final String password;

    public DataSourceRemoteImpl(String uri, String user, String password) {
        this.uri = uri;
        this.user = user;
        this.password = password;
    }

    @Override
    public Connection getConnection() throws SQLException {
        try
        {

            URI dbUri = new URI(uri);

            String dbUrl = "jdbc:postgresql://" +
                            dbUri.getHost() + ':' +
                            dbUri.getPort() +
                            dbUri.getPath() +
                            "?user=" + user +
                            "&password=" + password;


            return DriverManager.getConnection(dbUrl);


        }
        catch (URISyntaxException e)
        {
            System.err.println(e);
        }

        return null;
    }
}
