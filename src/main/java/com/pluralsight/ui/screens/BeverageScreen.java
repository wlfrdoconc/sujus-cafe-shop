package com.pluralsight.ui.screens;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.*;
import com.pluralsight.models.Beverage;
import com.pluralsight.services.BeverageCustomizer;
import com.pluralsight.services.OrderManager;
import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;

import java.util.Arrays;
import java.util.function.ToDoubleFunction;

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
    }

    // Override Screen's displayScreen method
    @Override
    public void displayScreen() {

        System.out.println("\n========== NEW BEVERAGE ==========");
        System.out.println("1) Add Coffee");
        System.out.println("2) Add Tea");
        System.out.println("3) Add Frappe");
        System.out.println("4) Add Smoothie");
        System.out.println("5) Add Signature Beverage");
        System.out.println("0) Go Back");
        System.out.println("==================================");

        // Retrieve and validate customer input
        int choice = inputHelper.getIntInRange(
                "Select an option: ", 0, 5
        );

        // Return to OrderScreen
        if (choice == 0) {
            return;
        }

        // Store the customized beverage
        Beverage beverage;

        try {

            // Customize the selected beverage
            switch (choice) {

                case 1:
                    beverage = customizeCoffee();
                    break;

                case 2:
                    beverage = customizeTea();
                    break;

                case 3:
                    beverage = customizeFrappe();
                    break;

                case 4:
                    beverage = customizeSmoothie();
                    break;
                case 5:
                    beverage = customizeSignatureBeverage();
                    break;
                default:
                    return;
            }

            // Customize beverage add-ons
            customizeAddOns(beverage);

            // Display completed beverage
            System.out.println("\n========== BEVERAGE SUMMARY ==========");
            System.out.println(beverage.getDescription());
            System.out.printf("Total: $%.2f%n", beverage.getPrice());

            // Confirm and add beverage to the current order
            if (inputHelper.getYesNo("Add beverage to order?")) {

                orderManager.addItem(beverage);

                System.out.println("Beverage added successfully!");

            } else {

                System.out.println("Beverage order cancelled.");
            }

        } catch (IllegalArgumentException e) {

            // Handle unavailable beverage combinations
            System.out.println(e.getMessage());
            System.out.println("Please select another beverage.");
        }
    }

    // Method to customize a coffee beverage
    private Beverage customizeCoffee() {

        System.out.println("\n========== COFFEE ==========");

        // Select coffee type
        CoffeeType type = inputHelper.selectEnum(
                "Select coffee: ", CoffeeType.values()
        );

        // Select temperature
        Temperature temperature = selectTemperature();

        // Select an available size
        Size size = selectAvailableSize(
                selectedSize -> type.getPrice(selectedSize, temperature)
        );

        // Select milk type
        MilkType milk = selectMilk();

        // Select decaf option
        boolean decaf = inputHelper.getYesNo(
                "Would you like decaf?"
        );

        // Create customized coffee
        return beverageCustomizer.customizeCoffee(
                type, size, temperature, milk, decaf
        );
    }

    // Method to customize a tea beverage
    private Beverage customizeTea() {

        System.out.println("\n========== TEA ==========");

        // Select tea type
        TeaType type = inputHelper.selectEnum(
                "Select tea: ", TeaType.values()
        );

        // Select temperature
        Temperature temperature = selectTemperature();

        // Select an available size
        Size size = selectAvailableSize(
                selectedSize -> type.getPrice(selectedSize, temperature)
        );

        // Select milk type
        MilkType milk = selectMilk();

        // Select sweetness percentage
        int sweetness = inputHelper.getIntInRange(
                "Enter sweetness percentage (0-100): ", 0, 100
        );

        // Create customized tea
        return beverageCustomizer.customizeTea(
                type, size, temperature, milk, sweetness
        );
    }

    // Method to customize a frappe beverage
    private Beverage customizeFrappe() {

        System.out.println("\n========== FRAPPE ==========");

        // Select frappe type
        FrappeType type = inputHelper.selectEnum(
                "Select frappe: ", FrappeType.values()
        );

        // Select an available size
        Size size = selectAvailableSize(type::getPrice);

        // Select milk type
        MilkType milk = selectMilk();

        // Create customized frappe
        return beverageCustomizer.customizeFrappe(
                type, size, milk
        );
    }

    // Method to customize a smoothie beverage
    private Beverage customizeSmoothie() {

        System.out.println("\n========== SMOOTHIE ==========");

        // Select smoothie type
        SmoothieType type = inputHelper.selectEnum(
                "Select smoothie: ", SmoothieType.values()
        );

        // Select an available size
        Size size = selectAvailableSize(type::getPrice);

        // Select milk type
        MilkType milk = selectMilk();

        // Create customized smoothie
        return beverageCustomizer.customizeSmoothie(
                type, size, milk
        );
    }

    // Method to customize a signature beverage
    private Beverage customizeSignatureBeverage() {

        System.out.println("\n========== SIGNATURE BEVERAGES ==========");

        // Select signature beverage type
        SignatureBeverageType type = inputHelper.selectEnum(
                "Select signature beverage: ",
                SignatureBeverageType.values()
        );

        // Select temperature
        Temperature temperature = selectTemperature();

        // Select an available size
        Size size = selectAvailableSize(
                selectedSize -> beverageCustomizer
                        .createSignatureBeverage(type, selectedSize, temperature)
                        .getPrice()
        );

        // Create signature beverage using its default recipe
        return beverageCustomizer.createSignatureBeverage(
                type, size, temperature
        );
    }

    // Method to select beverage temperature
    private Temperature selectTemperature() {

        System.out.println("\nSelect Temperature:");

        Temperature[] temperatures = {
                Temperature.HOT,
                Temperature.ICED
        };

        return inputHelper.selectEnum(
                "Select temperature: ", temperatures
        );
    }

    // Method to select beverage milk
    private MilkType selectMilk() {

        System.out.println("\nSelect Milk:");

        return inputHelper.selectEnum(
                "Select milk: ", MilkType.values()
        );
    }

    // Method to select applicable beverage sizes
    private Size selectAvailableSize(
            ToDoubleFunction<Size> priceFunction) {

        // Filter available sizes using Streams
        Size[] availableSizes = Arrays.stream(Size.values())
                .filter(size -> isSizeAvailable(size, priceFunction))
                .toArray(Size[]::new);

        // Ensure an available size exists
        if (availableSizes.length == 0) {

            throw new IllegalArgumentException(
                    "No sizes available for this selection."
            );
        }

        System.out.println("\nSelect Size:");

        return inputHelper.selectEnum(
                "Select size: ", availableSizes
        );
    }

    // Method to validate beverage size availability
    private boolean isSizeAvailable(
            Size size, ToDoubleFunction<Size> priceFunction) {

        try {

            return priceFunction.applyAsDouble(size) >= 0;

        } catch (IllegalArgumentException e) {

            return false;
        }
    }

    // Method to customize beverage add-ons
    private void customizeAddOns(Beverage beverage) {

        while (inputHelper.getYesNo(
                "\nWould you like to add an add-on?")) {

            System.out.println("\n========== ADD-ONS ==========");

            // Select add-on type
            AddOnType type = inputHelper.selectEnum(
                    "Select add-on: ", AddOnType.values()
            );

            // Select add-on quantity
            int quantity = inputHelper.getIntInRange(
                    "Enter quantity: ", 1, 10
            );

            // Add customization to the beverage
            beverageCustomizer.addAddOn(
                    beverage, type, quantity
            );

            System.out.println("Add-on added successfully!");

            // Display updated beverage price
            System.out.printf(
                    "Current price: $%.2f%n",
                    beverage.getPrice()
            );
        }
    }
}
