package com.pluralsight.ui.screens;

import com.pluralsight.services.OrderManager;
import com.pluralsight.services.SandwichCustomizer;
import com.pluralsight.ui.InputHelper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class SandwichScreenTest {

    // Instance variables
    private ByteArrayOutputStream output;
    private PrintStream originalOut;
    private OrderManager orderManager;

    // Set up test dependencies and capture console output
    @BeforeEach
    void setUp() {
        output = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(output));

        orderManager = new OrderManager();
    }

    // Restore original console output
    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    // Helper method to simulate customer input
    private SandwichScreen createScreen(String input) {

        InputHelper inputHelper = new InputHelper(
                new Scanner(input)
        );

        return new SandwichScreen(
                inputHelper,
                new SandwichCustomizer(),
                orderManager
        );
    }

    // Test that the sandwich menu is displayed
    @Test
    void testDisplayScreen() {

        SandwichScreen screen = createScreen("0\n");

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("NEW SANDWICH"));
        assertTrue(result.contains("1) Customize Sandwich"));
        assertTrue(result.contains("2) Add Signature Sandwich"));
        assertTrue(result.contains("0) Go Back"));
    }

    // Test that the customer can return without ordering
    @Test
    void testGoBack() {

        SandwichScreen screen = createScreen("0\n");

        screen.displayScreen();

        assertFalse(output.toString().contains("SANDWICH SUMMARY"));
    }

    // Test that sandwich customization displays the summary
    @Test
    void testCustomizeSandwich() {

        SandwichScreen screen = createScreen(
                "1\n1\n1\nY\n1\nN\nN\n"
        );

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("SANDWICH SUMMARY"));
        assertTrue(result.contains("Total: $"));
    }

    // Test that a topping can be added
    @Test
    void testAddTopping() {

        SandwichScreen screen = createScreen(
                "1\n1\n1\nY\n1\nY\n1\n2\nN\nN\n"
        );

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("Topping added successfully!"));
        assertTrue(result.contains("Current price: $"));
    }

    // Test that the customer can cancel the sandwich
    @Test
    void testCancelSandwich() {

        SandwichScreen screen = createScreen(
                "1\n1\n1\nY\n1\nN\nN\n"
        );

        screen.displayScreen();

        assertTrue(output.toString().contains(
                "Sandwich order cancelled."
        ));
    }

    // Test that invalid input is handled
    @Test
    void testInvalidInput() {

        SandwichScreen screen = createScreen(
                "abc\n5\n0\n"
        );

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("Invalid input"));
        assertTrue(result.contains("Please enter a number between"));
    }

    // Test displaying the signature sandwich menu
    @Test
    void testDisplaySignatureSandwichMenu() {

        SandwichScreen screen = createScreen(
                "2\n1\n1\n1\nY\n1\nN\nN\n"
        );

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("SIGNATURE SANDWICHES"));
        assertTrue(result.contains("SANDWICH SUMMARY"));
    }

    // Test adding a signature sandwich
    @Test
    void testAddSignatureSandwich() {

        SandwichScreen screen = createScreen(
                "2\n1\n1\n1\nY\n1\nN\nY\n"
        );

        screen.displayScreen();

        assertTrue(output.toString().contains(
                "Sandwich added successfully!"
        ));

        assertEquals(
                1,
                orderManager.getCurrentOrder().getItems().size()
        );
    }

    // Test adding additional toppings to a signature sandwich
    @Test
    void testSignatureSandwichTopping() {

        SandwichScreen screen = createScreen(
                "2\n3\n1\n1\nY\n1\nY\n1\n2\nN\nY\n"
        );

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("Topping added successfully!"));
        assertTrue(result.contains("Current price: $"));
        assertTrue(result.contains("Sandwich added successfully!"));

        assertEquals(
                1,
                orderManager.getCurrentOrder().getItems().size()
        );
    }

    // Test cancelling a signature sandwich
    @Test
    void testCancelSignatureSandwich() {

        SandwichScreen screen = createScreen(
                "2\n1\n1\n1\nY\n1\nN\nN\n"
        );

        screen.displayScreen();

        assertTrue(output.toString().contains(
                "Sandwich order cancelled."
        ));

        assertTrue(
                orderManager.getCurrentOrder().getItems().isEmpty()
        );
    }

    // Test displaying signature sandwich pricing
    @Test
    void testDisplaySignatureSandwichPrice() {

        SandwichScreen screen = createScreen(
                "2\n2\n1\n1\nY\n1\nN\nN\n"
        );

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("SANDWICH SUMMARY"));
        assertTrue(result.contains("Total: $"));
    }
}