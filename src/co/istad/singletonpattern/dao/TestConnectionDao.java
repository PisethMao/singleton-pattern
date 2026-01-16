package co.istad.singletonpattern.dao;

import co.istad.singletonpattern.config.DatabaseConnectionManager;

import java.sql.Connection;

public class TestConnectionDao {
    private final DatabaseConnectionManager databaseConnectionManager;

    public TestConnectionDao(DatabaseConnectionManager databaseConnectionManager) {
        this.databaseConnectionManager = databaseConnectionManager;
    }

    public void testConnection() {
        Connection connection = databaseConnectionManager.getConnection();
        System.out.println("Connected to database successfully: " + (connection != null));
    }
}
