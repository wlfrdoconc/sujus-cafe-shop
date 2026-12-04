package com.pluralsight.ui.screens;

import com.pluralsight.services.BeverageCustomizer;
import com.pluralsight.services.OrderManager;
import com.pluralsight.ui.InputHelper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class BeverageScreenTest {

    // Instance variables
    private ByteArrayOutputStream output;
    private PrintStream originalOut;
    private OrderManager orderManager;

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
    private BeverageScreen createScreen(String input) {

        InputHelper inputHelper = new InputHelper(
                new Scanner(input)
        );

        return new BeverageScreen(
                inputHelper,
                new BeverageCustomizer(),
                orderManager
        );
    }

    // Test that all beverage options are displayed
    @Test
    void testDisplayScreen() {

        BeverageScreen screen = createScreen("0\n");

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("NEW BEVERAGE"));
        assertTrue(result.contains("1) Add Coffee"));
        assertTrue(result.contains("2) Add Tea"));
        assertTrue(result.contains("3) Add Frappe"));
        assertTrue(result.contains("4) Add Smoothie"));
        assertTrue(result.contains("5) Add Signature Beverage"));
        assertTrue(result.contains("0) Go Back"));
    }

    // Test returning without adding a beverage
    @Test
    void testGoBack() {

        BeverageScreen screen = createScreen("0\n");

        screen.displayScreen();

        assertTrue(
                orderManager.getCurrentOrder().getItems().isEmpty()
        );
    }

    // Test customizing and confirming a coffee
    @Test
    void testAddCoffee() {

        BeverageScreen screen = createScreen(
                "1\n1\n1\n1\n1\nN\nN\nY\n"
        );

        screen.displayScreen();

        assertTrue(output.toString().contains(
                "Beverage added successfully!"
        ));

        assertEquals(
                1,
                orderManager.getCurrentOrder().getItems().size()
        );
    }

    // Test customizing and confirming a tea
    @Test
    void testAddTea() {

        BeverageScreen screen = createScreen(
                "2\n1\n1\n1\n1\n50\nN\nY\n"
        );

        screen.displayScreen();

        assertTrue(output.toString().contains(
                "Beverage added successfully!"
        ));

        assertEquals(
                1,
                orderManager.getCurrentOrder().getItems().size()
        );
    }

    // Test customizing and confirming a frappe
    @Test
    void testAddFrappe() {

        BeverageScreen screen = createScreen(
                "3\n1\n1\n1\nN\nY\n"
        );

        screen.displayScreen();

        assertTrue(output.toString().contains(
                "Beverage added successfully!"
        ));

        assertEquals(
                1,
                orderManager.getCurrentOrder().getItems().size()
        );
    }

    // Test customizing and confirming a smoothie
    @Test
    void testAddSmoothie() {

        BeverageScreen screen = createScreen(
                "4\n1\n1\n1\nN\nY\n"
        );

        screen.displayScreen();

        assertTrue(output.toString().contains(
                "Beverage added successfully!"
        ));

        assertEquals(
                1,
                orderManager.getCurrentOrder().getItems().size()
        );
    }

    // Test adding beverage add-ons
    @Test
    void testAddBeverageAddOn() {

        BeverageScreen screen = createScreen(
                "1\n1\n1\n1\n1\nN\nY\n1\n2\nN\nY\n"
        );

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("Add-on added successfully!"));
        assertTrue(result.contains("Current price: $"));

        assertEquals(
                1,
                orderManager.getCurrentOrder().getItems().size()
        );
    }

    // Test cancelling a customized beverage
    @Test
    void testCancelBeverage() {

        BeverageScreen screen = createScreen(
                "1\n1\n1\n1\n1\nN\nN\nN\n"
        );

        screen.displayScreen();

        assertTrue(output.toString().contains(
                "Beverage order cancelled."
        ));

        assertTrue(
                orderManager.getCurrentOrder().getItems().isEmpty()
        );
    }

    // Test displaying customized beverage pricing
    @Test
    void testDisplayBeveragePrice() {

        BeverageScreen screen = createScreen(
                "1\n1\n1\n1\n1\nN\nN\nN\n"
        );

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("BEVERAGE SUMMARY"));
        assertTrue(result.contains("Total: $"));
    }

    // Test handling invalid customer input
    @Test
    void testInvalidInput() {

        BeverageScreen screen = createScreen(
                "abc\n10\n0\n"
        );

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("Invalid input"));
        assertTrue(result.contains("Please enter a number between"));
    }

    // Test adding a signature beverage
    @Test
    void testAddSignatureBeverage() {

        BeverageScreen screen = createScreen(
                "5\n1\n1\n1\nN\nY\n"
        );

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("SIGNATURE BEVERAGES"));
        assertTrue(result.contains("BEVERAGE SUMMARY"));
        assertTrue(result.contains("Beverage added successfully!"));

        assertEquals(
                1,
                orderManager.getCurrentOrder().getItems().size()
        );
    }

    // Test customizing a signature beverage with additional add-ons
    @Test
    void testSignatureBeverageAddOn() {

        BeverageScreen screen = createScreen(
                "5\n3\n1\n1\nY\n1\n2\nN\nY\n"
        );

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("Add-on added successfully!"));
        assertTrue(result.contains("Current price: $"));
        assertTrue(result.contains("Beverage added successfully!"));

        assertEquals(
                1,
                orderManager.getCurrentOrder().getItems().size()
        );
    }

    // Test cancelling a signature beverage
    @Test
    void testCancelSignatureBeverage() {

        BeverageScreen screen = createScreen(
                "5\n1\n1\n1\nN\nN\n"
        );

        screen.displayScreen();

        assertTrue(output.toString().contains(
                "Beverage order cancelled."
        ));

        assertTrue(
                orderManager.getCurrentOrder().getItems().isEmpty()
        );
    }

    // Test displaying signature beverage pricing
    @Test
    void testDisplaySignatureBeveragePrice() {

        BeverageScreen screen = createScreen(
                "5\n1\n1\n1\nN\nN\n"
        );

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("SIGNATURE BEVERAGES"));
        assertTrue(result.contains("BEVERAGE SUMMARY"));
        assertTrue(result.contains("Total: $"));
    }
}