package com.example.studentrecords;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private static final String DEFAULT_URL = "jdbc:postgresql://localhost:5432/studentdb";
    private static final String DEFAULT_USER = "postgres";
    private static final String DEFAULT_PASSWORD = "your_password";

    private DBConnection() {
    }

    public static Connection connect() throws SQLException {
        String url = getEnvOrDefault("STUDENTDB_URL", DEFAULT_URL);
        String user = getEnvOrDefault("STUDENTDB_USER", DEFAULT_USER);
        String password = getEnvOrDefault("STUDENTDB_PASSWORD", DEFAULT_PASSWORD);
        return DriverManager.getConnection(url, user, password);
    }

    private static String getEnvOrDefault(String key, String defaultValue) {
        String value = System.getenv(key);
        return value == null || value.isBlank() ? defaultValue : value;
    }
}
