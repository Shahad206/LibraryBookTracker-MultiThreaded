package com.example;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Create a shared list to store lines read from the file
        List<String> lines = new ArrayList<>();

        // Create a Statistics object to calculate the results
        Statistics stats = new Statistics();

        // Create a thread to read the file
        FileReaderThread reader = new FileReaderThread(lines, "catalog.txt");

        // Create a thread to analyze the operations
        OperationAnalyzerThread analyzer = new OperationAnalyzerThread(lines, stats);

        // Start the file reader thread
        reader.start();

        // Wait for the reader thread to finish
        try {
            reader.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Start the analyzer thread
        analyzer.start();

        // Wait for the analyzer thread to finish
        try {
            analyzer.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Print the final statistics
        stats.printStats();
    }
}