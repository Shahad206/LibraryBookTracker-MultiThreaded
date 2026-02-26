package com.example;

import java.util.List;

public class OperationAnalyzerThread extends Thread {

    private List<String> lines;
    private Statistics stats;

    // Constructor to receive the shared list and statistics object
    public OperationAnalyzerThread(List<String> lines, Statistics stats) {
        this.lines = lines;
        this.stats = stats;
    }

    @Override
    public void run() {
System.out.println("Thread 2 (OperationAnalyzerThread) started...");
        // Process each line and update statistics
        synchronized (lines) {
            for (String line : lines) {
                stats.processLine(line);
            }
        }
    }
}