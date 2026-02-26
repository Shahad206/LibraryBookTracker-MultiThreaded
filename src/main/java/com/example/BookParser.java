package com.example;

public class BookParser {

    public static Book parseLine(String line)
            throws MalformedBookEntryException, InvalidISBNException {

        // Ensure the line is not empty or null
        if (line == null || line.trim().isEmpty()) {
            throw new MalformedBookEntryException("Line is empty");
        }

        // Split the line into 4 expected fields
        String[] parts = line.split(":");

        // If the line does not contain exactly 4 fields, it is malformed
        if (parts.length != 4) {
            throw new MalformedBookEntryException("Missing fields");
        }

        // Extract and trim each field
        String title = parts[0].trim();
        String author = parts[1].trim();
        String isbn = parts[2].trim();
        String copiesStr = parts[3].trim();

        // Validate title
        if (title.isEmpty()) {
            throw new MalformedBookEntryException("Title is empty");
        }

        // Validate author
        if (author.isEmpty()) {
            throw new MalformedBookEntryException("Author is empty");
        }

        // Validate ISBN format (must be exactly 13 digits)
        if (!isbn.matches("\\d{13}")) {
            throw new InvalidISBNException("ISBN must be 13 digits");
        }

        // Convert copies to an integer
        int copies;
        try {
            copies = Integer.parseInt(copiesStr);
        } catch (NumberFormatException e) {
            throw new MalformedBookEntryException("Copies is not a number");
        }

        // Ensure copies is a positive number
        if (copies <= 0) {
            throw new MalformedBookEntryException("Copies must be positive");
        }

        // If everything is valid, return a new Book object
        return new Book(title, author, isbn, copies);
    }
}