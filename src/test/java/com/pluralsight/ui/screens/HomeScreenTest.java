package com.pluralsight.ui.screens;

import com.pluralsight.receipts.ReceiptReader;
import com.pluralsight.services.OrderManager;
import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class HomeScreenTest {

    // Instance variables
    private ByteArrayOutputStream output;
    private PrintStream originalOut;
    private OrderManager orderManager;
    private boolean orderScreenDisplayed;
    private boolean orderHistoryScreenDisplayed;

    // Set up test dependencies
    @BeforeEach
    void setUp() {

        output = new ByteArrayOutputStream();
        originalOut = System.out;

        System.setOut(new PrintStream(output));

        orderManager = new OrderManager();
        orderScreenDisplayed = false;
        orderHistoryScreenDisplayed = false;
    }

    // Restore original console output
    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    // Helper method to simulate customer input
    private HomeScreen createScreen(String input) {

        InputHelper inputHelper = new InputHelper(
                new Scanner(input)
        );

        // Create placeholder product screens
        Screen beverageScreen = () -> {};
        Screen sandwichScreen = () -> {};
        Screen sideScreen = () -> {};
        Screen checkoutScreen = () -> {};

        // Simulate navigation to OrderScreen
        OrderScreen orderScreen = new OrderScreen(
                inputHelper,
                orderManager,
                beverageScreen,
                sandwichScreen,
                sideScreen,
                checkoutScreen
        ) {

            @Override
            public void displayScreen() {
                orderScreenDisplayed = true;
            }
        };

        // Simulate navigation to OrderHistoryScreen
        OrderHistoryScreen orderHistoryScreen = new OrderHistoryScreen(
                inputHelper,
                new ReceiptReader()
        ) {

            @Override
            public void displayScreen() {
                orderHistoryScreenDisplayed = true;
            }
        };

        // Return the initialized HomeScreen
        return new HomeScreen(
                inputHelper,
                orderManager,
                orderScreen,
                orderHistoryScreen
        );
    }

    // Test that all home menu options are displayed
    @Test
    void testDisplayScreen() {

        HomeScreen screen = createScreen("0\n");

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("SUJU'S CAFE SHOP"));
        assertTrue(result.contains("1) New Order"));
        assertTrue(result.contains("2) View Order History"));
        assertTrue(result.contains("0) Exit"));
    }

    // Test that the customer can create a new order
    @Test
    void testCreateOrder() {

        HomeScreen screen = createScreen("1\n0\n");

        screen.displayScreen();

        assertNotNull(orderManager.getCurrentOrder());
        assertTrue(orderManager.hasActiveOrder());
    }

    // Test navigation to the order screen
    @Test
    void testNavigateToOrderScreen() {

        HomeScreen screen = createScreen("1\n0\n");

        screen.displayScreen();

        assertTrue(orderScreenDisplayed);
        assertFalse(orderHistoryScreenDisplayed);
    }

    // Test navigation to the order history screen
    @Test
    void testNavigateToOrderHistoryScreen() {

        HomeScreen screen = createScreen("2\n0\n");

        screen.displayScreen();

        assertTrue(orderHistoryScreenDisplayed);
        assertFalse(orderScreenDisplayed);
    }

    // Test viewing order history without creating a new order
    @Test
    void testOrderHistoryDoesNotCreateOrder() {

        HomeScreen screen = createScreen("2\n0\n");

        screen.displayScreen();

        assertTrue(orderHistoryScreenDisplayed);
        assertFalse(orderManager.hasActiveOrder());
    }

    // Test creating a new order after viewing order history
    @Test
    void testCreateOrderAfterViewingHistory() {

        HomeScreen screen = createScreen("2\n1\n0\n");

        screen.displayScreen();

        assertTrue(orderHistoryScreenDisplayed);
        assertTrue(orderScreenDisplayed);
        assertTrue(orderManager.hasActiveOrder());
    }

    // Test that the customer can exit the application
    @Test
    void testExit() {

        HomeScreen screen = createScreen("0\n");

        screen.displayScreen();

        assertTrue(output.toString().contains(
                "Thank you for visiting Suju's Cafe Shop!"
        ));

        assertFalse(orderManager.hasActiveOrder());
        assertFalse(orderScreenDisplayed);
        assertFalse(orderHistoryScreenDisplayed);
    }

    // Test that invalid input is handled
    @Test
    void testInvalidInput() {

        HomeScreen screen = createScreen("abc\n5\n0\n");

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("Invalid input"));
        assertTrue(result.contains("Please enter a number between"));
    }
}