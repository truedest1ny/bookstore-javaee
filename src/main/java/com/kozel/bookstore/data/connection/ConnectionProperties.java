package com.kozel.bookstore.data.connection;

public interface ConnectionProperties {

    public DataSource getProperties(String urlProperties,
                                         String userProperties,
                                         String passwordProperties,
                                         String poolSizeProperties);

}
