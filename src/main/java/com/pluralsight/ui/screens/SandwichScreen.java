package com.pluralsight.ui.screens;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.sandwiches.*;
import com.pluralsight.models.Sandwich;
import com.pluralsight.services.OrderManager;
import com.pluralsight.services.SandwichCustomizer;
import com.pluralsight.ui.DisplayHelper;
import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;

public class SandwichScreen implements Screen {

    // Instance variables
    private final InputHelper inputHelper;
    private final SandwichCustomizer sandwichCustomizer;
    private final OrderManager orderManager;

    // Constructor
    public SandwichScreen(InputHelper inputHelper,
                          SandwichCustomizer sandwichCustomizer,
                          OrderManager orderManager) {

        this.inputHelper = inputHelper;
        this.sandwichCustomizer = sandwichCustomizer;
        this.orderManager = orderManager;
    }

    @Override
    public void displayScreen() {

        boolean running = true;

        while (running) {

            DisplayHelper.displaySandwichArt();
            DisplayHelper.displayHeader("Add Sandwich");

            System.out.println("\nWhat would you like to order?\n");

            DisplayHelper.displayMenuOption(
                    1, "⭐ Signature Sandwiches");

            DisplayHelper.displayMenuOption(
                    2, "🥪 Custom Sandwich");

            System.out.println();

            DisplayHelper.displayMenuOption(
                    0, "Return to Order");

            displayCurrentTotal();

            int choice = inputHelper.getIntInRange(
                    "> Enter choice (0-2): ", 0, 2);

            try {

                switch (choice) {

                    case 1:
                        DisplayHelper.displayLoading(
                                "Loading signature sandwiches...");
                        addSignatureSandwich();
                        break;

                    case 2:
                        DisplayHelper.displayLoading(
                                "Loading sandwich customization...");
                        addCustomSandwich();
                        break;

                    case 0:
                        running = false;
                        break;
                }

            } catch (IllegalArgumentException e) {

                DisplayHelper.displayError(e.getMessage());
            }
        }
    }

    // Create a custom sandwich
    private void addCustomSandwich() {

        Size size = selectEnum(
                "Choose Size", Size.values());

        BreadType bread = selectEnum(
                "Choose Bread", BreadType.values());

        boolean toasted = selectToasted();

        IncludedSideType includedSide = selectEnum(
                "Choose Included Side",
                IncludedSideType.values());

        Sandwich sandwich = sandwichCustomizer.customizeSandwich(
                size, bread, toasted, includedSide);

        customizeToppings(sandwich);

        finishSandwich(sandwich);
    }

    // Create a signature sandwich
    private void addSignatureSandwich() {

        DisplayHelper.displayBoxedHeader(
                "Signature Sandwiches");

        SignatureSandwichType[] types =
                SignatureSandwichType.values();

        for (int i = 0; i < types.length; i++) {

            DisplayHelper.displayBoxedOption(
                    i + 1, types[i].getName());
        }

        DisplayHelper.displayBoxedOption(
                0, "Return to Sandwich Menu");

        DisplayHelper.displayBoxedDivider();

        int choice = inputHelper.getIntInRange(
                "> Enter choice: ", 0, types.length);

        if (choice == 0) {
            return;
        }

        SignatureSandwichType type = types[choice - 1];

        Size size = selectEnum(
                "Choose Size", Size.values());

        BreadType bread = selectEnum(
                "Choose Bread", BreadType.values());

        boolean toasted = selectToasted();

        IncludedSideType includedSide = selectEnum(
                "Choose Included Side",
                IncludedSideType.values());

        Sandwich sandwich = sandwichCustomizer.createSignatureSandwich(
                type, size, bread, toasted, includedSide);

        DisplayHelper.displayHeader("Signature Sandwich");

        System.out.println(sandwich.getDescription());

        System.out.printf(
                "Current sandwich price: $%.2f%n",
                sandwich.getPrice());

        DisplayHelper.displayDivider();

        DisplayHelper.displayMenuOption(
                1, "Add More Toppings");

        DisplayHelper.displayMenuOption(
                0, "Continue");

        int customize = inputHelper.getIntInRange(
                "> Enter choice: ", 0, 1);

        if (customize == 1) {
            customizeToppings(sandwich);
        }

        finishSandwich(sandwich);
    }

