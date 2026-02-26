package com.example;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class ErrorLogger {

    private String logPath;

    // Constructor: stores the path of the log file to write errors into
    public ErrorLogger(String logPath) {
        this.logPath = logPath;
    }

    // Writes an error entry to the log file with a timestamp
    public void logError(String offendingText, String errorMessage) {
        try (FileWriter writer = new FileWriter(logPath, true)) {

            // Generate a timestamp for when the error occurred
            String timestamp = LocalDateTime.now().toString();

            // Format the log entry: [time] offending text – error message
            String line = "[" + timestamp + "] "
                        + offendingText + " – "
                        + errorMessage + "\n";

            // Append the formatted line to the log file
            writer.write(line);

        } catch (IOException e) {
            // If logging fails, print a simple message to the console
            System.out.println("Could not write to log file.");
        }
    }
}