package com.pluralsight.ui.screens;

import com.pluralsight.services.BeverageCustomizer;
import com.pluralsight.services.OrderManager;
import com.pluralsight.ui.DisplayHelper;
import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;

public class BeverageScreen implements Screen {

    // Instance variables
    private final InputHelper inputHelper;
    private final BeverageCustomizer beverageCustomizer;
    private final OrderManager orderManager;

    // Constructor
    public BeverageScreen(InputHelper inputHelper,
                          BeverageCustomizer beverageCustomizer,
                          OrderManager orderManager) {

        this.inputHelper = inputHelper;
        this.beverageCustomizer = beverageCustomizer;
        this.orderManager = orderManager;

        this.beverageCustomizer.setInputHelper(inputHelper);
    }

    @Override
    public void displayScreen() {

        boolean running = true;

        while (running) {

            DisplayHelper.displayIcedBeverageArt();
            DisplayHelper.displayHeader("Add Beverage");

            System.out.println("\nWhat would you like to drink?\n");

            DisplayHelper.displayMenuOption(1, "☕ Coffee");
            DisplayHelper.displayMenuOption(2, "🍵 Tea");
            DisplayHelper.displayMenuOption(3, "🥤 Frappe");
            DisplayHelper.displayMenuOption(4, "🍓 Smoothie");
            DisplayHelper.displayMenuOption(5, "⭐ Signature Beverages");

            System.out.println();

            DisplayHelper.displayMenuOption(0, "Return to Order");

            displayCurrentTotal();

            int choice = inputHelper.getIntInRange(
                    "> Enter choice (0-5): ", 0, 5
            );

            try {

                switch (choice) {

                    case 1:
                        DisplayHelper.displayLoading(
                                "☕ Loading coffee menu..."
                        );
                        addCoffee();
                        break;

                    case 2:
                        DisplayHelper.displayLoading(
                                "🍵 Loading tea menu..."
                        );
                        addTea();
                        break;

                    case 3:
                        DisplayHelper.displayLoading(
                                "🥤 Loading frappe menu..."
                        );
                        addFrappe();
                        break;

                    case 4:
                        DisplayHelper.displayLoading(
                                "🍓 Loading smoothie menu..."
                        );
                        addSmoothie();
                        break;

                    case 5:
                        DisplayHelper.displayLoading(
                                "⭐ Loading signature beverages..."
                        );
                        addSignatureBeverage();
                        break;

                    case 0:
                        DisplayHelper.displayLoading(
                                "Returning to order..."
                        );
                        running = false;
                        break;
                }

            } catch (IllegalArgumentException e) {

                DisplayHelper.displayError(e.getMessage());
            }
        }
    }

    // Customize and add coffee
    private void addCoffee() {

        DisplayHelper.displayHeader("Customize Coffee");

        var coffee = beverageCustomizer.customizeCoffee();

        if (coffee != null) {

            orderManager.addItem(coffee);

            DisplayHelper.displaySuccess(
                    "Coffee added to your order!"
            );

            displayCurrentTotal();
        }
    }

    // Customize and add tea
    private void addTea() {

        DisplayHelper.displayHeader("Customize Tea");

        var tea = beverageCustomizer.customizeTea();

        if (tea != null) {

            orderManager.addItem(tea);

            DisplayHelper.displaySuccess(
                    "Tea added to your order!"
            );

            displayCurrentTotal();
        }
    }

    // Customize and add frappe
    private void addFrappe() {

        DisplayHelper.displayHeader("Customize Frappe");

        var frappe = beverageCustomizer.customizeFrappe();

        if (frappe != null) {

            orderManager.addItem(frappe);

            DisplayHelper.displaySuccess(
                    "Frappe added to your order!"
            );

            displayCurrentTotal();
        }
    }

    // Customize and add smoothie
    private void addSmoothie() {

        DisplayHelper.displayHeader("Customize Smoothie");

        var smoothie = beverageCustomizer.customizeSmoothie();

        if (smoothie != null) {

            orderManager.addItem(smoothie);

            DisplayHelper.displaySuccess(
                    "Smoothie added to your order!"
            );

            displayCurrentTotal();
        }
    }

    // Customize and add signature beverage
    private void addSignatureBeverage() {

        var beverage =
                beverageCustomizer.customizeSignatureBeverage();

        if (beverage != null) {

            orderManager.addItem(beverage);

            DisplayHelper.displaySuccess(
                    "Signature beverage added to your order!"
            );

            displayCurrentTotal();
        }
    }

    // Display running order subtotal
    private void displayCurrentTotal() {

        var items = orderManager.getCurrentOrder().getItems();

        double subtotal = items.stream()
                .mapToDouble(item -> item.getPrice())
                .sum();

        DisplayHelper.displayOrderTotal(
                items.size(), subtotal
        );
    }
}