package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Task2 {
    public static void main(String[] args) throws IOException, SQLException {
        String url = "jdbc:h2:mem:music";
        String createSchema = "CREATE SCHEMA IF NOT EXISTS study";
        String createMusic = Files.readString(Path.of("src/main/resources/music-create.sql"));
        String query = "SELECT id, name FROM study.music " +
                "WHERE LOWER(name) NOT LIKE '%m%' AND LOWER(name) NOT LIKE '%t%'";

        try (Connection connection = DriverManager.getConnection(url)) {
            try (Statement statement = connection.createStatement()) {
                statement.execute(createSchema);
                statement.execute(createMusic);
                try (ResultSet resultSet = statement.executeQuery(query)) {
                    while (resultSet.next()) {
                        System.out.println(resultSet.getInt("id") + " "
                                + resultSet.getString("name"));
                    }
                }
            }
        }
    }
}

