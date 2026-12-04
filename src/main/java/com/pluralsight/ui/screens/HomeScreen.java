package com.pluralsight.ui.screens;

import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;

import com.pluralsight.ui.Screen;

// Need to refactor

public class HomeScreen implements Screen {

    // Instance variables
    private final InputHelper inputHelper;

    // Constructor
    public HomeScreen(InputHelper inputHelper) {
        this.inputHelper = inputHelper;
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
        }
    }
}