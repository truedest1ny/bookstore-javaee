package com.kozel.bookstore.data.connection;

public interface ConnectionProperties {

    DataSource getProperties(String driverProperties,
                             String urlProperties,
                             String userProperties,
                             String passwordProperties,
                             String poolSizeProperties);

}
