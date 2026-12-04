package com.pluralsight.ui.screens;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.sandwiches.*;
import com.pluralsight.models.Sandwich;
import com.pluralsight.services.OrderManager;
import com.pluralsight.services.SandwichCustomizer;
import com.pluralsight.receipts.ReceiptFormatter;
import com.pluralsight.receipts.ReceiptWriter;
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

class CheckoutScreenTest {

    // Instance variables
    private ByteArrayOutputStream output;
    private PrintStream originalOut;
    private OrderManager orderManager;

    // Temporary directory for generated test receipts
    @TempDir
    Path receiptsDirectory;

    // Set up test dependencies
    @BeforeEach
    void setUp() {

        output = new ByteArrayOutputStream();
        originalOut = System.out;

        System.setOut(new PrintStream(output));

        orderManager = new OrderManager();
        orderManager.createOrder();
    }

    // Restore original console output
    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    // Helper method to simulate customer input
    private CheckoutScreen createScreen(String input) {

        InputHelper inputHelper = new InputHelper(
                new Scanner(input)
        );

        ReceiptFormatter receiptFormatter = new ReceiptFormatter();

        ReceiptWriter receiptWriter = new ReceiptWriter(
                receiptsDirectory
        );

        return new CheckoutScreen(
                inputHelper,
                orderManager,
                receiptFormatter,
                receiptWriter
        );
    }

    // Helper method to add a sandwich to the order
    private void addTestSandwich() {

        SandwichCustomizer customizer = new SandwichCustomizer();

        Sandwich sandwich = customizer.customizeSandwich(
                Size.values()[0],
                BreadType.values()[0],
                true,
                IncludedSideType.values()[0]
        );

        orderManager.addItem(sandwich);
    }

    // Test displaying the checkout summary
    @Test
    void testDisplayScreen() {

        addTestSandwich();

        CheckoutScreen screen = createScreen("N\n");

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("CHECKOUT"));
        assertTrue(result.contains("Custom Sandwich"));
        assertTrue(result.contains("Subtotal:"));
        assertTrue(result.contains("Tax:"));
        assertTrue(result.contains("Total:"));
    }

    // Test preventing checkout of an empty order
    @Test
    void testEmptyOrder() {

        CheckoutScreen screen = createScreen("");

        screen.displayScreen();

        assertTrue(output.toString().contains(
                "Cannot checkout an empty order."
        ));

        assertTrue(orderManager.hasActiveOrder());
    }

    // Test successful checkout
    @Test
    void testConfirmCheckout() {

        addTestSandwich();

        CheckoutScreen screen = createScreen("Y\n");

        screen.displayScreen();

        assertFalse(orderManager.hasActiveOrder());

        assertTrue(output.toString().contains(
                "Checkout completed successfully!"
        ));
    }

    // Test receipt generation
    @Test
    void testReceiptGeneration() throws IOException {

        addTestSandwich();

        CheckoutScreen screen = createScreen("Y\n");

        screen.displayScreen();

        // Verify that a receipt file was created
        try (var files = Files.list(receiptsDirectory)) {
            assertEquals(1, files.count());
        }
    }

    // Test cancelling checkout
    @Test
    void testCancelCheckout() throws IOException {

        addTestSandwich();

        CheckoutScreen screen = createScreen("N\n");

        screen.displayScreen();

        assertFalse(orderManager.hasActiveOrder());

        assertTrue(output.toString().contains(
                "Checkout cancelled."
        ));

        // Verify that no receipt was generated
        try (var files = Files.list(receiptsDirectory)) {
            assertEquals(0, files.count());
        }
    }

    // Test handling invalid customer input
    @Test
    void testInvalidInput() {

        addTestSandwich();

        CheckoutScreen screen = createScreen("abc\nN\n");

        screen.displayScreen();

        assertTrue(output.toString().contains("Invalid input"));
        assertFalse(orderManager.hasActiveOrder());
    }

    // Test checkout without an active order
    @Test
    void testNoActiveOrder() {

        orderManager.cancelOrder();

        CheckoutScreen screen = createScreen("");

        screen.displayScreen();

        assertTrue(output.toString().contains("No active order."));
    }
}