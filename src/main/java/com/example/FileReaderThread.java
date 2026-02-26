package com.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class FileReaderThread extends Thread {

    private List<String> lines;
    private String filePath;

    // Constructor to receive the shared list and file path
    public FileReaderThread(List<String> lines, String filePath) {
        this.lines = lines;
        this.filePath = filePath;
    }

    @Override
    public void run() {
        
System.out.println("Thread 1 (FileReaderThread) started...");

        // Read the file line by line
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;

            // Add each line to the shared list
            while ((line = br.readLine()) != null) {
                synchronized (lines) {
                    lines.add(line);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}