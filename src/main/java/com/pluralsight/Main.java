package com.pluralsight;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.*;
import com.pluralsight.enumerations.sandwhiches.*;

import com.pluralsight.models.Coffee;
import com.pluralsight.models.Tea;
import com.pluralsight.models.Frappe;
import com.pluralsight.models.Smoothie;
import com.pluralsight.models.AddOn;
import com.pluralsight.models.Sandwich;
import com.pluralsight.models.Topping;

public class Main {

    public static void main(String[] args) {

        testCoffee();
        testTea();
        testFrappe();
        testSmoothie();
        testSandwich();

    }

    // Coffee tests
    public static void testCoffee() {

        System.out.println("\n=== COFFEE TEST ===");

        Coffee coffee = new Coffee(
                CoffeeType.MOCHA,
                Size.MEDIUM,
                Temperature.HOT,
                MilkType.values()[0],
                false
        );

        System.out.println(coffee.getDescription());
        System.out.printf("Price: $%.2f%n", coffee.getPrice());

        // Decaf test
        System.out.println("\n=== DECAF COFFEE TEST ===");

        coffee.setDecaf(true);

        System.out.println(coffee.getDescription());
        System.out.printf("Price: $%.2f%n", coffee.getPrice());

        // Streams test
        System.out.println("\n=== COFFEE ADD-ON STREAM TEST ===");

        double basePrice = coffee.getPrice();

        coffee.addAddOn(new AddOn(AddOnType.values()[0], 2));
        coffee.addAddOn(new AddOn(AddOnType.values()[1], 1));

        System.out.printf("Base Price: $%.2f%n", basePrice);
        System.out.printf("Add-On Total: $%.2f%n", coffee.getAddOnTotal());
        System.out.printf("Final Price: $%.2f%n", coffee.getPrice());
    }

