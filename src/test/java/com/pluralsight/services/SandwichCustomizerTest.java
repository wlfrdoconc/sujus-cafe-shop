package com.pluralsight.services;

import com.pluralsight.models.*;
import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.sandwiches.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SandwichCustomizerTest {

    // Instance variables
    private SandwichCustomizer customizer;
    private Sandwich sandwich;

    // Initialize the customizer before each test
    @BeforeEach
    void setUp() {

        customizer = new SandwichCustomizer();

        sandwich = customizer.customizeSandwich(
                Size.MEDIUM,
                BreadType.SOURDOUGH,
                true,
                IncludedSideType.CHIPS
        );
    }

    // Test creating a customized sandwich
    @Test
    void testCustomizeSandwich() {

        // Act
        Sandwich result = customizer.customizeSandwich(
                Size.MEDIUM,
                BreadType.SOURDOUGH,
                true,
                IncludedSideType.CHIPS
        );

        // Assert
        assertNotNull(result);
        assertEquals("Custom Sandwich", result.getName());
        assertEquals(9.75, result.getPrice(), 0.001);
    }

    // Test creating a small sandwich
    @Test
    void testSmallSandwich() {

        // Act
        Sandwich result = customizer.customizeSandwich(
                Size.SMALL,
                BreadType.WHITE,
                false,
                IncludedSideType.PICKLE
        );

        // Assert
        assertNotNull(result);
        assertEquals(5.50, result.getPrice(), 0.001);
    }

    // Test creating a large sandwich
    @Test
    void testLargeSandwich() {

        // Act
        Sandwich result = customizer.customizeSandwich(
                Size.LARGE,
                BreadType.WHEAT,
                true,
                IncludedSideType.CHIPS
        );

        // Assert
        assertNotNull(result);
        assertEquals(13.00, result.getPrice(), 0.001);
    }

    // Test adding a free topping
    @Test
    void testFreeTopping() {

        // Act
        customizer.addTopping(sandwich, ToppingType.LETTUCE, 1);

        // Assert
        assertEquals(1, sandwich.getToppings().size());
        assertEquals(9.75, sandwich.getPrice(), 0.001);
    }

    // Test adding a premium topping
    @Test
    void testPremiumTopping() {

        // Act
        customizer.addTopping(sandwich, ToppingType.EXTRA_BACON, 1);

        // Assert
        assertEquals(1, sandwich.getToppings().size());
        assertEquals(11.34, sandwich.getPrice(), 0.001);
    }

    // Test adding multiple toppings
    @Test
    void testMultipleToppings() {

        // Act
        customizer.addTopping(sandwich, ToppingType.LETTUCE, 1);
        customizer.addTopping(sandwich, ToppingType.TOMATO, 1);
        customizer.addTopping(sandwich, ToppingType.EXTRA_BACON, 1);
        customizer.addTopping(sandwich, ToppingType.EXTRA_CHEESE, 1);

        // Assert
        assertEquals(4, sandwich.getToppings().size());
        assertEquals(2.48, sandwich.getToppingTotal(), 0.001);
        assertEquals(12.23, sandwich.getPrice(), 0.001);
    }

    // Test adding multiple quantities of a topping
    @Test
    void testToppingQuantity() {

        // Act
        customizer.addTopping(sandwich, ToppingType.EXTRA_BACON, 2);

        // Assert
        assertEquals(1, sandwich.getToppings().size());
        assertEquals(3.18, sandwich.getToppingTotal(), 0.001);
        assertEquals(12.93, sandwich.getPrice(), 0.001);
    }

    // Test removing an existing topping
    @Test
    void testRemoveTopping() {

        // Arrange
        customizer.addTopping(sandwich, ToppingType.EXTRA_BACON, 1);
        Topping topping = sandwich.getToppings().get(0);

        // Act
        customizer.removeTopping(sandwich, topping);

        // Assert
        assertTrue(sandwich.getToppings().isEmpty());
        assertEquals(9.75, sandwich.getPrice(), 0.001);
    }

    // Test removing one of multiple toppings
    @Test
    void testRemoveSingleTopping() {

        // Arrange
        customizer.addTopping(sandwich, ToppingType.EXTRA_BACON, 1);
        customizer.addTopping(sandwich, ToppingType.EXTRA_CHEESE, 1);

        Topping topping = sandwich.getToppings().get(0);

        // Act
        customizer.removeTopping(sandwich, topping);

        // Assert
        assertEquals(1, sandwich.getToppings().size());
        assertEquals(10.64, sandwich.getPrice(), 0.001);
    }

    // Test invalid topping quantity
    @Test
    void testInvalidToppingQuantity() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> customizer.addTopping(
                        sandwich, ToppingType.EXTRA_BACON, 0
                ));
    }

    // Test invalid topping type
    @Test
    void testInvalidToppingType() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> customizer.addTopping(sandwich, null, 1));
    }

    // Test adding a topping to a null sandwich
    @Test
    void testAddToppingWithNullSandwich() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> customizer.addTopping(
                        null, ToppingType.LETTUCE, 1
                ));
    }

    // Test removing a topping from a null sandwich
    @Test
    void testRemoveToppingWithNullSandwich() {

        // Arrange
        Topping topping = new Topping(ToppingType.LETTUCE, 1);

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> customizer.removeTopping(null, topping));
    }

    // Test whether customized sandwiches are independent objects
    @Test
    void testIndependentSandwiches() {

        // Arrange
        Sandwich anotherSandwich = customizer.customizeSandwich(
                Size.MEDIUM,
                BreadType.SOURDOUGH,
                true,
                IncludedSideType.CHIPS
        );

        // Act
        customizer.addTopping(sandwich, ToppingType.EXTRA_BACON, 1);

        // Assert
        assertNotSame(sandwich, anotherSandwich);
        assertEquals(11.34, sandwich.getPrice(), 0.001);
        assertEquals(9.75, anotherSandwich.getPrice(), 0.001);
        assertTrue(anotherSandwich.getToppings().isEmpty());
    }

    // Test creating a Bacon Club
    @Test
    void testSignatureBaconClub() {

        Sandwich result = customizer.createSignatureSandwich(
                SignatureSandwichType.BACON_CLUB,
                Size.MEDIUM,
                BreadType.WHITE,
                true,
                IncludedSideType.values()[0]
        );

        assertNotNull(result);
        assertEquals(5, result.getToppings().size());
        assertEquals(3.18, result.getToppingTotal(), 0.001);
        assertEquals(
                result.getBasePrice() + 3.18,
                result.getPrice(), 0.001
        );
    }

    // Test creating a Tuna Melt
    @Test
    void testSignatureTunaMelt() {

        Sandwich result = customizer.createSignatureSandwich(
                SignatureSandwichType.TUNA_MELT,
                Size.MEDIUM,
                BreadType.SOURDOUGH,
                true,
                IncludedSideType.values()[0]
        );

        assertNotNull(result);
        assertEquals(3, result.getToppings().size());
        assertEquals(2.48, result.getToppingTotal(), 0.001);
        assertEquals(
                result.getBasePrice() + 2.48,
                result.getPrice(), 0.001
        );
    }

    // Test creating a BLT
    @Test
    void testSignatureBLT() {

        Sandwich result = customizer.createSignatureSandwich(
                SignatureSandwichType.BLT,
                Size.MEDIUM,
                BreadType.WHITE,
                true,
                IncludedSideType.values()[0]
        );

        assertNotNull(result);
        assertEquals(4, result.getToppings().size());
        assertEquals(1.59, result.getToppingTotal(), 0.001);
        assertEquals(
                result.getBasePrice() + 1.59,
                result.getPrice(), 0.001
        );
    }

    // Test creating a Veggie Delight
    @Test
    void testSignatureVeggieDelight() {

        Sandwich result = customizer.createSignatureSandwich(
                SignatureSandwichType.VEGGIE_DELIGHT,
                Size.MEDIUM,
                BreadType.WHEAT,
                false,
                IncludedSideType.values()[0]
        );

        assertNotNull(result);
        assertEquals(4, result.getToppings().size());
        assertEquals(1.59, result.getToppingTotal(), 0.001);
        assertEquals(
                result.getBasePrice() + 1.59,
                result.getPrice(), 0.001
        );
    }

    // Test further customization of a signature sandwich
    @Test
    void testCustomizeSignatureSandwich() {

        Sandwich result = customizer.createSignatureSandwich(
                SignatureSandwichType.BLT,
                Size.MEDIUM,
                BreadType.WHITE,
                true,
                IncludedSideType.values()[0]
        );

        double originalPrice = result.getPrice();

        customizer.addTopping(
                result, ToppingType.EXTRA_CHEESE, 1
        );

        assertEquals(5, result.getToppings().size());
        assertEquals(
                originalPrice + 0.89,
                result.getPrice(), 0.001
        );
    }

    // Test independent signature sandwich objects
    @Test
    void testIndependentSignatureSandwiches() {

        Sandwich first = customizer.createSignatureSandwich(
                SignatureSandwichType.BLT,
                Size.MEDIUM,
                BreadType.WHITE,
                true,
                IncludedSideType.values()[0]
        );

        Sandwich second = customizer.createSignatureSandwich(
                SignatureSandwichType.BLT,
                Size.MEDIUM,
                BreadType.WHITE,
                true,
                IncludedSideType.values()[0]
        );

        customizer.addTopping(
                first, ToppingType.EXTRA_CHEESE, 1
        );

        assertNotSame(first, second);
        assertEquals(5, first.getToppings().size());
        assertEquals(4, second.getToppings().size());
    }

}