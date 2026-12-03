package com.pluralsight.models;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.sandwhiches.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SandwichTest {

    // Instance variable
    private Sandwich sandwich;

    // Initialize a new sandwich before each test
    @BeforeEach
    void setUp() {
        sandwich = new Sandwich(
                "Custom Sandwich",
                Size.MEDIUM,
                BreadType.SOURDOUGH,
                true,
                IncludedSideType.CHIPS
        );
    }

    // Test sandwich size pricing
    @Test
    void testSandwichSizes() {

        // Act and Assert
        sandwich.setSize(Size.SMALL);
        assertEquals(5.50, sandwich.getBasePrice(), 0.001);

        sandwich.setSize(Size.MEDIUM);
        assertEquals(9.75, sandwich.getBasePrice(), 0.001);

        sandwich.setSize(Size.LARGE);
        assertEquals(13.00, sandwich.getBasePrice(), 0.001);
    }

    // Test bread customization
    @Test
    void testBreadCustomization() {

        // Arrange
        BreadType expectedResult = BreadType.WHEAT;

        // Act
        sandwich.setBread(BreadType.WHEAT);

        // Assert
        assertEquals(expectedResult, sandwich.getBread());
    }

    // Test toasted customization
    @Test
    void testToastedCustomization() {

        // Assert initial value
        assertTrue(sandwich.isToasted());

        // Act
        sandwich.setToasted(false);

        // Assert
        assertFalse(sandwich.isToasted());
    }

    // Test regular toppings and condiments
    @Test
    void testRegularToppings() {

        // Arrange
        double expectedToppingTotal = 0.00;
        double expectedFinalPrice = 9.75;

        // Act
        sandwich.addTopping(new Topping(ToppingType.LETTUCE, 1));
        sandwich.addTopping(new Topping(ToppingType.TOMATO, 1));
        sandwich.addTopping(new Topping(ToppingType.MUSTARD, 1));

        // Assert
        assertEquals(expectedToppingTotal,
                sandwich.getToppingTotal(), 0.001);

        assertEquals(expectedFinalPrice,
                sandwich.getPrice(), 0.001);
    }

    // Test premium toppings and Streams calculation
    @Test
    void testPremiumToppings() {

        // Arrange
        double expectedToppingTotal = 2.48;
        double expectedFinalPrice = 12.23;

        // Act
        sandwich.addTopping(new Topping(ToppingType.EXTRA_BACON, 1));
        sandwich.addTopping(new Topping(ToppingType.EXTRA_CHEESE, 1));

        double toppingTotal = sandwich.getToppingTotal();
        double finalPrice = sandwich.getPrice();

        // Assert
        assertEquals(expectedToppingTotal, toppingTotal, 0.001);
        assertEquals(expectedFinalPrice, finalPrice, 0.001);
    }

    // Test removing toppings
    @Test
    void testRemoveTopping() {

        // Arrange
        Topping bacon = new Topping(ToppingType.EXTRA_BACON, 2);
        sandwich.addTopping(bacon);

        assertEquals(3.18, sandwich.getToppingTotal(), 0.001);

        // Act
        sandwich.removeTopping(bacon);

        // Assert
        assertEquals(0.00, sandwich.getToppingTotal(), 0.001);
        assertEquals(9.75, sandwich.getPrice(), 0.001);
    }

    // Test included side customization
    @Test
    void testIncludedSide() {

        // Arrange
        double expectedPrice = 9.75;

        // Act
        sandwich.setIncludedSide(IncludedSideType.PICKLE);

        // Assert
        assertEquals(IncludedSideType.PICKLE,
                sandwich.getIncludedSide());

        assertEquals(expectedPrice, sandwich.getPrice(), 0.001);

        // Act
        sandwich.setIncludedSide(IncludedSideType.NONE);

        // Assert
        assertEquals(expectedPrice, sandwich.getPrice(), 0.001);
    }

    // Test sandwich description
    @Test
    void testDescription() {

        // Arrange
        sandwich.addTopping(new Topping(ToppingType.LETTUCE, 1));
        sandwich.addTopping(new Topping(ToppingType.EXTRA_BACON, 1));

        // Act
        String result = sandwich.getDescription();

        // Assert
        assertTrue(result.contains("MEDIUM"));
        assertTrue(result.contains("Sourdough"));
        assertTrue(result.contains("Toasted: Yes"));
        assertTrue(result.contains("Lettuce"));
        assertTrue(result.contains("Extra Bacon"));
        assertTrue(result.contains("Chips"));
    }

    // Test defensive copying
    @Test
    void testDefensiveCopy() {

        // Act and Assert
        assertThrows(UnsupportedOperationException.class,
                () -> sandwich.getToppings().add(
                        new Topping(ToppingType.LETTUCE, 1)
                ));
    }
}