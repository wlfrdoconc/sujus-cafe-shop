package com.pluralsight.enumerations.beverages;

import com.pluralsight.enumerations.Size;

public enum FrappeType {

    // Caffeinated
    MOCHA("Mocha Frappe"),
    CARAMEL("Caramel Frappe"),

    // Tea-based
    MATCHA_TEA("Matcha Tea Frappe"),
    CHAI_TEA("Chai Tea Frappe"),

    // Caffeine-free
    COOKIES_N_CREME("Cookies N Crème Frappe"),
    VANILLA_BEAN("Vanilla Bean Frappe");

    private final String name;

    private static final double SMALL_PRICE = 5.50;
    private static final double LARGE_PRICE = 6.00;

    FrappeType(String name) {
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
                    "Frappes are only available in Small and Large"
            );
        };
    }
}