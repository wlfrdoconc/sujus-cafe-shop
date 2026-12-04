package com.pluralsight.ui.screens;

import com.pluralsight.services.OrderManager;
import com.pluralsight.ui.InputHelper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class SideScreenTest {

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
    private SideScreen createScreen(String input) {

        InputHelper inputHelper = new InputHelper(
                new Scanner(input)
        );

        return new SideScreen(inputHelper, orderManager);
    }

    // Test displaying available sides and prices
    @Test
    void testDisplayScreen() {

        SideScreen screen = createScreen("0\n");

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("SIDES"));
        assertTrue(result.contains("$"));
        assertTrue(result.contains("0) Go Back"));
    }

    // Test adding a side to the current order
    @Test
    void testAddSide() {

        SideScreen screen = createScreen("1\nY\n");

        screen.displayScreen();

        assertEquals(
                1,
                orderManager.getCurrentOrder().getItems().size()
        );

        assertTrue(output.toString().contains(
                "Side added successfully!"
        ));
    }

    // Test cancelling a side selection
    @Test
    void testCancelSide() {

        SideScreen screen = createScreen("1\nN\n");

        screen.displayScreen();

        assertTrue(
                orderManager.getCurrentOrder().getItems().isEmpty()
        );

        assertTrue(output.toString().contains(
                "Side order cancelled."
        ));
    }

    // Test returning to OrderScreen
    @Test
    void testGoBack() {

        SideScreen screen = createScreen("0\n");

        screen.displayScreen();

        assertTrue(
                orderManager.getCurrentOrder().getItems().isEmpty()
        );
    }

    // Test handling invalid customer input
    @Test
    void testInvalidInput() {

        SideScreen screen = createScreen("abc\n-1\n0\n");

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("Invalid input"));
        assertTrue(result.contains("Please enter a number between"));
    }
}