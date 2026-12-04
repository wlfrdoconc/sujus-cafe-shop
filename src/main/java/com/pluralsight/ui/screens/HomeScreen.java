package com.pluralsight.ui.screens;

import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;

import com.pluralsight.services.OrderManager;

// Need to refactor

public class HomeScreen implements Screen {

    // Instance variables
    private final InputHelper inputHelper;
    private final OrderManager orderManager;
    private final OrderScreen orderScreen;

    // Constructor
    public HomeScreen(InputHelper inputHelper, OrderManager orderManager, OrderScreen orderScreen) {
        this.inputHelper = inputHelper;
        this.orderManager = orderManager;
        this.orderScreen = orderScreen;
    }

    // Overrides Screen's displayScreen method
    @Override
    public void displayScreen() {

        while (true) {

            System.out.println("\n===== SUJU'S CAFE SHOP =====");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.println("============================");

            // Retrieve and validate customer input
            int choice = inputHelper.getIntInRange(
                    "Select an option: ", 0, 1
            );

            // Exit the application
            if (choice == 0) {
                System.out.println("Thank you for visiting Suju's!");
                return;
            }

            // Create a new customer order
            if (choice == 1) {
                orderManager.createOrder();
                System.out.println("New order created successfully!");

                // Navigate to the order screen
                orderScreen.displayScreen();
            }
        }
    }
}