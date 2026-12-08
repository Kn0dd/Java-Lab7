package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.*;


public class Task1 {
    public static void main(String[] args) throws IOException, SQLException {
        String url = "jdbc:h2:mem:music";
        String createSchema = "CREATE SCHEMA IF NOT EXISTS study";
        String createMusic = Files.readString(Path.of("src/main/resources/music-create.sql"));
        String query = "SELECT * FROM study.music";

        try (Connection connection = DriverManager.getConnection(url)) {
            try (Statement statement = connection.createStatement()) {
                statement.execute(createSchema);
                statement.execute(createMusic);
                try (ResultSet resultSet = statement.executeQuery(query)) {
                    while (resultSet.next()) {
                        System.out.println(resultSet.getInt("id")
                                + " " + resultSet.getString("name"));
                    }
                }
            }
        }
    }
}

