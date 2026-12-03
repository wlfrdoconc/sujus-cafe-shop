package com.pluralsight.ui.screens;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class OrderScreenTest {

    private OrderScreen orderScreen;
    private ByteArrayOutputStream output;
    private PrintStream originalOut;

    // Initialize objects before each test
    @BeforeEach
    void setUp() {
        orderScreen = new OrderScreen();

        // Capture console output
        output = new ByteArrayOutputStream();

        // Save the original console output
        originalOut = System.out;

        // Redirect console output for testing
        System.setOut(new PrintStream(output));
    }

    // Restore the original console output after each test
    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    // Test if the order screen title is displayed
    @Test
    void testDisplayOrderTitle() {
        orderScreen.displayScreen();

        assertTrue(output.toString().contains("NEW ORDER"));
    }

    // Test if all order menu options are displayed
    @Test
    void testDisplayOrderOptions() {
        orderScreen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("1) Add Beverage"));
        assertTrue(result.contains("2) Add Sandwich"));
        assertTrue(result.contains("3) Add Side"));
        assertTrue(result.contains("4) View Current Order"));
        assertTrue(result.contains("5) Checkout"));
        assertTrue(result.contains("0) Cancel Order"));
    }
}
