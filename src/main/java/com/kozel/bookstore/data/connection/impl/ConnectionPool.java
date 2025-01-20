package com.kozel.bookstore.data.connection.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;


class ConnectionPool {
    private final BlockingQueue<ProxyConnection> freeConnections;
    private final int poolSize;

    ConnectionPool (String url, String user, String password, int poolSize){
        this.poolSize = poolSize;
        this.freeConnections = new LinkedBlockingDeque<>();

        try {

            for (int i = 0; i < this.poolSize; i++)
            {
                Connection connection = DriverManager.getConnection(url, user, password);
                freeConnections.add(new ProxyConnection(connection, this));
                //FIXME log
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }


    }

    public Connection getConnection(){
        ProxyConnection connection = null;

        try {
            connection = freeConnections.take();
        } catch (InterruptedException ex){
            ex.printStackTrace();
        }

        return connection;
    }

    public void releaseConnection(Connection connection){
        if (connection instanceof ProxyConnection proxyConnection){
            freeConnections.add(proxyConnection);
        } else {
            //FIXME log
        }
    }

    public void destroyPool () {
        for (int i = 0; i < poolSize; i++) {
            try {
                ProxyConnection connection = freeConnections.take();
                connection.reallyClose();
                //FIXME log
            } catch (SQLException | InterruptedException ex) {
                ex.printStackTrace();
            }

        }
    }

}
