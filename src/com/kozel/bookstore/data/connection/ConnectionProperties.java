package com.kozel.bookstore.data.connection;

import com.kozel.bookstore.data.connection.impl.DataSourceImpl;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConnectionProperties {

    public static DataSource getProperties(String urlProperties, String userProperties, String passwordProperties)
            throws IOException {
        Properties properties = new Properties();
        FileInputStream fileInputStream = new FileInputStream("resources/application.properties");
        properties.load(fileInputStream);

        return new DataSourceImpl(
                properties.getProperty(urlProperties),
                properties.getProperty(userProperties),
                properties.getProperty(passwordProperties));
    }
}

