package com.pluralsight.receipts;

import com.pluralsight.models.*;
import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.*;
import com.pluralsight.enumerations.sandwiches.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptFormatterTest {

    // Instance variables
    private ReceiptFormatter formatter;
    private Order order;
    private Coffee coffee;
    private Sandwich sandwich;

    // Initialize a new formatter and order before each test
    @BeforeEach
    void setUp() {

        formatter = new ReceiptFormatter();
        order = new Order();

        coffee = new Coffee(
                CoffeeType.MOCHA,
                Size.MEDIUM,
                Temperature.HOT,
                MilkType.WHOLE,
                false
        );

        sandwich = new Sandwich(
                "Custom Sandwich",
                Size.MEDIUM,
                BreadType.SOURDOUGH,
                true,
                IncludedSideType.CHIPS
        );
    }

    // Test receipt generation
    @Test
    void testFormatReceipt() {

        // Arrange
        order.addItem(coffee);

        // Act
        String result = formatter.formatReceipt(order);

        // Assert
        assertNotNull(result);
        assertFalse(result.isBlank());
    }

    // Test receipt header and footer
    @Test
    void testReceiptHeaderAndFooter() {

        // Arrange
        order.addItem(coffee);

        // Act
        String result = formatter.formatReceipt(order);

        // Assert
        assertTrue(result.contains("SUJU'S COFFEE & TEA"));
        assertTrue(result.contains("ORDER DETAILS"));
        assertTrue(result.contains("Thank you for visiting!"));
    }

    // Test receipt containing the order date and time
    @Test
    void testReceiptDateTime() {

        // Arrange
        order.addItem(coffee);

        DateTimeFormatter dateFormatter =
                DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

        String expectedDateTime =
                order.getOrderDateTime().format(dateFormatter);

        // Act
        String result = formatter.formatReceipt(order);

        // Assert
        assertTrue(result.contains(expectedDateTime));
    }

    // Test receipt containing a single product
    @Test
    void testSingleProduct() {

        // Arrange
        order.addItem(coffee);

        // Act
        String result = formatter.formatReceipt(order);

        // Assert
        assertTrue(result.contains(coffee.getDescription()));
        assertTrue(result.contains("Price: $5.10"));
    }

    // Test receipt containing multiple product types
    @Test
    void testMultipleProducts() {

        // Arrange
        order.addItem(coffee);
        order.addItem(sandwich);

        // Act
        String result = formatter.formatReceipt(order);

        // Assert
        assertTrue(result.contains(coffee.getDescription()));
        assertTrue(result.contains(sandwich.getDescription()));
        assertTrue(result.contains("Price: $5.10"));
        assertTrue(result.contains("Price: $9.75"));
    }

    // Test receipt containing beverage customizations
    @Test
    void testBeverageCustomizations() {

        // Arrange
        coffee.addAddOn(new AddOn(AddOnType.ESPRESSO_SHOT, 2));
        coffee.addAddOn(new AddOn(AddOnType.VANILLA_SYRUP, 1));

        order.addItem(coffee);

        // Act
        String result = formatter.formatReceipt(order);

        // Assert
        assertTrue(result.contains(coffee.getDescription()));
        assertTrue(result.contains("Price: $7.40"));
    }

    // Test receipt containing sandwich customizations
    @Test
    void testSandwichCustomizations() {

        // Arrange
        sandwich.addTopping(new Topping(ToppingType.LETTUCE, 1));
        sandwich.addTopping(new Topping(ToppingType.EXTRA_BACON, 1));
        sandwich.addTopping(new Topping(ToppingType.EXTRA_CHEESE, 1));

        order.addItem(sandwich);

        // Act
        String result = formatter.formatReceipt(order);

        // Assert
        assertTrue(result.contains(sandwich.getDescription()));
        assertTrue(result.contains("Price: $12.23"));
    }

    // Test receipt subtotal
    @Test
    void testReceiptSubtotal() {

        // Arrange
        order.addItem(coffee);
        order.addItem(sandwich);

        // Act
        String result = formatter.formatReceipt(order);

        // Assert
        assertTrue(result.contains("Subtotal: $14.85"));
    }

    // Test receipt sales tax
    @Test
    void testReceiptTax() {

        // Arrange
        order.addItem(coffee);

        // Act
        String result = formatter.formatReceipt(order);

        // Assert
        assertTrue(result.contains("Tax:      $0.51"));
    }

    // Test receipt final total
    @Test
    void testReceiptTotal() {

        // Arrange
        order.addItem(coffee);

        // Act
        String result = formatter.formatReceipt(order);

        // Assert
        assertTrue(result.contains("Total:    $5.61"));
    }

    // Test formatting an empty order
    @Test
    void testEmptyOrderReceipt() {

        // Act
        String result = formatter.formatReceipt(order);

        // Assert
        assertNotNull(result);
        assertTrue(result.contains("Subtotal: $0.00"));
        assertTrue(result.contains("Tax:      $0.00"));
        assertTrue(result.contains("Total:    $0.00"));
    }

    // Test formatting a null order
    @Test
    void testNullOrder() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> formatter.formatReceipt(null));
    }

    // Test that formatting does not modify the original order
    @Test
    void testOrderRemainsUnchanged() {

        // Arrange
        order.addItem(coffee);
        order.addItem(sandwich);

        double originalSubtotal = order.getSubtotal();

        // Act
        formatter.formatReceipt(order);

        // Assert
        assertEquals(2, order.getItemCount());
        assertEquals(originalSubtotal, order.getSubtotal(), 0.001);
        assertTrue(order.getItems().contains(coffee));
        assertTrue(order.getItems().contains(sandwich));
    }
}