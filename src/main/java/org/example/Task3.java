package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Task3 {
    public static void main(String[] args) throws IOException, SQLException {
        String url = "jdbc:h2:mem:music";
        String createSchema = "CREATE SCHEMA IF NOT EXISTS study";
        String createMusic = Files.readString(Path.of("src/main/resources/music-create.sql"));
        String insertMusic = "INSERT INTO study.music (id, name) VALUES (21, 'Creep')";
        String query = "SELECT * FROM study.music";

        try (Connection connection = DriverManager.getConnection(url);
             var statement = connection.createStatement()) {
            statement.execute(createSchema);
            statement.execute(createMusic);
            statement.executeUpdate(insertMusic);
            try (ResultSet resultSet = statement.executeQuery(query)) {
                while (resultSet.next()) {
                    System.out.println(resultSet.getInt("id") + " "
                            + resultSet.getString("name"));
                }
            }
        }
    }
}

