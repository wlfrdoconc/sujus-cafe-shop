package com.pluralsight.models;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.*;
import com.pluralsight.enumerations.sandwhiches.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    // Instance variables
    private Order order;
    private Coffee coffee;
    private Tea tea;
    private Sandwich sandwich;
    private Side side;

    // Initialize a new order before each test
    @BeforeEach
    void setUp() {

        order = new Order();

        coffee = new Coffee(
                CoffeeType.MOCHA,
                Size.MEDIUM,
                Temperature.HOT,
                MilkType.WHOLE,
                false
        );

        tea = new Tea(
                TeaType.MATCHA_LATTE,
                Size.LARGE,
                Temperature.ICED,
                MilkType.WHOLE,
                50
        );

        sandwich = new Sandwich(
                "Custom Sandwich",
                Size.MEDIUM,
                BreadType.SOURDOUGH,
                true,
                IncludedSideType.CHIPS
        );

        side = new Side(SideType.CAESAR_SALAD);
    }

    // Test empty order
    @Test
    void testEmptyOrder() {

        // Assert
        assertTrue(order.getItems().isEmpty());
        assertEquals(0, order.getItemCount());
        assertEquals(0.00, order.getSubtotal(), 0.001);
        assertEquals(0.00, order.getTax(), 0.001);
        assertEquals(0.00, order.getTotal(), 0.001);
    }

    // Test adding a single item
    @Test
    void testAddItem() {

        // Act
        order.addItem(coffee);

        // Assert
        assertEquals(1, order.getItemCount());
        assertTrue(order.getItems().contains(coffee));
    }

    // Test adding different product types
    @Test
    void testMultipleItems() {

        // Act
        order.addItem(coffee);
        order.addItem(tea);
        order.addItem(sandwich);
        order.addItem(side);

        // Assert
        assertEquals(4, order.getItemCount());
        assertTrue(order.getItems().contains(coffee));
        assertTrue(order.getItems().contains(tea));
        assertTrue(order.getItems().contains(sandwich));
        assertTrue(order.getItems().contains(side));
    }

    // Test removing an item
    @Test
    void testRemoveItem() {

        // Arrange
        order.addItem(coffee);
        order.addItem(tea);

        // Act
        order.removeItem(coffee);

        // Assert
        assertEquals(1, order.getItemCount());
        assertFalse(order.getItems().contains(coffee));
        assertEquals(5.95, order.getSubtotal(), 0.001);
    }

    // Test Streams-based subtotal calculation
    @Test
    void testSubtotal() {

        // Arrange
        order.addItem(coffee);
        order.addItem(tea);
        order.addItem(sandwich);

        double expectedResult = 20.80;

        // Act
        double result = order.getSubtotal();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test sales tax calculation
    @Test
    void testTax() {

        // Arrange
        order.addItem(coffee);
        order.addItem(tea);
        order.addItem(sandwich);

        double expectedResult = 2.08;

        // Act
        double result = order.getTax();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test final order total
    @Test
    void testTotal() {

        // Arrange
        order.addItem(coffee);
        order.addItem(tea);
        order.addItem(sandwich);

        double expectedResult = 22.88;

        // Act
        double result = order.getTotal();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test pricing with customized products
    @Test
    void testCustomizedOrder() {

        // Arrange
        coffee.addAddOn(new AddOn(AddOnType.ESPRESSO_SHOT, 2));
        coffee.addAddOn(new AddOn(AddOnType.VANILLA_SYRUP, 1));

        sandwich.addTopping(new Topping(ToppingType.EXTRA_BACON, 1));
        sandwich.addTopping(new Topping(ToppingType.EXTRA_CHEESE, 1));

        order.addItem(coffee);
        order.addItem(sandwich);

        double expectedSubtotal = 19.63;

        // Act
        double result = order.getSubtotal();

        // Assert
        assertEquals(expectedSubtotal, result, 0.001);
    }

    // Test recalculating prices after removing an item
    @Test
    void testSubtotalAfterRemoval() {

        // Arrange
        order.addItem(coffee);
        order.addItem(tea);
        order.addItem(sandwich);

        // Act
        order.removeItem(tea);

        // Assert
        assertEquals(14.85, order.getSubtotal(), 0.001);
    }

    // Test adding duplicate products
    @Test
    void testDuplicateItems() {

        // Act
        order.addItem(coffee);
        order.addItem(coffee);

        // Assert
        assertEquals(2, order.getItemCount());
        assertEquals(10.20, order.getSubtotal(), 0.001);
    }

    // Test defensive copying
    @Test
    void testDefensiveCopy() {

        // Arrange
        order.addItem(coffee);

        // Act and Assert
        assertThrows(UnsupportedOperationException.class,
                () -> order.getItems().add(tea));

        assertEquals(1, order.getItemCount());
    }

    // Test null item validation
    @Test
    void testNullItem() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> order.addItem(null));
    }
}