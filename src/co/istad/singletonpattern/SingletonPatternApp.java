package co.istad.singletonpattern;

import co.istad.singletonpattern.config.DBConfig;
import co.istad.singletonpattern.config.DatabaseConnectionManager;
import co.istad.singletonpattern.dao.TestConnectionDao;

import java.util.Scanner;

public class SingletonPatternApp {
    static void main() {
        DBConfig dbConfig = new DBConfig("jdbc:postgresql://localhost:5432/db_piseth", "postgres", "Piseth1711*#");
        DatabaseConnectionManager databaseConnectionManager = DatabaseConnectionManager.getInstance(dbConfig);
        System.out.println(DatabaseConnectionManager.getInstance(dbConfig));
        System.out.println(DatabaseConnectionManager.getInstance(dbConfig));
        TestConnectionDao testConnectionDao = new TestConnectionDao(databaseConnectionManager);
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("""
                    ===== Singleton Pattern Menu =====
                    1. Test Database Connection
                    0. Exit
                    """);
            System.out.print("Please enter your choice -> ");
            String choice = input.nextLine();
            switch (choice) {
                case "0" -> {
                    databaseConnectionManager.closeConnection();
                    System.exit(0);
                }
                case "1" -> testConnectionDao.testConnection();
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
