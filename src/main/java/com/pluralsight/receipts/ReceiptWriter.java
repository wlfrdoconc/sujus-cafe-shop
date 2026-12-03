package com.pluralsight.receipts;

import com.pluralsight.models.Order;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;

// Class responsible for saving customer receipts to text files
public class ReceiptWriter {

    // Instance variables
    private final ReceiptFormatter formatter;
    private final Path receiptsDirectory;

    // Constructor
    public ReceiptWriter() {
        this(Path.of("receipts"));
    }

    // Constructor supporting a custom directory for testing
    public ReceiptWriter(Path receiptsDirectory) {
        this.formatter = new ReceiptFormatter();
        this.receiptsDirectory = receiptsDirectory;
    }

    // Method to write a customer receipt to a text file
    public Path writeReceipt(Order order) throws IOException {

        // Validate the order
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        // Create the receipts directory if it does not exist
        Files.createDirectories(receiptsDirectory);

        // Generate a timestamp for the receipt filename
        DateTimeFormatter dateFormatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS");

        String timestamp = LocalDateTime.now().format(dateFormatter);

        // Create the receipt filename
        String fileName = timestamp + ".txt";

        // Construct the complete file path
        Path filePath = receiptsDirectory.resolve(fileName);

        // Generate the formatted receipt
        String receipt = formatter.formatReceipt(order);

        // Write the receipt without overwriting an existing file
        Files.writeString(filePath, receipt, StandardOpenOption.CREATE_NEW);

        // Return the location of the saved receipt
        return filePath;
    }
}