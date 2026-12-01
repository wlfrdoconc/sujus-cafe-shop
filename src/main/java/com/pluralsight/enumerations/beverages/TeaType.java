package com.pluralsight.enumerations.beverages;

import com.pluralsight.enumerations.Size;

public enum TeaType {

    CHAI_LATTE("Chai Latte", 4.50, 5.00, 5.50, 5.45, 5.95),
    MATCHA_LATTE("Matcha Latte", 4.50, 5.00, 5.50, 5.45, 5.95),
    LONDON_FOG_LATTE("London Fog Latte", 4.50, 5.00, 5.50, -1, -1),
    BLACK_TEA("Black Tea", 3.00, 3.25, 3.50, 3.50, 4.00),
    GREEN_TEA("Green Tea", 3.00, 3.25, 3.50, 3.50, 4.00),
    PASSION_TEA("Passion Tea", -1, -1, -1, 3.50, 4.00),
    LOOSE_LEAF_TEA("Loose Leaf Tea", -1, -1, 3.50, -1, -1),
    THAI_TEA("Thai Tea", -1, -1, -1, 5.45, 5.95),
    BLACK_TEA_LEMONADE("Black Tea Lemonade", -1, -1, -1, 3.75, 4.25),
    GREEN_TEA_LEMONADE("Green Tea Lemonade", -1, -1, -1, 3.75, 4.25),
    PASSION_TEA_LEMONADE("Passion Tea Lemonade", -1, -1, -1, 3.75, 4.25);

    private final String name;
    private final double hotSmall;
    private final double hotMedium;
    private final double hotLarge;
    private final double icedSmall;
    private final double icedLarge;

    TeaType(String name, double hotSmall, double hotMedium,
            double hotLarge, double icedSmall, double icedLarge) {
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

        if (price < 0) {
            throw new IllegalArgumentException(
                    name + " is not available in " + size + " " + temperature
            );
        }

        return price;
    }
}