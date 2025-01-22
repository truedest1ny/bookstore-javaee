package com.kozel.bookstore.data.connection.impl;

import com.kozel.bookstore.data.connection.DataSource;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.Closeable;
import java.sql.Connection;

public class DataSourceImpl implements DataSource, Closeable {

    private static final Logger log = LogManager.getLogger(DataSourceImpl.class);
    private ConnectionPool connectionPool;

    public DataSourceImpl(String url, String user, String password, int poolSize) {

        connectionPool = new ConnectionPool(url, user, password, poolSize);
        log.info("Connection pool created");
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
            log.info("Connection pool destroyed");
        }
    }
}