    // Tea tests
    public static void testTea() {

        System.out.println("\n=== ICED TEA TEST ===");

        Tea icedTea = new Tea(
                TeaType.MATCHA_LATTE,
                Size.LARGE,
                Temperature.ICED,
                MilkType.values()[0],
                50
        );

        System.out.println(icedTea.getDescription());
        System.out.printf("Price: $%.2f%n", icedTea.getPrice());

        System.out.println("\n=== HOT TEA TEST ===");

        Tea hotTea = new Tea(
                TeaType.CHAI_LATTE,
                Size.SMALL,
                Temperature.HOT,
                MilkType.values()[0],
                100
        );

        System.out.println(hotTea.getDescription());
        System.out.printf("Price: $%.2f%n", hotTea.getPrice());

        // Sweetness validation
        System.out.println("\n=== SWEETNESS VALIDATION TEST ===");

        try {
            icedTea.setSweetness(150);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Temperature validation
        System.out.println("\n=== INVALID TEMPERATURE TEST ===");

        try {
            Tea thaiTea = new Tea(
                    TeaType.THAI_TEA,
                    Size.SMALL,
                    Temperature.HOT,
                    MilkType.values()[0],
                    50
            );

            System.out.println(thaiTea.getPrice());

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Streams test
        System.out.println("\n=== TEA ADD-ON STREAM TEST ===");

        double basePrice = icedTea.getPrice();

        icedTea.addAddOn(new AddOn(AddOnType.values()[0], 1));
        icedTea.addAddOn(new AddOn(AddOnType.values()[1], 2));

        System.out.printf("Base Price: $%.2f%n", basePrice);
        System.out.printf("Add-On Total: $%.2f%n", icedTea.getAddOnTotal());
        System.out.printf("Final Price: $%.2f%n", icedTea.getPrice());
    }

    // Frappe tests
    public static void testFrappe() {

        System.out.println("\n=== FRAPPE TEST ===");

        Frappe frappe = new Frappe(
                FrappeType.MOCHA,
                Size.LARGE,
                MilkType.values()[0]
        );

        System.out.println(frappe.getDescription());
        System.out.printf("Price: $%.2f%n", frappe.getPrice());

        // Streams test
        System.out.println("\n=== FRAPPE ADD-ON STREAM TEST ===");

        double basePrice = frappe.getPrice();

        frappe.addAddOn(new AddOn(AddOnType.values()[0], 2));
        frappe.addAddOn(new AddOn(AddOnType.values()[1], 1));

        System.out.printf("Base Price: $%.2f%n", basePrice);
        System.out.printf("Add-On Total: $%.2f%n", frappe.getAddOnTotal());
        System.out.printf("Final Price: $%.2f%n", frappe.getPrice());

        // Size validation
        System.out.println("\n=== INVALID FRAPPE SIZE TEST ===");

        try {
            Frappe mediumFrappe = new Frappe(
                    FrappeType.MOCHA,
                    Size.MEDIUM,
                    MilkType.values()[0]
            );

            System.out.println(mediumFrappe.getPrice());

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // Smoothie tests
    public static void testSmoothie() {

        System.out.println("\n=== SMOOTHIE TEST ===");

        Smoothie smoothie = new Smoothie(
                SmoothieType.MANGO_MANIA,
                Size.LARGE,
                MilkType.values()[0]
        );

        System.out.println(smoothie.getDescription());
        System.out.printf("Price: $%.2f%n", smoothie.getPrice());

        // Streams test
        System.out.println("\n=== SMOOTHIE ADD-ON STREAM TEST ===");

        double basePrice = smoothie.getPrice();

        smoothie.addAddOn(new AddOn(AddOnType.values()[0], 2));
        smoothie.addAddOn(new AddOn(AddOnType.values()[1], 1));

        System.out.printf("Base Price: $%.2f%n", basePrice);
        System.out.printf("Add-On Total: $%.2f%n", smoothie.getAddOnTotal());
        System.out.printf("Final Price: $%.2f%n", smoothie.getPrice());

        // Size validation
        System.out.println("\n=== INVALID SMOOTHIE SIZE TEST ===");

        try {
            Smoothie mediumSmoothie = new Smoothie(
                    SmoothieType.MANGO_MANIA,
                    Size.MEDIUM,
                    MilkType.values()[0]
            );

            System.out.println(mediumSmoothie.getPrice());

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // Sandwich tests
    public static void testSandwich() {

        System.out.println("\n=== SANDWICH TEST ===");

        Sandwich sandwich = new Sandwich(
                "Custom Sandwich",
                Size.MEDIUM,
                BreadType.SOURDOUGH,
                true,
                IncludedSideType.CHIPS
        );

        sandwich.addTopping(new Topping(ToppingType.LETTUCE, 1));
        sandwich.addTopping(new Topping(ToppingType.TOMATO, 1));
        sandwich.addTopping(new Topping(ToppingType.EXTRA_BACON, 1));
        sandwich.addTopping(new Topping(ToppingType.EXTRA_CHEESE, 1));

        System.out.println(sandwich.getDescription());
        System.out.printf("Base Price: $%.2f%n", sandwich.getBasePrice());
        System.out.printf("Topping Total: $%.2f%n", sandwich.getToppingTotal());
        System.out.printf("Final Price: $%.2f%n", sandwich.getPrice());

        // Size test
        System.out.println("\n=== SANDWICH SIZE TEST ===");

        for (Size size : Size.values()) {
            sandwich.setSize(size);

            System.out.printf("%s: $%.2f%n",
                    size, sandwich.getBasePrice());
        }

        // Topping management test
        System.out.println("\n=== TOPPING STREAM TEST ===");

        sandwich.setSize(Size.MEDIUM);

        Topping extraBacon = new Topping(ToppingType.EXTRA_BACON, 2);

        sandwich.addTopping(extraBacon);

        System.out.printf("Updated Topping Total: $%.2f%n",
                sandwich.getToppingTotal());

        System.out.printf("Updated Sandwich Price: $%.2f%n",
                sandwich.getPrice());

        sandwich.removeTopping(extraBacon);

        System.out.printf("Price After Removal: $%.2f%n",
                sandwich.getPrice());

        // Included side test
        System.out.println("\n=== INCLUDED SIDE TEST ===");

        sandwich.setIncludedSide(IncludedSideType.PICKLE);

        System.out.printf("Price with Pickle: $%.2f%n",
                sandwich.getPrice());

        sandwich.setIncludedSide(IncludedSideType.NONE);

        System.out.printf("Price without Side: $%.2f%n",
                sandwich.getPrice());
    }
}