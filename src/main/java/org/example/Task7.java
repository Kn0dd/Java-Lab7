package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Task7 {
    public static void main(String[] args) throws SQLException {
        String addVisitor = "INSERT INTO study.visitors (name, surname, phone, subscribed) " +
                "VALUES ('Egor', 'T', '800-555-3535', TRUE)";
        String addBook = "INSERT INTO study.books (name, author, publishing_year, isbn, publisher) " +
                "VALUES ('Harry Potter and the Chamber of Secrets', 'J.K. Rowling', 1998, '0747538484', 'Bloomsbury')";
        String addFavorite = "INSERT INTO study.visitor_books (visitor_id, book_id) " +
                "SELECT v.id, b.id FROM study.visitors v JOIN study.books b " +
                "ON b.isbn = '0747538484' WHERE v.name = 'Egor' AND v.surname = 'T'";
        String query = "SELECT v.name, v.surname, b.name AS book_name " +
                "FROM study.visitors v " +
                "JOIN study.visitor_books vb ON v.id = vb.visitor_id " +
                "JOIN study.books b ON b.id = vb.book_id " +
                "WHERE v.name = 'Egor' AND v.surname = 'T'";

        try (Connection connection = DriverManager.getConnection("jdbc:h2:file:./data/books");
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(addVisitor);
            statement.executeUpdate(addBook);
            statement.executeUpdate(addFavorite);

            try (ResultSet resultSet = statement.executeQuery(query)) {
                while (resultSet.next()) {
                    System.out.println(resultSet.getString("name") + " " +
                            resultSet.getString("surname") + " - " +
                            resultSet.getString("book_name"));
                }
            }
        }
    }
}

