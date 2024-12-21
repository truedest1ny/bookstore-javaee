package com.kozel.bookstore.data.connection;

import java.sql.Connection;
import java.sql.SQLException;

public interface DataSource {
    public Connection getConnection() throws SQLException;
}
