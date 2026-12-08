package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class Task4 {
    public static void main(String[] args) throws IOException, SQLException {
        try (Connection connection = DriverManager.getConnection("jdbc:h2:file:./data/books")) {
            executeScript(connection, "visitors-create.sql");
            executeScript(connection, "books-create.sql");

            String visitorSql = "INSERT INTO study.visitors (name, surname, phone, subscribed) " +
                    "SELECT ?, ?, ?, ? WHERE NOT EXISTS " +
                    "(SELECT 1 FROM study.visitors WHERE name = ? AND surname = ?)";
            String bookSql = "INSERT INTO study.books (name, author, publishing_year, isbn, publisher) " +
                    "SELECT ?, ?, ?, ?, ? WHERE NOT EXISTS " +
                    "(SELECT 1 FROM study.books WHERE isbn = ?)";
            String favoriteSql = "INSERT INTO study.visitor_books (visitor_id, book_id) " +
                    "SELECT v.id, b.id FROM study.visitors v " +
                    "JOIN study.books b ON b.isbn = ? " +
                    "WHERE v.name = ? AND v.surname = ? AND NOT EXISTS " +
                    "(SELECT 1 FROM study.visitor_books vb " +
                    "WHERE vb.visitor_id = v.id AND vb.book_id = b.id)";

            try (PreparedStatement visitorStatement = connection.prepareStatement(visitorSql);
                 PreparedStatement bookStatement = connection.prepareStatement(bookSql);
                 PreparedStatement favoriteStatement = connection.prepareStatement(favoriteSql)) {
                for (Visitor visitor : JsonReader.loadVisitors()) {
                    visitorStatement.setString(1, visitor.name());
                    visitorStatement.setString(2, visitor.surname());
                    visitorStatement.setString(3, visitor.phone());
                    visitorStatement.setBoolean(4, visitor.subscribed());
                    visitorStatement.setString(5, visitor.name());
                    visitorStatement.setString(6, visitor.surname());
                    visitorStatement.executeUpdate();

                    for (Book book : visitor.favoriteBooks()) {
                        bookStatement.setString(1, book.name());
                        bookStatement.setString(2, book.author());
                        bookStatement.setInt(3, book.publishingYear());
                        bookStatement.setString(4, book.isbn());
                        bookStatement.setString(5, book.publisher());
                        bookStatement.setString(6, book.isbn());
                        bookStatement.executeUpdate();

                        favoriteStatement.setString(1, book.isbn());
                        favoriteStatement.setString(2, visitor.name());
                        favoriteStatement.setString(3, visitor.surname());
                        favoriteStatement.executeUpdate();
                    }
                }
            }
        }
    }

    private static void executeScript(Connection connection, String fileName) throws IOException, SQLException {
        String script = Files.readString(Path.of("src/main/resources", fileName));
        try (Statement statement = connection.createStatement()) {
            for (String sql : script.split(";")) {
                if (!sql.isBlank()) {
                    statement.execute(sql);
                }
            }
        }
    }
}

