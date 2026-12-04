package com.pluralsight.services;

import com.pluralsight.models.*;
import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.*;
import com.pluralsight.ui.DisplayHelper;
import com.pluralsight.ui.InputHelper;

public class BeverageCustomizer {

    // Instance variable
    private InputHelper inputHelper;

    // Default constructor
    public BeverageCustomizer() {
    }

    // Constructor for interactive customization
    public BeverageCustomizer(InputHelper inputHelper) {
        this.inputHelper = inputHelper;
    }

    // Set input helper
    public void setInputHelper(InputHelper inputHelper) {
        this.inputHelper = inputHelper;
    }

    // ==================== INTERACTIVE CUSTOMIZATION ====================

    // Method to customize coffee
    public Coffee customizeCoffee() {

        CoffeeType type = selectEnum(
                "Choose Coffee", CoffeeType.values());

        Size size = selectEnum(
                "Choose Size", Size.values());

        Temperature temperature = selectTemperature();

        MilkType milk = selectEnum(
                "Choose Milk", MilkType.values());

        DisplayHelper.displayBoxedHeader("Decaffeinated?");

        DisplayHelper.displayBoxedOption(1, "Yes");
        DisplayHelper.displayBoxedOption(2, "No");

        DisplayHelper.displayBoxedDivider();

        boolean decaf = inputHelper.getIntInRange(
                "> Enter choice: ", 1, 2) == 1;

        Coffee coffee = customizeCoffee(
                type, size, temperature, milk, decaf);

        customizeAddOns(coffee);

        return coffee;
    }

    // Method to customize tea
    public Tea customizeTea() {

        TeaType type = selectEnum(
                "Choose Tea", TeaType.values());

        Size size = selectEnum(
                "Choose Size", Size.values());

        Temperature temperature = selectTemperature();

        MilkType milk = selectEnum(
                "Choose Milk", MilkType.values());

        DisplayHelper.displayBoxedHeader("Choose Sweetness");

        DisplayHelper.displayBoxedOption(1, "0%");
        DisplayHelper.displayBoxedOption(2, "25%");
        DisplayHelper.displayBoxedOption(3, "50%");
        DisplayHelper.displayBoxedOption(4, "75%");
        DisplayHelper.displayBoxedOption(5, "100%");

        DisplayHelper.displayBoxedDivider();

        int choice = inputHelper.getIntInRange(
                "> Enter choice: ", 1, 5);

        int sweetness = (choice - 1) * 25;

        Tea tea = customizeTea(
                type, size, temperature, milk, sweetness);

        customizeAddOns(tea);

        return tea;
    }

    // Method to customize frappe
    public Frappe customizeFrappe() {

        FrappeType type = selectEnum(
                "Choose Frappe", FrappeType.values());

        Size size = selectEnum(
                "Choose Size", Size.values());

        MilkType milk = selectEnum(
                "Choose Milk", MilkType.values());

        Frappe frappe = customizeFrappe(
                type, size, milk);

        customizeAddOns(frappe);

        return frappe;
    }

    // Method to customize smoothie
    public Smoothie customizeSmoothie() {

        SmoothieType type = selectEnum(
                "Choose Smoothie", SmoothieType.values());

        Size size = selectEnum(
                "Choose Size", Size.values());

        MilkType milk = selectEnum(
                "Choose Milk", MilkType.values());

        Smoothie smoothie = customizeSmoothie(
                type, size, milk);

        customizeAddOns(smoothie);

        return smoothie;
    }

    // Method to customize a signature beverage
    public Beverage customizeSignatureBeverage() {

        validateInputHelper();

        DisplayHelper.displayBoxedHeader(
                "Signature Beverages");

        SignatureBeverageType[] types =
                SignatureBeverageType.values();

        for (int i = 0; i < types.length; i++) {

            DisplayHelper.displayBoxedOption(
                    i + 1, formatName(types[i]));
        }

        DisplayHelper.displayBoxedOption(
                0, "Return to Beverage Menu");

        DisplayHelper.displayBoxedDivider();

        int choice = inputHelper.getIntInRange(
                "> Enter choice: ", 0, types.length);

        if (choice == 0) {
            return null;
        }

        SignatureBeverageType type = types[choice - 1];

        Size size = selectEnum(
                "Choose Size", Size.values());

        Temperature temperature = selectTemperature();

        Beverage beverage = createSignatureBeverage(
                type, size, temperature);

        DisplayHelper.displayHeader(
                "Signature Beverage");

        System.out.println(beverage.getDescription());

        System.out.printf(
                "Current beverage price: $%.2f%n",
                beverage.getPrice());

        DisplayHelper.displayDivider();

        DisplayHelper.displayMenuOption(
                1, "Customize Add-Ons");

        DisplayHelper.displayMenuOption(
                0, "Continue");

        int customize = inputHelper.getIntInRange(
                "> Enter choice: ", 0, 1);

        if (customize == 1) {
            customizeAddOns(beverage);
        }

        DisplayHelper.displayHeader(
                "Beverage Summary");

        System.out.println(beverage.getDescription());

        System.out.printf(
                "Beverage price: $%.2f%n",
                beverage.getPrice());

        DisplayHelper.displayDivider();

        DisplayHelper.displayMenuOption(
                1, "✅ Confirm Beverage");

        DisplayHelper.displayMenuOption(
                0, "❌ Cancel Beverage");

        int confirm = inputHelper.getIntInRange(
                "> Enter choice: ", 0, 1);

        if (confirm == 0) {
            return null;
        }

        return beverage;
    }

