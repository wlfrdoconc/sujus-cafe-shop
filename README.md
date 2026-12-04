# Suju's Cafe Shop ☕･ﾟ✧

> Capstone 2: Custom Food Shop Application
>
> Year Up United — Application Development | Fall 2026

---

## ☕ Description

Suju's Cafe Shop is a Java-based command-line point-of-sale
(POS) application inspired by Suju's Coffee & Tea.

The application allows customers to browse the cafe menu,
customize beverages and sandwiches, purchase side items,
manage orders, and generate receipts, similar to a
self-service kiosk in a cafe.

Built entirely in Java, this project focuses on applying
object-oriented programming, Java Streams, Generics,
Enumerations, File I/O, and unit testing while following
a modular, layered application architecture.

### 🔑 Key Features

- **Order Management:** Add and remove items, view order
  summaries, and manage multiple products within an order.

- **Signature & Custom Beverages:**
    - Choose from a selection of signature beverages.
    - Create custom coffee, tea, frappes, and smoothies.
    - Customize size, temperature, milk, sweetness, and add-ons.

- **Signature & Custom Sandwiches:**
    - Choose from a selection of signature sandwiches.
    - Build custom sandwiches with different bread types,
      toppings, sizes, and included sides.

- **Side Items:** Purchase additional pastries and sides.

- **Dynamic Pricing:** Automatically calculate product prices,
  customization costs, subtotals, taxes, and order totals.

- **Receipt Generation:** Generate timestamped, formatted
  receipts saved as `.txt` files.

- **Order History:** Retrieve and view previously completed
  orders through saved receipt files.

- **Checkout Options:** Confirm or cancel an order.

- **Input Validation:** Handle invalid selections and prevent
  incorrect user inputs.

- **Interactive CLI:** Custom ASCII artwork, loading animations,
  and intuitive screen navigation.

---

## 🛠️ Technologies & Concepts

- Java 17
- Maven
- JUnit 5
- Object-Oriented Programming (OOP)
    - Abstraction
    - Encapsulation
    - Inheritance
    - Polymorphism
- Java Streams
- Java Generics
- Java Enumerations
- Java Collections
- Exception Handling
- File I/O
- Layered Architecture
- Git & GitHub
- GitHub Projects
- IntelliJ IDEA

---

## 🏗️ System Architecture

The application follows a layered architecture to separate
product models, business logic, user interaction, and
receipt management.

- **Model Layer:** Represents menu items, beverages,
  sandwiches, sides, and orders.

- **Service Layer:** Handles order management and
  product customization.

- **User Interface Layer:** Manages screen navigation,
  user input, and console output.

- **Receipt Layer:** Handles receipt formatting,
  generation, and retrieval.

![System Architecture](images/uml/capstone-2-architecture.png)

---

## 📐 UML Diagrams

### Product Models and Inheritance

![Product Class Diagram](images/uml/capstone-2-product-class-diagram.png)

### Application Services, Generics, and Relationships

![Service Class Diagram](images/uml/capstone-2-service-class-diagram.png)

### Beverage Customization Sequence

![Beverage Sequence Diagram](images/uml/capstone-2-beverage-sequence-diagram.png)

### Checkout and Receipt Generation Sequence

![Checkout Sequence Diagram](images/uml/capstone-2-checkout-sequence-diagram.png)

---

## 💭 Interesting Piece of Code

```java
// PART 1 - Line 107 in Sandwich.java

public double getToppingTotal() {
    // Use Java Streams to extract and sum topping prices
    return toppings.stream()
            .mapToDouble(Topping::getPrice)
            .sum();
}


// PART 2 - Line 31 in Menu.java

public T findByName(String name) {
    return items.stream()
            .filter(item -> item.getName().equalsIgnoreCase(name))
            .findFirst()
            .orElse(null);
}
```

🌟 These 2 code snippets are interesting to me because the
first demonstrates the usefulness of Java Streams, and
the second showcases how Streams and Generics can work
together to create reusable code.

(1) I wanted to simplify the process of calculating the
total price of sandwich toppings without having to
manually iterate through an ArrayList using a traditional
for-loop. I took advantage of Java Streams and used
`mapToDouble()` alongside the `Topping::getPrice` method
reference to retrieve each topping's price. By using
`sum()`, I was able to calculate the total while keeping
my code concise and readable.

(2) I didn't want to create separate menu classes for
every product category because that would introduce
repetitive code. Instead, I implemented a generic
`Menu<T extends MenuItem>` class that allows me to
manage different types of menu items while maintaining
type safety.

I also took advantage of Streams by using `filter()`
and a lambda expression to search for a specific menu
item regardless of capitalization. By combining Streams
and Generics, I was able to create a reusable solution
that makes my application easier to maintain and expand
in the future.

---

## 🧪 Unit Testing

The application includes JUnit 5 unit tests to validate
individual components and ensure that the core functionality
behaves as expected.

Testing focuses on:

- Product pricing and customization
- Menu and order management
- Input validation
- Receipt formatting and retrieval
- User interface and screen behavior
- Exception handling

To run the unit tests:

```bash
mvn test
```

---

## 🚀 How to Run

### Prerequisites

- Java 17 or higher
- Apache Maven
- IntelliJ IDEA or another Java-compatible IDE

### Running the Application

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Allow Maven to load the project dependencies.
4. Navigate to `Main.java`.
5. Run the application.

Alternatively, run the application through the terminal
from the project root:

```bash
mvn clean compile
java -cp target/classes com.pluralsight.Main
```

---

## 💡 Future Enhancements

Possible future enhancements include:

- **Loyalty Rewards Program:** Allow customers to earn
  points and redeem rewards with purchases.

- **User Accounts:** Create customer profiles and
  associate previous orders with individual customers.

