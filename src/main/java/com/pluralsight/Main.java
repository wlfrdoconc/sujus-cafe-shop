package com.pluralsight;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.*;
import com.pluralsight.models.Coffee;
import com.pluralsight.models.Tea;
import com.pluralsight.models.AddOn;
import com.pluralsight.enumerations.beverages.AddOnType;


public class Main {
    public static void main(String[] args) {

        // Test Coffee
        System.out.println("=== COFFEE TEST ===");

        Coffee coffee = new Coffee(
                CoffeeType.MOCHA,
                Size.MEDIUM,
                Temperature.HOT,
                MilkType.values()[0],
                false
        );

        System.out.println(coffee.getDescription());
        System.out.printf("Price: $%.2f%n", coffee.getPrice());

        // Test Decaf Coffee
        System.out.println("\n=== DECAF COFFEE TEST ===");

        coffee.setDecaf(true);

        System.out.println(coffee.getDescription());
        System.out.printf("Price: $%.2f%n", coffee.getPrice());

        // Test Iced Tea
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

        // Test Hot Tea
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

        // Test Sweetness Validation
        System.out.println("\n=== SWEETNESS VALIDATION TEST ===");

        try {
            icedTea.setSweetness(150);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Test Invalid Temperature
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


        System.out.println("\n=== COFFEE ADD-ON STREAM TEST ===");

        double basePrice = coffee.getPrice();

        coffee.addAddOn(new AddOn(AddOnType.values()[0], 2));
        coffee.addAddOn(new AddOn(AddOnType.values()[1], 1));

        System.out.printf("Base Price: $%.2f%n", basePrice);
        System.out.printf("Add-On Total: $%.2f%n", coffee.getAddOnTotal());
        System.out.printf("Final Price: $%.2f%n", coffee.getPrice());

        System.out.println("\n=== TEA ADD-ON STREAM TEST ===");

        double teaBasePrice = icedTea.getPrice();

        icedTea.addAddOn(new AddOn(AddOnType.values()[0], 1));
        icedTea.addAddOn(new AddOn(AddOnType.values()[1], 2));

        System.out.printf("Base Price: $%.2f%n", teaBasePrice);
        System.out.printf("Add-On Total: $%.2f%n", icedTea.getAddOnTotal());
        System.out.printf("Final Price: $%.2f%n", icedTea.getPrice());

    }
}