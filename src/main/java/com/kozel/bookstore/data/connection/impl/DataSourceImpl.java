package com.kozel.bookstore.data.connection.impl;

import com.kozel.bookstore.data.connection.DataSource;
import lombok.extern.log4j.Log4j2;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.Closeable;
import java.sql.Connection;

@Log4j2
public class DataSourceImpl implements DataSource, Closeable {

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
