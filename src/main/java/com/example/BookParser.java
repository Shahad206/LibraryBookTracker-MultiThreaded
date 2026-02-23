package com.example;

public class BookParser {

    public static Book parseLine(String line)
            throws MalformedBookEntryException, InvalidISBNException {

        if (line == null || line.trim().isEmpty()) {
            throw new MalformedBookEntryException("Line is empty");
        }

        String[] parts = line.split(":");

        if (parts.length != 4) {
            throw new MalformedBookEntryException("Missing fields");
        }

        String title = parts[0].trim();
        String author = parts[1].trim();
        String isbn = parts[2].trim();
        String copiesStr = parts[3].trim();

        if (title.isEmpty()) {
            throw new MalformedBookEntryException("Title is empty");
        }

        if (author.isEmpty()) {
            throw new MalformedBookEntryException("Author is empty");
        }

        if (!isbn.matches("\\d{13}")) {
            throw new InvalidISBNException("ISBN must be 13 digits");
        }

        int copies;
        try {
            copies = Integer.parseInt(copiesStr);
        } catch (NumberFormatException e) {
            throw new MalformedBookEntryException("Copies is not a number");
        }

        if (copies <= 0) {
            throw new MalformedBookEntryException("Copies must be positive");
        }

        return new Book(title, author, isbn, copies);
    }
}