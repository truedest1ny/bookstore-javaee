package com.kozel.bookstore.data.connection;

import com.kozel.bookstore.data.connection.impl.DataSourceLocalImpl;
import com.kozel.bookstore.data.connection.impl.DataSourceRemoteImpl;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConnectionProperties {

    public static DataSource getPropertiesLocal(String urlProperties, String userProperties, String passwordProperties)
            throws IOException {
        Properties properties = new Properties();
        FileInputStream fileInputStream = new FileInputStream("resources/application.properties");
        properties.load(fileInputStream);

        return new DataSourceLocalImpl(
                properties.getProperty(urlProperties),
                properties.getProperty(userProperties),
                properties.getProperty(passwordProperties));
    }

    public static DataSource getPropertiesRemote(String uriProperties, String userProperties, String passwordProperties)
            throws IOException {
        Properties properties = new Properties();
        FileInputStream fileInputStream = new FileInputStream("src/main/resources/application.properties");
        properties.load(fileInputStream);

        return new DataSourceRemoteImpl(
                properties.getProperty(uriProperties),
                properties.getProperty(userProperties),
                properties.getProperty(passwordProperties));
    }

}

