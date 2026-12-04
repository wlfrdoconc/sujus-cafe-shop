package com.pluralsight.receipts;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class ReceiptReader {

    // Instance variable
    private final Path receiptDirectory;

    // Default constructor
    public ReceiptReader() {
        this("receipts");
    }

    // Constructor for custom receipt directory
    public ReceiptReader(String directory) {
        this.receiptDirectory = Paths.get(directory);
    }

    // Method to retrieve saved receipt files
    public List<Path> getReceiptFiles() throws IOException {

        // Handle missing receipt directory
        if (!Files.exists(receiptDirectory)) {
            return List.of();
        }

        // Retrieve and sort receipt files using Streams
        try (Stream<Path> files = Files.list(receiptDirectory)) {

            return files
                    .filter(Files::isRegularFile)
                    .filter(file -> file.toString().endsWith(".txt"))
                    .sorted(Comparator.reverseOrder())
                    .toList();
        }
    }

    // Method to read the selected receipt
    public String readReceipt(Path receiptFile) throws IOException {

        if (receiptFile == null || !Files.isRegularFile(receiptFile)) {
            throw new IOException("Receipt file not found.");
        }

        return Files.readString(receiptFile);
    }
}