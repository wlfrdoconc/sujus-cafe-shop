package com.pluralsight.ui.screens;

import com.pluralsight.receipts.ReceiptReader;
import com.pluralsight.ui.InputHelper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class OrderHistoryScreenTest {

    // Temporary directory for testing
    @TempDir
    Path tempDir;

    // Instance variables
    private ByteArrayOutputStream output;
    private PrintStream originalOut;
    private ReceiptReader receiptReader;

    // Set up test dependencies
    @BeforeEach
    void setUp() {

        output = new ByteArrayOutputStream();
        originalOut = System.out;

        System.setOut(new PrintStream(output));

        receiptReader = new ReceiptReader(tempDir.toString());
    }

    // Restore original console output
    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    // Helper method to simulate customer input
    private OrderHistoryScreen createScreen(String input) {

        InputHelper inputHelper = new InputHelper(
                new Scanner(input)
        );

        return new OrderHistoryScreen(
                inputHelper,
                receiptReader
        );
    }

    // Test displaying the order history screen
    @Test
    void testDisplayScreen() {

        OrderHistoryScreen screen = createScreen("");

        screen.displayScreen();

        assertTrue(output.toString().contains("ORDER HISTORY"));
    }

    // Test displaying an empty order history
    @Test
    void testEmptyOrderHistory() {

        OrderHistoryScreen screen = createScreen("");

        screen.displayScreen();

        assertTrue(output.toString().contains(
                "No previous receipts found."
        ));
    }

    // Test displaying available receipts
    @Test
    void testDisplayAvailableReceipts() throws IOException {

        Files.writeString(
                tempDir.resolve("receipt1.txt"), "Receipt 1"
        );

        Files.writeString(
                tempDir.resolve("receipt2.txt"), "Receipt 2"
        );

        OrderHistoryScreen screen = createScreen("0\n");

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("receipt1.txt"));
        assertTrue(result.contains("receipt2.txt"));
        assertTrue(result.contains("0) Go Back"));
    }

    // Test selecting and displaying a receipt
    @Test
    void testSelectReceipt() throws IOException {

        Files.writeString(
                tempDir.resolve("receipt1.txt"),
                "Suju's Cafe Shop\nTotal: $10.50"
        );

        OrderHistoryScreen screen = createScreen("1\n");

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("SAVED RECEIPT"));
        assertTrue(result.contains("Suju's Cafe Shop"));
        assertTrue(result.contains("Total: $10.50"));
    }

    // Test selecting the correct receipt
    @Test
    void testSelectCorrectReceipt() throws IOException {

        Files.writeString(
                tempDir.resolve("receipt1.txt"),
                "First order contents"
        );

        Files.writeString(
                tempDir.resolve("receipt2.txt"),
                "Second order contents"
        );

        OrderHistoryScreen screen = createScreen("1\n");

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("Second order contents"));
        assertFalse(result.contains("First order contents"));
    }

    // Test returning to the home screen
    @Test
    void testGoBack() throws IOException {

        Files.writeString(
                tempDir.resolve("receipt1.txt"), "Test Receipt"
        );

        OrderHistoryScreen screen = createScreen("0\n");

        screen.displayScreen();

        assertFalse(output.toString().contains("SAVED RECEIPT"));
    }

    // Test handling invalid customer input
    @Test
    void testInvalidInput() throws IOException {

        Files.writeString(
                tempDir.resolve("receipt1.txt"), "Test Receipt"
        );

        OrderHistoryScreen screen = createScreen(
                "abc\n10\n0\n"
        );

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("Invalid input"));
        assertTrue(result.contains("Please enter a number between"));
    }

    // Test handling a missing receipt directory
    @Test
    void testMissingReceiptDirectory() {

        receiptReader = new ReceiptReader(
                tempDir.resolve("missing").toString()
        );

        OrderHistoryScreen screen = createScreen("");

        screen.displayScreen();

        assertTrue(output.toString().contains(
                "No previous receipts found."
        ));
    }

    // Test ignoring non-receipt files
    @Test
    void testIgnoreNonReceiptFiles() throws IOException {

        Files.writeString(
                tempDir.resolve("receipt1.txt"), "Test Receipt"
        );

        Files.writeString(
                tempDir.resolve("notes.csv"), "Test Notes"
        );

        OrderHistoryScreen screen = createScreen("0\n");

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("receipt1.txt"));
        assertFalse(result.contains("notes.csv"));
    }

    // Test handling receipt retrieval errors
    @Test
    void testReceiptRetrievalError() throws IOException {

        Path invalidDirectory = tempDir.resolve("invalid.txt");

        Files.writeString(invalidDirectory, "Not a directory");

        receiptReader = new ReceiptReader(
                invalidDirectory.toString()
        );

        OrderHistoryScreen screen = createScreen("");

        screen.displayScreen();

        assertTrue(output.toString().contains(
                "Unable to retrieve receipt:"
        ));
    }
}