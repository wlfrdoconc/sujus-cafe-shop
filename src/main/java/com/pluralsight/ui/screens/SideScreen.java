package com.pluralsight.ui.screens;

import com.pluralsight.enumerations.sandwiches.SideType;
import com.pluralsight.models.Side;
import com.pluralsight.services.OrderManager;
import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;

public class SideScreen implements Screen {

    // Instance variables
    private final InputHelper inputHelper;
    private final OrderManager orderManager;

    // Constructor
    public SideScreen(InputHelper inputHelper,
                      OrderManager orderManager) {

        this.inputHelper = inputHelper;
        this.orderManager = orderManager;
    }

    // Override Screen's displayScreen method
    @Override
    public void displayScreen() {

        System.out.println("\n========== SIDES ==========");

        SideType[] sides = SideType.values();

        // Display available sides and individual prices
        for (int i = 0; i < sides.length; i++) {

            System.out.printf(
                    "%d) %s - $%.2f%n",
                    i + 1,
                    sides[i].getName(),
                    sides[i].getPrice()
            );
        }

        System.out.println("0) Go Back");
        System.out.println("===========================");

        // Retrieve and validate customer selection
        int choice = inputHelper.getIntInRange(
                "Select a side: ", 0, sides.length
        );

        // Return to OrderScreen
        if (choice == 0) {
            return;
        }

        // Create the selected side
        SideType type = sides[choice - 1];
        Side side = new Side(type);

        // Display selected side and price
        System.out.println(side.getDescription());
        System.out.printf("Total: $%.2f%n", side.getPrice());

        // Confirm and add side to the current order
        if (inputHelper.getYesNo("Add side to order?")) {

            orderManager.addItem(side);

            System.out.println("Side added successfully!");

        } else {

            System.out.println("Side order cancelled.");
        }
    }
}
