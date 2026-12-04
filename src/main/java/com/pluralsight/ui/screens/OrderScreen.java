package com.pluralsight.ui.screens;

import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;


// Need to refactor

public class OrderScreen implements Screen {

    // Instance variables
    private final InputHelper inputHelper;

    // Constructor
    public OrderScreen(InputHelper inputHelper) {
        this.inputHelper = inputHelper;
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

            switch (choice) {
                case 0:
                    return;
                default:
                    System.out.println("Option not implemented yet.");
            }
        }

    }
}