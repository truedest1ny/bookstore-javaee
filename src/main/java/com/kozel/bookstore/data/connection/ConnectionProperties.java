package com.kozel.bookstore.data.connection;

public interface ConnectionProperties {

    DataSource getProperties(String urlProperties,
                                         String userProperties,
                                         String passwordProperties,
                                         String poolSizeProperties);

}
