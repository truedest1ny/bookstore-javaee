package com.kozel.bookstore.data.connection.impl;

import com.kozel.bookstore.data.connection.DataSource;

import java.io.Closeable;
import java.sql.Connection;

public class DataSourceImpl implements DataSource, Closeable {

    private ConnectionPool connectionPool;

    public DataSourceImpl(String url, String user, String password, int poolSize) {

        connectionPool = new ConnectionPool(url, user, password, poolSize);
        //FIXME log
    }

    @Override
    public Connection getConnection(){
        return connectionPool.getConnection();
    }

    @Override
    public void close(){
        if (connectionPool != null){
            connectionPool.destroyPool();
            connectionPool = null;
            //FIXME log
        }
    }
}
