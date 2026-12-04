package com.pluralsight.ui.screens;

import com.pluralsight.models.MenuItem;
import com.pluralsight.models.Order;
import com.pluralsight.services.OrderManager;
import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;

import java.util.List;

public class OrderScreen implements Screen {

    // Instance variables
    private final InputHelper inputHelper;
    private final OrderManager orderManager;
    private final Screen beverageScreen;
    private final Screen sandwichScreen;
    private final Screen sideScreen;
    private final Screen checkoutScreen;

    // Constructor
    public OrderScreen(InputHelper inputHelper,
                       OrderManager orderManager,
                       Screen beverageScreen,
                       Screen sandwichScreen,
                       Screen sideScreen,
                       Screen checkoutScreen) {

        this.inputHelper = inputHelper;
        this.orderManager = orderManager;
        this.beverageScreen = beverageScreen;
        this.sandwichScreen = sandwichScreen;
        this.sideScreen = sideScreen;
        this.checkoutScreen = checkoutScreen;
    }

    // Override Screen's displayScreen method
    @Override
    public void displayScreen() {

        while (true) {

            System.out.println("\n========== NEW ORDER ==========");
            System.out.println("1) Add Beverage");
            System.out.println("2) Add Sandwich");
            System.out.println("3) Add Side");
            System.out.println("4) View Current Order");
            System.out.println("5) Remove Item");
            System.out.println("6) Checkout");
            System.out.println("0) Cancel Order");
            System.out.println("===============================");

            // Retrieve and validate customer input
            int choice = inputHelper.getIntInRange(
                    "Select an option: ", 0, 6
            );

            // Navigate based on customer selection
            switch (choice) {

                case 1:
                    beverageScreen.displayScreen();
                    break;

                case 2:
                    sandwichScreen.displayScreen();
                    break;

                case 3:
                    sideScreen.displayScreen();
                    break;

                case 4:
                    viewCurrentOrder();
                    break;

                case 5:
                    removeOrderItem();
                    break;

                case 6:
                    // Navigate to checkout
                    checkoutScreen.displayScreen();

                    // Return to HomeScreen after checkout or cancellation
                    if (!orderManager.hasActiveOrder()) {
                        return;
                    }

                    break;

                case 0:
                    if (cancelOrder()) {
                        return;
                    }
                    break;
            }
        }
    }

    // Method to display the current order
    private void viewCurrentOrder() {

        // Verify an active order exists
        if (!orderManager.hasActiveOrder()) {
            System.out.println("No active order.");
            return;
        }

        Order order = orderManager.getCurrentOrder();
        List<MenuItem> items = order.getItems();

        System.out.println("\n========== CURRENT ORDER ==========");

        // Check whether the order is empty
        if (items.isEmpty()) {
            System.out.println("Your order is empty.");
            return;
        }

        // Display each item and its price
        for (int i = 0; i < items.size(); i++) {

            MenuItem item = items.get(i);

            System.out.printf(
                    "%d) %s - $%.2f%n",
                    i + 1,
                    item.getDescription(),
                    item.getPrice()
            );
        }

        // Display order pricing
        System.out.println("-----------------------------------");
        System.out.printf("Subtotal: $%.2f%n", order.getSubtotal());
        System.out.printf("Tax: $%.2f%n", order.getTax());
        System.out.printf("Total: $%.2f%n", order.getTotal());
        System.out.println("===================================");
    }

    // Method to remove an item from the current order
    private void removeOrderItem() {

        // Verify an active order exists
        if (!orderManager.hasActiveOrder()) {
            System.out.println("No active order.");
            return;
        }

        Order order = orderManager.getCurrentOrder();
        List<MenuItem> items = order.getItems();

        // Prevent removal from an empty order
        if (items.isEmpty()) {
            System.out.println("Your order is empty.");
            return;
        }

        // Display available items
        viewCurrentOrder();

        System.out.println("0) Go Back");

        // Retrieve and validate customer selection
        int choice = inputHelper.getIntInRange(
                "Select an item to remove: ", 0, items.size()
        );

        if (choice == 0) {
            return;
        }

        MenuItem selectedItem = items.get(choice - 1);

        // Confirm item removal
        if (inputHelper.getYesNo("Remove selected item?")) {

            orderManager.removeItem(selectedItem);

            System.out.println("Item removed successfully!");
        }
    }

    // Method to cancel the current order
    private boolean cancelOrder() {

        // Confirm order cancellation
        if (inputHelper.getYesNo("Are you sure you want to cancel?")) {

            orderManager.cancelOrder();

            System.out.println("Order cancelled successfully!");

            return true;
        }

        return false;
    }
}