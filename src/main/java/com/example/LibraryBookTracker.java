package com.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class LibraryBookTracker {

    public static void main(String[] args) {

        int validRecords = 0;
        int searchResults = 0;
        int booksAdded = 0;
        int errors = 0;

        ArrayList<Book> catalog = new ArrayList<>();

        try {

            // 1) Check arguments
            if (args.length < 2) {
                throw new InsufficientArgumentsException("Not enough arguments.");
            }

            String catalogFile = args[0];
            String operationArg = args[1];

            if (!catalogFile.endsWith(".txt")) {
                throw new InvalidFileNameException("Catalog file must end with .txt");
            }

            // FIXED: place errors.log in the same folder as the program
            String logPath = "errors.log";
            ErrorLogger logger = new ErrorLogger(logPath);

            // 2) Read catalog file
            try (BufferedReader br = new BufferedReader(new FileReader(catalogFile))) {
                String line;

                while ((line = br.readLine()) != null) {
                    try {
                        Book book = BookParser.parseLine(line);
                        catalog.add(book);
                        validRecords++;

                    } catch (BookCatalogException e) {
                        logger.logError("INVALID LINE: \"" + line + "\"",
                                e.getClass().getSimpleName() + ": " + e.getMessage());
                        errors++;
                    }
                }
            }

            // 3) Determine operation
            if (operationArg.contains(":")) {
                // ADD operation
                try {
                    Book newBook = BookParser.parseLine(operationArg);

                    // Check duplicate ISBN
                    for (Book b : catalog) {
                        if (b.getIsbn().equals(newBook.getIsbn())) {
                            throw new DuplicateISBNException("Duplicate ISBN found.");
                        }
                    }

                    // Add book
                    catalog.add(newBook);
                    booksAdded++;

                    // Append to file
                    try (FileWriter fw = new FileWriter(catalogFile, true)) {
                        fw.write("\n" + newBook.getTitle() + ":" + newBook.getAuthor() + ":" +
                                newBook.getIsbn() + ":" + newBook.getCopies());
                    }

                } catch (BookCatalogException e) {
                    errors++;
                    logger.logError("INVALID OPERATION ARG: \"" + operationArg + "\"",
                            e.getClass().getSimpleName() + ": " + e.getMessage());
                }

            } else {
                // SEARCH operation
                if (!operationArg.matches("\\d{13}")) {
                    errors++;
                    throw new InvalidISBNException("Search ISBN must be 13 digits.");
                }

                for (Book b : catalog) {
                    if (b.getIsbn().equals(operationArg)) {
                        System.out.printf("%-30s %-20s %-15s %5d%n",
                                b.getTitle(), b.getAuthor(), b.getIsbn(), b.getCopies());
                        searchResults++;
                    }
                }
            }

        } catch (BookCatalogException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("File error occurred.");
        } finally {

            // Print statistics
            System.out.println("Valid records: " + validRecords);
            System.out.println("Search results: " + searchResults);
            System.out.println("Books added: " + booksAdded);
            System.out.println("Errors: " + errors);

            // Mandatory message
            System.out.println("Thank you for using the Library Book Tracker.");
        }
    }
}