package com.pluralsight.ui.screens;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.sandwiches.*;
import com.pluralsight.models.Order;
import com.pluralsight.models.Sandwich;
import com.pluralsight.services.OrderManager;
import com.pluralsight.services.SandwichCustomizer;
import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class OrderScreenTest {

    // Instance variables
    private ByteArrayOutputStream output;
    private PrintStream originalOut;
    private OrderManager orderManager;
    private boolean beverageScreenDisplayed;
    private boolean sandwichScreenDisplayed;

    // Set up test dependencies and capture console output
    @BeforeEach
    void setUp() {

        output = new ByteArrayOutputStream();
        originalOut = System.out;

        System.setOut(new PrintStream(output));

        orderManager = new OrderManager();
        orderManager.createOrder();

        beverageScreenDisplayed = false;
        sandwichScreenDisplayed = false;
    }

    // Restore original console output
    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    // Helper method to simulate customer input
    private OrderScreen createScreen(String input) {

        InputHelper inputHelper = new InputHelper(
                new Scanner(input)
        );

        Screen beverageScreen = () ->
                beverageScreenDisplayed = true;

        Screen sandwichScreen = () ->
                sandwichScreenDisplayed = true;

        // Create placeholder side screen
        Screen sideScreen = () -> {};

        // Create placeholder checkout screen
        Screen checkoutScreen = () -> {};

        return new OrderScreen(
                inputHelper,
                orderManager,
                beverageScreen,
                sandwichScreen,
                sideScreen,
                checkoutScreen
        );
    }

    // Helper method to add a sandwich to the current order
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

    // Test that all menu options are displayed
    @Test
    void testDisplayScreen() {

        OrderScreen screen = createScreen("0\nY\n");

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("NEW ORDER"));
        assertTrue(result.contains("1) Add Beverage"));
        assertTrue(result.contains("2) Add Sandwich"));
        assertTrue(result.contains("3) Add Side"));
        assertTrue(result.contains("4) View Current Order"));
        assertTrue(result.contains("5) Remove Item"));
        assertTrue(result.contains("6) Checkout"));
        assertTrue(result.contains("0) Cancel Order"));
    }

    // Test navigation to BeverageScreen
    @Test
    void testNavigateToBeverageScreen() {

        OrderScreen screen = createScreen("1\n0\nY\n");

        screen.displayScreen();

        assertTrue(beverageScreenDisplayed);
    }

    // Test navigation to SandwichScreen
    @Test
    void testNavigateToSandwichScreen() {

        OrderScreen screen = createScreen("2\n0\nY\n");

        screen.displayScreen();

        assertTrue(sandwichScreenDisplayed);
    }

    // Test displaying the current order
    @Test
    void testViewCurrentOrder() {

        addTestSandwich();

        OrderScreen screen = createScreen("4\n0\nY\n");

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("CURRENT ORDER"));
        assertTrue(result.contains("Subtotal:"));
        assertTrue(result.contains("Tax:"));
        assertTrue(result.contains("Total:"));
    }

    // Test displaying an empty order
    @Test
    void testViewEmptyOrder() {

        OrderScreen screen = createScreen("4\n0\nY\n");

        screen.displayScreen();

        assertTrue(output.toString().contains(
                "Your order is empty."
        ));
    }

    // Test removing an item from the current order
    @Test
    void testRemoveOrderItem() {

        addTestSandwich();

        Order order = orderManager.getCurrentOrder();

        OrderScreen screen = createScreen(
                "5\n1\nY\n0\nY\n"
        );

        screen.displayScreen();

        assertTrue(order.getItems().isEmpty());

        assertTrue(output.toString().contains(
                "Item removed successfully!"
        ));
    }

    // Test order cancellation
    @Test
    void testCancelOrder() {

        OrderScreen screen = createScreen("0\nY\n");

        screen.displayScreen();

        assertFalse(orderManager.hasActiveOrder());

        assertTrue(output.toString().contains(
                "Order cancelled successfully!"
        ));
    }

    // Test handling invalid customer input
    @Test
    void testInvalidInput() {

        OrderScreen screen = createScreen(
                "abc\n10\n0\nY\n"
        );

        screen.displayScreen();

        String result = output.toString();

        assertTrue(result.contains("Invalid input"));
        assertTrue(result.contains("Please enter a number between"));
    }
}