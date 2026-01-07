package org.example;

import java.io.IOException;

public class FileProcessor {
    public void processData(String filePath) {
        try {
            if (filePath == null) {
                throw new IOException("Path is null");
            }
            System.out.println("Reading file from: " + filePath);
            // Imagine file reading logic here
        } catch (IOException e) {
            System.err.println("Error processing file: " + e.getMessage());
        } finally {
            System.out.println("Cleaning up resources...");
        }
    }
}
