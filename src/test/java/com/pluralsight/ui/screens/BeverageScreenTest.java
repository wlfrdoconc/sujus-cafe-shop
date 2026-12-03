package com.pluralsight.ui.screens;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class BeverageScreenTest {

    // Test that the beverage screen displays all menu options
    @Test
    void testDisplayScreen() {

        // Capture console output
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            // Redirect console output
            System.setOut(new PrintStream(output));

            // Create and display the beverage screen
            BeverageScreen screen = new BeverageScreen();
            screen.displayScreen();

            // Convert captured output into a string
            String result = output.toString();

            // Verify that all expected menu options are displayed
            assertTrue(result.contains("NEW BEVERAGE"));
            assertTrue(result.contains("1) Add Coffee"));
            assertTrue(result.contains("2) Add Tea"));
            assertTrue(result.contains("3) Add Smoothie"));
            assertTrue(result.contains("0) Go Back"));

        } finally {
            // Restore the original console output
            System.setOut(originalOut);
        }
    }
}