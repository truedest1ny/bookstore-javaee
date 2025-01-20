package com.kozel.bookstore.data.connection.impl;

import com.kozel.bookstore.data.connection.ConnectionProperties;
import com.kozel.bookstore.data.connection.DataSource;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConnectionPropertiesImpl implements ConnectionProperties {

    private final Properties PROPERTIES = new Properties();
    private final String FILE_NAME;

    public ConnectionPropertiesImpl(String FILE_NAME) {
        this.FILE_NAME = FILE_NAME;
    }



    public DataSource getProperties(String urlProperties,
                                         String userProperties,
                                         String passwordProperties,
                                         String poolSizeProperties) {

        try (InputStream inputStream = ConnectionPropertiesImpl.class.getResourceAsStream(FILE_NAME)) {
            PROPERTIES.load(inputStream);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }

        return new DataSourceImpl(
                PROPERTIES.getProperty(urlProperties),
                PROPERTIES.getProperty(userProperties),
                PROPERTIES.getProperty(passwordProperties),
                Integer.parseInt(PROPERTIES.getProperty(poolSizeProperties)));
    }


}

