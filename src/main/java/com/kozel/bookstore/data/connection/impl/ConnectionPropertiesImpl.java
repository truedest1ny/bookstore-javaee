package com.kozel.bookstore.data.connection.impl;

import com.kozel.bookstore.data.connection.ConnectionProperties;
import com.kozel.bookstore.data.connection.DataSource;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

@RequiredArgsConstructor
public class ConnectionPropertiesImpl implements ConnectionProperties {

    private final Properties PROPERTIES = new Properties();
    private final String FILE_NAME;
    

    public DataSource getProperties(String driverProperties,
                                    String urlProperties,
                                    String userProperties,
                                    String passwordProperties,
                                    String poolSizeProperties) {

        try (InputStream inputStream = ConnectionPropertiesImpl.class.getResourceAsStream(FILE_NAME)) {
            PROPERTIES.load(inputStream);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }

        return new DataSourceImpl(
                PROPERTIES.getProperty(driverProperties),
                PROPERTIES.getProperty(urlProperties),
                PROPERTIES.getProperty(userProperties),
                PROPERTIES.getProperty(passwordProperties),
                Integer.parseInt(PROPERTIES.getProperty(poolSizeProperties)));
    }


}