- **Database Integration:** Replace local receipt files
  with persistent database storage.

- **Inventory Management:** Track product availability
  and ingredient quantities.

- **Expanded Menu:** Introduce seasonal beverages,
  additional pastries, and limited-time specials.

- **Graphical User Interface:** Transition from a
  command-line application to a graphical or web-based
  ordering system.

- **Expanded Unit Testing:** Increase test coverage
  and validate additional edge cases.

---

## 📂 File Structure

```text
sujus-cafe-shop/
├── images/
│   ├── screenshots/                 // Application screenshots
│   └── uml/                         // UML and architecture diagrams
│
├── receipts/                        // Generated receipt files
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com.pluralsight/
│   │   │       ├── Main.java        // Application entry point
│   │   │       │
│   │   │       ├── enumerations/    // Product enumerations
│   │   │       │   ├── beverages/
│   │   │       │   │   ├── AddOnType.java
│   │   │       │   │   ├── CoffeeType.java
│   │   │       │   │   ├── FrappeType.java
│   │   │       │   │   ├── MilkType.java
│   │   │       │   │   ├── SignatureBeverageType.java
│   │   │       │   │   ├── SmoothieType.java
│   │   │       │   │   ├── TeaType.java
│   │   │       │   │   └── Temperature.java
│   │   │       │   │
│   │   │       │   ├── sandwiches/
│   │   │       │   │   ├── BreadType.java
│   │   │       │   │   ├── IncludedSideType.java
│   │   │       │   │   ├── SideType.java
│   │   │       │   │   ├── SignatureSandwichType.java
│   │   │       │   │   └── ToppingType.java
│   │   │       │   │
│   │   │       │   └── Size.java
│   │   │       │
│   │   │       ├── models/          // Product and order models
│   │   │       │   ├── AddOn.java
│   │   │       │   ├── Beverage.java
│   │   │       │   ├── Coffee.java
│   │   │       │   ├── Frappe.java
│   │   │       │   ├── Menu.java
│   │   │       │   ├── MenuItem.java
│   │   │       │   ├── Order.java
│   │   │       │   ├── Sandwich.java
│   │   │       │   ├── Side.java
│   │   │       │   ├── Smoothie.java
│   │   │       │   ├── Tea.java
│   │   │       │   └── Topping.java
│   │   │       │
│   │   │       ├── receipts/        // Receipt management
│   │   │       │   ├── ReceiptFormatter.java
│   │   │       │   ├── ReceiptReader.java
│   │   │       │   └── ReceiptWriter.java
│   │   │       │
│   │   │       ├── services/        // Application business logic
│   │   │       │   ├── BeverageCustomizer.java
│   │   │       │   ├── OrderManager.java
│   │   │       │   └── SandwichCustomizer.java
│   │   │       │
│   │   │       └── ui/              // User interface and navigation
│   │   │           ├── screens/
│   │   │           │   ├── BeverageScreen.java
│   │   │           │   ├── CheckoutScreen.java
│   │   │           │   ├── HomeScreen.java
│   │   │           │   ├── OrderHistoryScreen.java
│   │   │           │   ├── OrderScreen.java
│   │   │           │   ├── SandwichScreen.java
│   │   │           │   └── SideScreen.java
│   │   │           │
│   │   │           ├── DisplayHelper.java
│   │   │           ├── InputHelper.java
│   │   │           ├── Screen.java
│   │   │           └── UserInterface.java
│   │   │
│   │   └── resources/
│   │
│   └── test/
│       └── java/
│           └── com.pluralsight/
│               ├── models/          // Model unit tests
│               ├── receipts/        // Receipt unit tests
│               ├── services/        // Service unit tests
│               └── ui/              // User interface unit tests
│
├── pom.xml                          // Maven configuration
└── README.md                        // Project documentation
```

---

## 📸 Application Screenshots

### ☕ Home Screen

![Home Screen](images/screenshots/home-screen.png)

### 🛒 Order Screen

![Order Screen](images/screenshots/order-screen.png)

### 🥤 Beverage Menu

![Beverage Menu](images/screenshots/beverage-screen.png)

### ⭐ Signature Beverages

![Signature Beverages](images/screenshots/signature-beverages.png)

### 🥛 Beverage Customization

![Beverage Customization](images/screenshots/beverage-customization.png)

### 🥪 Sandwich Menu

![Sandwich Menu](images/screenshots/sandwich-screen.png)

### ⭐ Signature Sandwiches

![Signature Sandwiches](images/screenshots/signature-sandwiches.png)

### 🥬 Sandwich Customization

![Sandwich Customization](images/screenshots/sandwich-customization.png)

### 🥐 Side Menu

![Side Menu](images/screenshots/side-screen.png)

### 📋 Order Summary

![Order Summary](images/screenshots/order-summary.png)

### 💳 Checkout Screen

![Checkout Screen](images/screenshots/checkout-screen.png)

### 🧾 Generated Receipt (.txt)

![Generated Receipt](images/screenshots/generated-receipt.png)

### 📂 Order History

![Order History](images/screenshots/order-history.png)

### 🧪 Unit Test Results

![Unit Test Results](images/screenshots/unit-tests.png)

---

## 📚 What I Learned

Throughout this project, I gained a stronger understanding
of object-oriented programming and how to organize an
application using a layered architecture.

I learned how to incorporate Java Streams and Generics
into practical application features, write unit tests,
handle user input, and manage persistent data through
File I/O.

I also gained experience managing the software development
process through Git branches, GitHub Issues, pull requests,
and project boards.

---

## 📌 Disclaimer

This is an independent educational project inspired by
Suju's Coffee & Tea and is not affiliated with,
endorsed by, or operated by the business.