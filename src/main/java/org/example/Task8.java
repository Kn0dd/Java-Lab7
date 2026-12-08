package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Task8 {
    public static void main(String[] args) throws SQLException {
        try (Connection connection = DriverManager.getConnection("jdbc:h2:file:./data/books");
             Statement statement = connection.createStatement()) {
            statement.execute("DROP TABLE IF EXISTS study.visitor_books");
            statement.execute("DROP TABLE IF EXISTS study.books");
            statement.execute("DROP TABLE IF EXISTS study.visitors");
            System.out.println("Tables deleted.");
        }
    }
}