    // ==================== BEVERAGE CREATION ====================

    // Method to create a customized coffee
    public Coffee customizeCoffee(
            CoffeeType type,
            Size size,
            Temperature temperature,
            MilkType milk,
            boolean decaf) {

        return new Coffee(
                type, size, temperature, milk, decaf);
    }

    // Method to create a customized tea
    public Tea customizeTea(
            TeaType type,
            Size size,
            Temperature temperature,
            MilkType milk,
            int sweetness) {

        return new Tea(
                type, size, temperature, milk, sweetness);
    }

    // Method to create a customized frappe
    public Frappe customizeFrappe(
            FrappeType type,
            Size size,
            MilkType milk) {

        return new Frappe(type, size, milk);
    }

    // Method to create a customized smoothie
    public Smoothie customizeSmoothie(
            SmoothieType type,
            Size size,
            MilkType milk) {

        return new Smoothie(type, size, milk);
    }

    // ==================== SIGNATURE BEVERAGES ====================

    // Method to create a predefined signature beverage
    public Beverage createSignatureBeverage(
            SignatureBeverageType type,
            Size size,
            Temperature temperature) {

        Beverage beverage;

        switch (type) {

            case VANILLA_LATTE -> {

                beverage = customizeCoffee(
                        CoffeeType.CAFFE_LATTE,
                        size,
                        temperature,
                        MilkType.WHOLE,
                        false);

                addAddOn(
                        beverage,
                        AddOnType.VANILLA_SYRUP,
                        1);
            }

            case CARAMEL_MOCHA -> {

                beverage = customizeCoffee(
                        CoffeeType.MOCHA,
                        size,
                        temperature,
                        MilkType.WHOLE,
                        false);

                addAddOn(
                        beverage,
                        AddOnType.CARAMEL_SYRUP,
                        1);
            }

            case DIRTY_CHAI -> {

                beverage = customizeTea(
                        TeaType.CHAI_LATTE,
                        size,
                        temperature,
                        MilkType.WHOLE,
                        100);

                addAddOn(
                        beverage,
                        AddOnType.ESPRESSO_SHOT,
                        1);
            }

            case OAT_MILK_MATCHA -> {

                beverage = customizeTea(
                        TeaType.MATCHA_LATTE,
                        size,
                        temperature,
                        MilkType.OAT,
                        100);
            }

            default -> throw new IllegalArgumentException(
                    "Invalid signature beverage type");
        }

        return beverage;
    }

    // ==================== ADD-ON MANAGEMENT ====================

    // Method to customize beverage add-ons
    private void customizeAddOns(Beverage beverage) {

        boolean running = true;

        while (running) {

            DisplayHelper.displayBoxedHeader(
                    "Choose Add-Ons");

            AddOnType[] addOns = AddOnType.values();

            for (int i = 0; i < addOns.length; i++) {

                DisplayHelper.displayBoxedOption(
                        i + 1,
                        formatName(addOns[i]));
            }

            DisplayHelper.displayBoxedOption(
                    0, "Finish Customization");

            DisplayHelper.displayBoxedDivider();

            System.out.printf(
                    "Current beverage price: $%.2f%n",
                    beverage.getPrice());

            int choice = inputHelper.getIntInRange(
                    "> Enter choice: ", 0, addOns.length);

            if (choice == 0) {

                running = false;

            } else {

                int quantity = inputHelper.getIntInRange(
                        "> Enter quantity: ", 1, 10);

                addAddOn(
                        beverage,
                        addOns[choice - 1],
                        quantity);

                DisplayHelper.displaySuccess(
                        "Add-on added!");
            }
        }
    }

    // Method to add a beverage add-on
    public void addAddOn(
            Beverage beverage,
            AddOnType type,
            int quantity) {

        validateBeverage(beverage);

        AddOn addOn = new AddOn(type, quantity);

        beverage.addAddOn(addOn);
    }

    // Method to remove a beverage add-on
    public void removeAddOn(
            Beverage beverage,
            AddOn addOn) {

        validateBeverage(beverage);

        beverage.removeAddOn(addOn);
    }

    // ==================== HELPER METHODS ====================

    // Select an applicable temperature
    private Temperature selectTemperature() {

        return selectEnum(
                "Choose Temperature",
                new Temperature[]{
                        Temperature.HOT,
                        Temperature.ICED
                });
    }

    // Generic method to select an enum option
    private <T extends Enum<T>> T selectEnum(
            String title, T[] values) {

        validateInputHelper();

        DisplayHelper.displayBoxedHeader(title);

        for (int i = 0; i < values.length; i++) {

            DisplayHelper.displayBoxedOption(
                    i + 1,
                    formatName(values[i]));
        }

        DisplayHelper.displayBoxedDivider();

        int choice = inputHelper.getIntInRange(
                "> Enter choice: ", 1, values.length);

        return values[choice - 1];
    }

    // Method to format enum names
    private String formatName(Enum<?> value) {

        return value.name().replace("_", " ");
    }

    // Helper method to validate input helper
    private void validateInputHelper() {

        if (inputHelper == null) {

            throw new IllegalStateException(
                    "InputHelper has not been initialized");
        }
    }

    // Helper method to validate a beverage
    private void validateBeverage(Beverage beverage) {

        if (beverage == null) {

            throw new IllegalArgumentException(
                    "Beverage cannot be null");
        }
    }
}