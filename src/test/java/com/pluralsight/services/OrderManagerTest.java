package com.pluralsight.services;

import com.pluralsight.models.*;
import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.*;
import com.pluralsight.receipts.ReceiptWriter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class OrderManagerTest {

    // Temporary directory automatically managed by JUnit
    @TempDir
    Path tempDirectory;

    // Instance variables
    private OrderManager orderManager;
    private Coffee coffee;
    private Tea tea;

    // Initialize a new order manager before each test
    @BeforeEach
    void setUp() {

        // Use a temporary directory to avoid creating actual receipts
        ReceiptWriter receiptWriter = new ReceiptWriter(tempDirectory);

        orderManager = new OrderManager(receiptWriter);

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
    }

    // Test initial order manager state
    @Test
    void testInitialState() {

        // Assert
        assertNull(orderManager.getCurrentOrder());
        assertFalse(orderManager.hasActiveOrder());
    }

    // Test creating a new order
    @Test
    void testCreateOrder() {

        // Act
        orderManager.createOrder();

        // Assert
        assertNotNull(orderManager.getCurrentOrder());
        assertTrue(orderManager.hasActiveOrder());
    }

    // Test creating an order when one is already active
    @Test
    void testDuplicateOrder() {

        // Arrange
        orderManager.createOrder();

        // Act and Assert
        assertThrows(IllegalStateException.class,
                () -> orderManager.createOrder());
    }

    // Test adding an item to the current order
    @Test
    void testAddItem() {

        // Arrange
        orderManager.createOrder();

        // Act
        orderManager.addItem(coffee);

        // Assert
        assertEquals(1, orderManager.getCurrentOrder().getItemCount());
        assertTrue(orderManager.getCurrentOrder().getItems().contains(coffee));
    }

    // Test adding multiple items
    @Test
    void testAddMultipleItems() {

        // Arrange
        orderManager.createOrder();

        // Act
        orderManager.addItem(coffee);
        orderManager.addItem(tea);

        // Assert
        assertEquals(2, orderManager.getCurrentOrder().getItemCount());
        assertEquals(11.05,
                orderManager.getCurrentOrder().getSubtotal(), 0.001);
    }

    // Test removing an item from the current order
    @Test
    void testRemoveItem() {

        // Arrange
        orderManager.createOrder();
        orderManager.addItem(coffee);
        orderManager.addItem(tea);

        // Act
        orderManager.removeItem(coffee);

        // Assert
        assertEquals(1, orderManager.getCurrentOrder().getItemCount());
        assertFalse(orderManager.getCurrentOrder().getItems().contains(coffee));
    }

    // Test cancelling an active order
    @Test
    void testCancelOrder() {

        // Arrange
        orderManager.createOrder();
        orderManager.addItem(coffee);

        // Act
        orderManager.cancelOrder();

        // Assert
        assertNull(orderManager.getCurrentOrder());
        assertFalse(orderManager.hasActiveOrder());
    }

    // Test completing an active order
    @Test
    void testCheckout() throws IOException {

        // Arrange
        orderManager.createOrder();
        orderManager.addItem(coffee);
        orderManager.addItem(tea);

        // Act
        Order completedOrder = orderManager.checkout();

        // Assert
        assertNotNull(completedOrder);
        assertEquals(2, completedOrder.getItemCount());
        assertEquals(11.05, completedOrder.getSubtotal(), 0.001);
        assertEquals(12.155, completedOrder.getTotal(), 0.001);

        assertNull(orderManager.getCurrentOrder());
        assertFalse(orderManager.hasActiveOrder());
    }

    // Test checking out an empty order
    @Test
    void testEmptyCheckout() {

        // Arrange
        orderManager.createOrder();

        // Act and Assert
        assertThrows(IllegalStateException.class,
                () -> orderManager.checkout());

        assertTrue(orderManager.hasActiveOrder());
    }

    // Test adding an item without an active order
    @Test
    void testAddItemWithoutOrder() {

        // Act and Assert
        assertThrows(IllegalStateException.class,
                () -> orderManager.addItem(coffee));
    }

    // Test removing an item without an active order
    @Test
    void testRemoveItemWithoutOrder() {

        // Act and Assert
        assertThrows(IllegalStateException.class,
                () -> orderManager.removeItem(coffee));
    }

    // Test cancelling without an active order
    @Test
    void testCancelWithoutOrder() {

        // Act and Assert
        assertThrows(IllegalStateException.class,
                () -> orderManager.cancelOrder());
    }

    // Test checking out without an active order
    @Test
    void testCheckoutWithoutOrder() {

        // Act and Assert
        assertThrows(IllegalStateException.class,
                () -> orderManager.checkout());
    }

    // Test adding a null item
    @Test
    void testNullItem() {

        // Arrange
        orderManager.createOrder();

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> orderManager.addItem(null));
    }

    // Test starting another order after checkout
    @Test
    void testNewOrderAfterCheckout() throws IOException {

        // Arrange
        orderManager.createOrder();
        orderManager.addItem(coffee);
        Order completedOrder = orderManager.checkout();

        // Act
        orderManager.createOrder();

        // Assert
        assertTrue(orderManager.hasActiveOrder());
        assertEquals(0, orderManager.getCurrentOrder().getItemCount());
        assertNotSame(completedOrder, orderManager.getCurrentOrder());
        assertEquals(1, completedOrder.getItemCount());
    }

    // Receipt integration tests

    // Test receipt generation during checkout
    @Test
    void testCheckoutGeneratesReceipt() throws IOException {

        // Arrange
        orderManager.createOrder();
        orderManager.addItem(coffee);

        // Act
        orderManager.checkout();

        // Assert
        // Retrieve generated receipt files using Java Streams
        try (var files = Files.list(tempDirectory)) {

            var receipts = files
                    .filter(Files::isRegularFile)
                    .filter(file -> file.toString().endsWith(".txt"))
                    .toList();

            assertEquals(1, receipts.size());
        }
    }

    // Test receipt contents after checkout
    @Test
    void testCheckoutReceiptContents() throws IOException {

        // Arrange
        orderManager.createOrder();
        orderManager.addItem(coffee);
        orderManager.addItem(tea);

        // Act
        orderManager.checkout();

        // Retrieve the generated receipt file
        Path receipt;

        try (var files = Files.list(tempDirectory)) {

            receipt = files
                    .filter(Files::isRegularFile)
                    .filter(file -> file.toString().endsWith(".txt"))
                    .findFirst()
                    .orElseThrow();
        }

        // Read the contents of the saved receipt
        String content = Files.readString(receipt);

        // Assert
        assertTrue(content.contains(coffee.getDescription()));
        assertTrue(content.contains(tea.getDescription()));
        assertTrue(content.contains("Subtotal: $11.05"));
        assertFalse(orderManager.hasActiveOrder());
    }

    // Test preserving an order when receipt generation fails
    @Test
    void testCheckoutReceiptFailure() throws IOException {

        // Arrange
        Path invalidDirectory = tempDirectory.resolve("invalid.txt");

        // Create a file instead of a directory to simulate a writing error
        Files.createFile(invalidDirectory);

        // Initialize an order manager with an invalid receipt directory
        ReceiptWriter invalidWriter = new ReceiptWriter(invalidDirectory);
        OrderManager invalidManager = new OrderManager(invalidWriter);

        invalidManager.createOrder();
        invalidManager.addItem(coffee);

        // Preserve a reference to the original order
        Order originalOrder = invalidManager.getCurrentOrder();

        // Act and Assert
        assertThrows(IOException.class,
                () -> invalidManager.checkout());

        // Verify that the customer's order has not been lost
        assertTrue(invalidManager.hasActiveOrder());
        assertSame(originalOrder, invalidManager.getCurrentOrder());
        assertEquals(1, invalidManager.getCurrentOrder().getItemCount());
        assertTrue(invalidManager.getCurrentOrder().getItems().contains(coffee));
    }
}