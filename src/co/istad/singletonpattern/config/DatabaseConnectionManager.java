package co.istad.singletonpattern.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnectionManager {
    private static DatabaseConnectionManager databaseConnectionManager;
    private final DBConfig dbConfig;
    private Connection connection;

    private DatabaseConnectionManager(DBConfig dbConfig) {
        this.dbConfig = dbConfig;
    }

    public static DatabaseConnectionManager getInstance(DBConfig dbConfig) {
        if (databaseConnectionManager == null) {
            databaseConnectionManager = new DatabaseConnectionManager(dbConfig);
        }
        return databaseConnectionManager;
    }

    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("org.postgresql.Driver");
                Properties props = new Properties();
                props.put("user", dbConfig.username());
                props.put("password", dbConfig.password());
                connection = DriverManager.getConnection(dbConfig.url(), props);
            }
            return connection;
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("PostgreSQL Driver not found: ", e);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create Database connection: ", e);
        }
    }

    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to close Database connection: ", e);
        }
    }
}
