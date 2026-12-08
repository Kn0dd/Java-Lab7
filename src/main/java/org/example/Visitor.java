package org.example;

import java.util.List;

public record Visitor(String name, String surname, String phone, boolean subscribed, List<Book> favoriteBooks) {}
