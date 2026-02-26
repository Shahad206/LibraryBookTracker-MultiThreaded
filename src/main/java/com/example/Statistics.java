package com.example;

public class Statistics {

    private int totalBooks = 0;
    private int borrowedBooks = 0;
    private int returnedBooks = 0;

    // Process each line and update counters
    public synchronized void processLine(String line) {

        totalBooks++;

        if (line.contains("BORROW")) {
            borrowedBooks++;
        } 
        else if (line.contains("RETURN")) {
            returnedBooks++;
        }
    }

    // Print the final results
    public void printStats() {
        System.out.println("Total Books: " + totalBooks);
        System.out.println("Borrowed: " + borrowedBooks);
        System.out.println("Returned: " + returnedBooks);
    }
}