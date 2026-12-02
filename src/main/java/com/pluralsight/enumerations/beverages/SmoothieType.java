package com.pluralsight.enumerations.beverages;

import com.pluralsight.enumerations.Size;

public enum SmoothieType {

    BLUEBERRY_BASH("Blueberry Bash"),
    CITRUS_SUNRISE("Citrus Sunrise"),
    MANGO_MANIA("Mango Mania"),
    PINA_COLADA("Pina Colada"),
    PINEAPPLE_PASSION("Pineapple - Passion"),
    STRAWBERRY_BANANA("Strawberry - Banana"),
    TROPICAL_PARADISE("Tropical Paradise"),
    TANGY_TART_CULTURE("Tangy Tart Culture");

    private final String name;

    private static final double SMALL_PRICE = 6.90;
    private static final double LARGE_PRICE = 7.50;

    SmoothieType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public double getPrice(Size size) {
        return switch (size) {
            case SMALL -> SMALL_PRICE;
            case LARGE -> LARGE_PRICE;
            case MEDIUM -> throw new IllegalArgumentException(
                    "Smoothies are only available in Small and Large"
            );
        };
    }

}
