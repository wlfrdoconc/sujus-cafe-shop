package com.pluralsight.enumerations.beverages;

import com.pluralsight.enumerations.Size;

public enum CoffeeType {

    // Name, Hot Small, Hot Medium, Hot Large, Iced Small, Iced Large
    COFFEE("Coffee", 2.95, 3.20, 3.45, 4.25, 4.75),
    CAFFE_AU_LAIT("Caffe Au Lait", 3.30, 3.70, 3.90, -1, -1),
    ESPRESSO("Espresso", 3.30, 3.70, 3.90, 3.75, 4.25),
    MOCHA("Mocha Espresso", 4.50, 5.10, 5.60, 5.75, 6.25),
    WHITE_MOCHA("White Mocha Espresso", 4.50, 5.10, 5.60, 5.75, 6.25),
    CAPPUCCINO("Cappuccino", 4.00, 4.70, 5.00, -1, -1),
    CAFFE_LATTE("Caffe Latte", 4.00, 4.70, 5.00, 5.25, 5.75),
    VANILLA_LATTE("Vanilla Latte", 4.80, 5.50, 5.80, 6.05, 6.55),
    PUMPKIN_SPICE_LATTE("Pumpkin Spice Latte", 4.80, 5.50, 5.80, -1, -1),
    LAVENDER_OATMILK_LATTE("Lavender Oatmilk Latte", 4.80, 5.50, 5.80, -1, -1),
    CARAMEL_MACCHIATO("Caramel Macchiato", 4.80, 5.50, 5.80, 5.75, 6.25),
    EYE_OPENER("Eye Opener", 3.65, 3.90, 4.15, 4.00, 4.50),
    AMERICANO("Americano", 3.50, 4.00, 4.50, 4.00, 4.50),
    COLD_BREW("Cold Brew", -1, -1, -1, 4.95, 5.25);

    private final String name;
    private final double hotSmall;
    private final double hotMedium;
    private final double hotLarge;
    private final double icedSmall;
    private final double icedLarge;

    CoffeeType(String name, double hotSmall,
               double hotMedium, double hotLarge,
               double icedSmall, double icedLarge) {

        this.name = name;
        this.hotSmall = hotSmall;
        this.hotMedium = hotMedium;
        this.hotLarge = hotLarge;
        this.icedSmall = icedSmall;
        this.icedLarge = icedLarge;
    }

    public String getName() {
        return name;
    }

    public double getPrice(Size size, Temperature temperature) {

        double price = switch (temperature) {

            case HOT -> switch (size) {
                case SMALL -> hotSmall;
                case MEDIUM -> hotMedium;
                case LARGE -> hotLarge;
            };

            case ICED -> switch (size) {
                case SMALL -> icedSmall;
                case MEDIUM -> -1;
                case LARGE -> icedLarge;
            };

            case BLENDED -> -1;
        };

        if (price == -1) {
            throw new IllegalArgumentException(
                    "Unavailable size or temperature.");
        }

        return price;
    }

}
