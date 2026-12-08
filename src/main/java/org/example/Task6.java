package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Task6 {
    public static void main(String[] args) throws SQLException {
        String query = "SELECT name, publishing_year FROM study.books " +
                "WHERE publishing_year < 2000 ORDER BY publishing_year";

        try (Connection connection = DriverManager.getConnection("jdbc:h2:file:./data/books");
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            while (resultSet.next()) {
                System.out.println(resultSet.getString("name") + " - " +
                        resultSet.getInt("publishing_year"));
            }
        }
    }
}

