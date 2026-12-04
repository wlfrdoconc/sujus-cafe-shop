package com.pluralsight.receipts;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptReaderTest {

    // Temporary directory for testing
    @TempDir
    Path tempDir;

    // Instance variable
    private ReceiptReader receiptReader;

    // Initialize the receipt reader before each test
    @BeforeEach
    void setUp() {
        receiptReader = new ReceiptReader(tempDir.toString());
    }

    // Test retrieving a saved receipt
    @Test
    void testGetReceiptFiles() throws IOException {

        Files.writeString(
                tempDir.resolve("receipt1.txt"),
                "Test Receipt"
        );

        List<Path> receipts = receiptReader.getReceiptFiles();

        assertEquals(1, receipts.size());
        assertEquals(
                "receipt1.txt",
                receipts.get(0).getFileName().toString()
        );
    }

    // Test retrieving multiple receipts
    @Test
    void testGetMultipleReceipts() throws IOException {

        Files.writeString(tempDir.resolve("receipt1.txt"), "Receipt 1");
        Files.writeString(tempDir.resolve("receipt2.txt"), "Receipt 2");
        Files.writeString(tempDir.resolve("receipt3.txt"), "Receipt 3");

        List<Path> receipts = receiptReader.getReceiptFiles();

        assertEquals(3, receipts.size());
    }

    // Test reading receipt contents
    @Test
    void testReadReceipt() throws IOException {

        String expected = "Suju's Cafe Shop\nTotal: $10.50";

        Path receipt = tempDir.resolve("receipt1.txt");

        Files.writeString(receipt, expected);

        String result = receiptReader.readReceipt(receipt);

        assertEquals(expected, result);
    }

    // Test an empty receipt directory
    @Test
    void testEmptyReceiptDirectory() throws IOException {

        List<Path> receipts = receiptReader.getReceiptFiles();

        assertTrue(receipts.isEmpty());
    }

    // Test a missing receipt directory
    @Test
    void testMissingReceiptDirectory() throws IOException {

        ReceiptReader reader = new ReceiptReader(
                tempDir.resolve("missing").toString()
        );

        assertTrue(reader.getReceiptFiles().isEmpty());
    }

    // Test reading a nonexistent receipt
    @Test
    void testMissingReceiptFile() {

        Path missingReceipt = tempDir.resolve("missing.txt");

        assertThrows(
                IOException.class,
                () -> receiptReader.readReceipt(missingReceipt)
        );
    }

    // Test reading a null receipt
    @Test
    void testNullReceiptFile() {

        assertThrows(
                IOException.class,
                () -> receiptReader.readReceipt(null)
        );
    }

    // Test filtering non-receipt files
    @Test
    void testFilterNonReceiptFiles() throws IOException {

        Files.writeString(tempDir.resolve("receipt1.txt"), "Receipt");
        Files.writeString(tempDir.resolve("notes.csv"), "Notes");
        Files.writeString(tempDir.resolve("image.png"), "Image");

        List<Path> receipts = receiptReader.getReceiptFiles();

        assertEquals(1, receipts.size());

        assertEquals(
                "receipt1.txt",
                receipts.get(0).getFileName().toString()
        );
    }

    // Test sorting receipts in reverse filename order
    @Test
    void testSortReceiptFiles() throws IOException {

        Files.writeString(tempDir.resolve("receipt1.txt"), "Receipt 1");
        Files.writeString(tempDir.resolve("receipt3.txt"), "Receipt 3");
        Files.writeString(tempDir.resolve("receipt2.txt"), "Receipt 2");

        List<Path> receipts = receiptReader.getReceiptFiles();

        assertEquals(
                "receipt3.txt",
                receipts.get(0).getFileName().toString()
        );

        assertEquals(
                "receipt2.txt",
                receipts.get(1).getFileName().toString()
        );

        assertEquals(
                "receipt1.txt",
                receipts.get(2).getFileName().toString()
        );
    }

    // Test ignoring subdirectories
    @Test
    void testIgnoreSubdirectories() throws IOException {

        Files.createDirectory(tempDir.resolve("archive.txt"));

        Files.writeString(
                tempDir.resolve("receipt1.txt"),
                "Receipt"
        );

        assertEquals(1, receiptReader.getReceiptFiles().size());
    }
}