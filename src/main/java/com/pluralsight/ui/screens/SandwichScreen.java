package com.pluralsight.ui.screens;

import com.pluralsight.services.SandwichCustomizer;
import com.pluralsight.services.OrderManager;
import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;

import com.pluralsight.ui.Screen;

// Need to refactor

public class SandwichScreen implements Screen {

    // Instance variables
    private final InputHelper inputHelper;
    private final SandwichCustomizer sandwichCustomizer;
    private final OrderManager orderManager;

    // Constructor
    public SandwichScreen(InputHelper inputHelper, SandwichCustomizer sandwichCustomizer,
                          OrderManager orderManager) {
        this.inputHelper = inputHelper;
        this.sandwichCustomizer = sandwichCustomizer;
        this.orderManager = orderManager;
    }

    // Override Screen's displayScreen method
    @Override
    public void displayScreen() {

        System.out.println("\n========== NEW SANDWICH ==========");
        System.out.println("1) Customize Sandwich");
        System.out.println("0) Go Back");

        int choice = inputHelper.getIntInRange(
                "Select an option: ", 0, 1
        );

        if (choice == 0) {
            return;
        }
    }
}
