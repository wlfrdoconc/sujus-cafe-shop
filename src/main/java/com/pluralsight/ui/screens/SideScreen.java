package com.pluralsight.ui.screens;

import com.pluralsight.enumerations.sandwiches.SideType;
import com.pluralsight.models.Side;
import com.pluralsight.services.OrderManager;
import com.pluralsight.ui.DisplayHelper;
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

    @Override
    public void displayScreen() {

        boolean running = true;

        while (running) {

            DisplayHelper.displayCookieArt();
            DisplayHelper.displayHeader("Add Side");

            System.out.println("\nChoose your side...\n");

            SideType[] sides = SideType.values();

            for (int i = 0; i < sides.length; i++) {

                Side side = new Side(sides[i]);

                DisplayHelper.displayMenuOption(
                        i + 1,
                        sides[i].name().replace("_", " "),
                        side.getPrice()
                );
            }

            System.out.println();

            DisplayHelper.displayMenuOption(
                    0, "Return to Order"
            );

            displayCurrentTotal();

            int choice = inputHelper.getIntInRange(
                    "> Enter choice: ", 0, sides.length
            );

            if (choice == 0) {

                DisplayHelper.displayLoading(
                        "Returning to order..."
                );

                running = false;

            } else {

                Side side = new Side(sides[choice - 1]);

                DisplayHelper.displayLoading(
                        "🍪 Adding side to order..."
                );

                orderManager.addItem(side);

                DisplayHelper.displaySuccess(
                        "Side added to your order!"
                );

                System.out.printf(
                        "Item price: $%.2f%n",
                        side.getPrice()
                );

                displayCurrentTotal();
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
}