    // Select whether the sandwich is toasted
    private boolean selectToasted() {

        DisplayHelper.displayBoxedHeader(
                "Toast Your Sandwich?");

        DisplayHelper.displayBoxedOption(1, "Yes");
        DisplayHelper.displayBoxedOption(2, "No");

        DisplayHelper.displayBoxedDivider();

        return inputHelper.getIntInRange(
                "> Enter choice: ", 1, 2) == 1;
    }

    // Customize sandwich toppings
    private void customizeToppings(Sandwich sandwich) {

        boolean running = true;

        ToppingType[] toppings = ToppingType.values();

        while (running) {

            DisplayHelper.displayWideHeader(
                    "Customize Toppings");

            DisplayHelper.displayTwoColumns(
                    "REGULAR TOPPINGS / CONDIMENTS",
                    "PREMIUM TOPPINGS");

            DisplayHelper.displayWideDivider();

            var regular = java.util.stream.IntStream
                    .range(0, toppings.length)
                    .filter(i -> !toppings[i].name()
                            .startsWith("EXTRA_"))
                    .boxed()
                    .toList();

            var premium = java.util.stream.IntStream
                    .range(0, toppings.length)
                    .filter(i -> toppings[i].name()
                            .startsWith("EXTRA_"))
                    .boxed()
                    .toList();

            int rows = Math.max(
                    regular.size(), premium.size());

            for (int i = 0; i < rows; i++) {

                String left = "";
                String right = "";

                if (i < regular.size()) {

                    int index = regular.get(i);

                    left = String.format(
                            "(%d) %s",
                            index + 1,
                            formatName(toppings[index]));
                }

                if (i < premium.size()) {

                    int index = premium.get(i);

                    right = String.format(
                            "(%d) %s",
                            index + 1,
                            formatName(toppings[index]));
                }

                DisplayHelper.displayTwoColumns(
                        left, right);
            }

            DisplayHelper.displayWideDivider();

            DisplayHelper.displayMenuOption(
                    0, "Finish Customization");

            DisplayHelper.displayWideDivider();

            System.out.printf(
                    "Current sandwich price: $%.2f%n",
                    sandwich.getPrice());

            int choice = inputHelper.getIntInRange(
                    "> Select topping: ", 0, toppings.length);

            if (choice == 0) {

                running = false;

            } else {

                int quantity = inputHelper.getIntInRange(
                        "> Enter quantity: ", 1, 10);

                sandwichCustomizer.addTopping(
                        sandwich,
                        toppings[choice - 1],
                        quantity);

                DisplayHelper.displaySuccess(
                        "Topping added!");

                System.out.printf(
                        "Updated sandwich price: $%.2f%n",
                        sandwich.getPrice());
            }
        }
    }

    // Confirm and add sandwich to order
    private void finishSandwich(Sandwich sandwich) {

        DisplayHelper.displayHeader("Sandwich Summary");

        System.out.println(sandwich.getDescription());

        DisplayHelper.displayDivider();

        System.out.printf(
                "Sandwich price: $%.2f%n",
                sandwich.getPrice());

        DisplayHelper.displayDivider();

        DisplayHelper.displayMenuOption(
                1, "✅ Confirm Sandwich");

        DisplayHelper.displayMenuOption(
                0, "❌ Cancel Sandwich");

        int choice = inputHelper.getIntInRange(
                "> Enter choice: ", 0, 1);

        if (choice == 1) {

            DisplayHelper.displayLoading(
                    "🥪 Adding sandwich to order...");

            orderManager.addItem(sandwich);

            DisplayHelper.displaySuccess(
                    "Sandwich added to your order!");

            displayCurrentTotal();

        } else {

            System.out.println(
                    "\nSandwich customization cancelled.");
        }
    }

    // Generic method to select an enum option
    private <T extends Enum<T>> T selectEnum(
            String title, T[] values) {

        DisplayHelper.displayBoxedHeader(title);

        for (int i = 0; i < values.length; i++) {

            DisplayHelper.displayBoxedOption(
                    i + 1, formatName(values[i]));
        }

        DisplayHelper.displayBoxedDivider();

        int choice = inputHelper.getIntInRange(
                "> Enter choice: ", 1, values.length);

        return values[choice - 1];
    }

    // Format enum names
    private String formatName(Enum<?> value) {

        return value.name().replace("_", " ");
    }

    // Display running order subtotal
    private void displayCurrentTotal() {

        var items = orderManager.getCurrentOrder().getItems();

        double subtotal = items.stream()
                .mapToDouble(item -> item.getPrice())
                .sum();

        DisplayHelper.displayOrderTotal(
                items.size(), subtotal);
    }
}
