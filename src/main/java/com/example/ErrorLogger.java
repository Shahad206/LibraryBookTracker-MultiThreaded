package com.example;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class ErrorLogger {

    private String logPath;

    public ErrorLogger(String logPath) {
        this.logPath = logPath;
    }

    public void logError(String offendingText, String errorMessage) {
        try (FileWriter writer = new FileWriter(logPath, true)) {
            String timestamp = LocalDateTime.now().toString();
            String line = "[" + timestamp + "] " 
                        + offendingText + " – " 
                        + errorMessage + "\n";

            writer.write(line);

        } catch (IOException e) {
            System.out.println("Could not write to log file.");
        }
    }
}