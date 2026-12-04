package com.pluralsight.ui.screens;

import com.pluralsight.services.OrderManager;
import com.pluralsight.ui.DisplayHelper;
import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;

public class OrderScreen implements Screen {

    // Instance variables
    private final InputHelper inputHelper;
    private final OrderManager orderManager;
    private final BeverageScreen beverageScreen;
    private final SandwichScreen sandwichScreen;
    private final SideScreen sideScreen;
    private final CheckoutScreen checkoutScreen;

    // Constructor
    public OrderScreen(InputHelper inputHelper,
                       OrderManager orderManager,
                       BeverageScreen beverageScreen,
                       SandwichScreen sandwichScreen,
                       SideScreen sideScreen,
                       CheckoutScreen checkoutScreen) {

        this.inputHelper = inputHelper;
        this.orderManager = orderManager;
        this.beverageScreen = beverageScreen;
        this.sandwichScreen = sandwichScreen;
        this.sideScreen = sideScreen;
        this.checkoutScreen = checkoutScreen;
    }

    @Override
    public void displayScreen() {

        boolean running = true;

        while (running && orderManager.getCurrentOrder() != null) {

            DisplayHelper.displayHeader("Current Order");

            System.out.println("\nWhat would you like to do?\n");

            DisplayHelper.displayMenuOption(1, "☕ Add Beverage");
            DisplayHelper.displayMenuOption(2, "🥪 Add Sandwich");
            DisplayHelper.displayMenuOption(3, "🍪 Add Side");
            DisplayHelper.displayMenuOption(4, "📋 View Current Order");
            DisplayHelper.displayMenuOption(5, "Remove Item");
            DisplayHelper.displayMenuOption(6, "🧾 Checkout");

            System.out.println();

            DisplayHelper.displayMenuOption(0, "Cancel Order");

            displayCurrentTotal();

            int choice = inputHelper.getIntInRange(
                    "> Enter choice (0-6): ", 0, 6
            );

            switch (choice) {

                case 1:
                    DisplayHelper.displayLoading(
                            "☕ Loading beverage menu..."
                    );
                    beverageScreen.displayScreen();
                    break;

                case 2:
                    DisplayHelper.displayLoading(
                            "🥪 Loading sandwich menu..."
                    );
                    sandwichScreen.displayScreen();
                    break;

                case 3:
                    DisplayHelper.displayLoading(
                            "🍪 Loading side menu..."
                    );
                    sideScreen.displayScreen();
                    break;

                case 4:
                    DisplayHelper.displayLoading(
                            "📋 Loading order summary..."
                    );
                    viewCurrentOrder();
                    break;

                case 5:
                    removeItem();
                    break;

                case 6:
                    if (orderManager.getCurrentOrder()
                            .getItems().isEmpty()) {

                        DisplayHelper.displayError(
                                "Your order is empty."
                        );

                    } else {

                        DisplayHelper.displayLoading(
                                "🧾 Loading checkout..."
                        );

                        checkoutScreen.displayScreen();

                        if (orderManager.getCurrentOrder() == null) {
                            running = false;
                        }
                    }
                    break;

                case 0:
                    DisplayHelper.displayLoading(
                            "Cancelling order..."
                    );

                    orderManager.cancelOrder();

                    DisplayHelper.displaySuccess(
                            "Order cancelled."
                    );

                    running = false;
                    break;
            }
        }
    }

    // Display running subtotal
    private void displayCurrentTotal() {

        var items = orderManager.getCurrentOrder().getItems();

        double subtotal = items.stream()
                .mapToDouble(item -> item.getPrice())
                .sum();

        DisplayHelper.displayOrderTotal(
                items.size(), subtotal
        );
    }

    // Display current order
    private void viewCurrentOrder() {

        DisplayHelper.displayHeader("Order Summary");

        var items = orderManager.getCurrentOrder().getItems();

        if (items.isEmpty()) {

            System.out.println("\nYour order is empty.");

        } else {

            for (int i = 0; i < items.size(); i++) {

                var item = items.get(i);

                System.out.printf(
                        "%n(%d) %s%n",
                        i + 1,
                        item.getDescription()
                );

                System.out.printf(
                        "    Price: $%.2f%n",
                        item.getPrice()
                );
            }
        }

        displayCurrentTotal();
    }

    // Remove item from current order
    private void removeItem() {

        DisplayHelper.displayHeader("Remove Item");

        var items = orderManager.getCurrentOrder().getItems();

        if (items.isEmpty()) {

            DisplayHelper.displayError(
                    "Your order is empty."
            );

            return;
        }

        for (int i = 0; i < items.size(); i++) {

            var item = items.get(i);

            DisplayHelper.displayMenuOption(
                    i + 1,
                    item.getDescription(),
                    item.getPrice()
            );
        }

        System.out.println();

        DisplayHelper.displayMenuOption(
                0, "Return to Order"
        );

        DisplayHelper.displayDivider();

        int choice = inputHelper.getIntInRange(
                "> Select item to remove: ",
                0,
                items.size()
        );

        if (choice == 0) {
            return;
        }

        var item = items.get(choice - 1);

        orderManager.removeItem(item);

        DisplayHelper.displaySuccess(
                "Item removed from your order!"
        );

        displayCurrentTotal();
    }
}