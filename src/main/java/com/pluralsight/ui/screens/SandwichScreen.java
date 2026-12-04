package com.pluralsight.ui.screens;

import com.pluralsight.services.SandwichCustomizer;
import com.pluralsight.services.OrderManager;
import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.sandwiches.*;
import com.pluralsight.models.Sandwich;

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

        // Select sandwich size
        System.out.println("\nSelect Sandwich Size:");
        Size size = inputHelper.selectEnum("Select size: ", Size.values());

        // Select bread type
        System.out.println("\nSelect Bread Type:");
        BreadType bread = inputHelper.selectEnum("Select bread: ", BreadType.values());

        // Select toasted option
        boolean toasted = inputHelper.getYesNo("\nWould you like your sandwich toasted?");

        // Select included side
        System.out.println("\nSelect Included Side:");
        IncludedSideType includedSide = inputHelper.selectEnum("Select side: ", IncludedSideType.values());

        // Create the customized sandwich
        Sandwich sandwich = sandwichCustomizer.customizeSandwich(size, bread, toasted, includedSide);
    }
}
