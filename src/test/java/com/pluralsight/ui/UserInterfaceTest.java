package com.pluralsight.ui;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class UserInterfaceTest {

    // Instance variables
    private ByteArrayOutputStream output;
    private PrintStream originalOut;

    // Set up test dependencies
    @BeforeEach
    void setUp() {

        output = new ByteArrayOutputStream();
        originalOut = System.out;

        System.setOut(new PrintStream(output));
    }

    // Restore original console output
    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    // Helper method to simulate customer input
    private UserInterface createUserInterface(String input) {

        return new UserInterface(new Scanner(input));
    }

    // Test initializing the user interface
    @Test
    void testInitializeUserInterface() {

        UserInterface userInterface = createUserInterface("0\n");

        assertNotNull(userInterface);
    }

    // Test displaying the home menu
    @Test
    void testDisplayHomeScreen() {

        UserInterface userInterface = createUserInterface("0\n");

        userInterface.run();

        String result = output.toString();

        assertTrue(result.contains("SUJU'S CAFE SHOP"));
        assertTrue(result.contains("1) New Order"));
        assertTrue(result.contains("2) View Order History"));
        assertTrue(result.contains("0) Exit"));
    }

    // Test exiting the application
    @Test
    void testExitApplication() {

        UserInterface userInterface = createUserInterface("0\n");

        userInterface.run();

        assertTrue(output.toString().contains(
                "Thank you for visiting Suju's Cafe Shop!"
        ));
    }

    // Test creating a new order
    @Test
    void testCreateNewOrder() {

        UserInterface userInterface = createUserInterface(
                "1\n0\n0\n0\n"
        );

        userInterface.run();

        String result = output.toString();

        assertTrue(result.contains("New order created successfully!"));
        assertTrue(result.contains("NEW ORDER"));
    }

    // Test navigating to order history
    @Test
    void testViewOrderHistory() {

        UserInterface userInterface = createUserInterface(
                "2\n0\n0\n"
        );

        userInterface.run();

        assertTrue(output.toString().contains("ORDER HISTORY"));
    }

    // Test returning from order history and exiting
    @Test
    void testReturnFromOrderHistory() {

        UserInterface userInterface = createUserInterface(
                "2\n0\n0\n"
        );

        userInterface.run();

        String result = output.toString();

        assertTrue(result.contains("ORDER HISTORY"));
        assertTrue(result.contains(
                "Thank you for visiting Suju's Cafe Shop!"
        ));
    }

    // Test that viewing history does not create a new order
    @Test
    void testOrderHistoryWithoutNewOrder() {

        UserInterface userInterface = createUserInterface(
                "2\n0\n0\n"
        );

        userInterface.run();

        String result = output.toString();

        assertTrue(result.contains("ORDER HISTORY"));
        assertFalse(result.contains("New order created successfully!"));
    }

    // Test handling invalid home menu input
    @Test
    void testInvalidInput() {

        UserInterface userInterface = createUserInterface(
                "abc\n10\n0\n"
        );

        userInterface.run();

        String result = output.toString();

        assertTrue(result.contains("Invalid input"));
        assertTrue(result.contains("Please enter a number between"));
    }
}