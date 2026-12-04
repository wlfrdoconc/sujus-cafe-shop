
package com.pluralsight.ui;

import java.util.Scanner;

public class DisplayHelper {

    private static final int MENU_WIDTH = 48;
    private static final int WIDE_MENU_WIDTH = 80;

    private DisplayHelper() {
    }

    // ==================== FORMATTING ====================

    public static void displayHeader(String title) {
        System.out.println();
        System.out.println("=".repeat(MENU_WIDTH));
        displayCentered(title.toUpperCase(), MENU_WIDTH);
        System.out.println("=".repeat(MENU_WIDTH));
    }

    public static void displayWideHeader(String title) {
        System.out.println();
        System.out.println("=".repeat(WIDE_MENU_WIDTH));
        displayCentered(title.toUpperCase(), WIDE_MENU_WIDTH);
        System.out.println("=".repeat(WIDE_MENU_WIDTH));
    }

    public static void displayCentered(String text, int width) {
        int padding = Math.max(0, (width - text.length()) / 2);
        System.out.println(" ".repeat(padding) + text);
    }

    public static void displayDivider() {
        System.out.println("-".repeat(MENU_WIDTH));
    }

    public static void displayWideDivider() {
        System.out.println("-".repeat(WIDE_MENU_WIDTH));
    }

    public static void displayDecorativeDivider() {
        System.out.println("•" + "·".repeat(MENU_WIDTH - 2) + "•");
    }

    // ==================== LOADING BAR ====================

    public static void displayLoading(String message) {
        System.out.println("\n" + message);

        for (int i = 0; i < 10; i++) {
            System.out.print("▓▓▓");
            System.out.flush();

            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.println();
    }

    // ==================== ASCII ART ====================

    public static void displayCoffeeArt() {
        System.out.println("""
                   (  )  )
                    ) ( (
                  _________
                 |         |__
                 |  SUJU'S |  |
                 |         |__|
                  \\_______/
                -------------
                """);
    }

    public static void displayIcedBeverageArt() {
        System.out.println("""
                       ||
                    ___||___
                   (________)
                   | o    o |
                   |~~~~~~~~|
                   | SUJU'S |
                   |~~~~~~~~|
                   |  o   o |
                    \\______/
                """);
    }

    public static void displaySandwichArt() {
        System.out.println("""
                    ____________
                   /___________/|
                  |~~~~~~~~~~~|/
                  |===========|
                  |~~~~~~~~~~~|
                   \\_________/
                """);
    }

    public static void displayCookieArt() {
        System.out.println("""
                      .------.
                    /  o   o   \\
                   | o   o    o |
                   |    o   o   |
                    \\  o      o/
                      '------'
                """);
    }

    // ==================== MENU FORMATTING ====================

    public static void displayMenuOption(int number, String name) {
        System.out.printf("    (%d) %s%n", number, name);
    }

    public static void displayMenuOption(int number, String name, double price) {
        System.out.printf("    (%d) %-28s $%6.2f%n", number, name, price);
    }

    public static void displayTwoColumns(String left, String right) {
        System.out.printf("| %-36s | %-37s |%n", left, right);
    }

    // ==================== ORDER SUMMARY ====================

    public static void displayOrderTotal(int itemCount, double subtotal) {
        displayDivider();

        System.out.printf(
                "Items in order: %d  |  Subtotal: $%.2f%n",
                itemCount, subtotal
        );

        displayDivider();
    }

    // ==================== MESSAGES ====================

    public static void displaySuccess(String message) {
        System.out.println("\n✅ " + message);
    }

    public static void displayError(String message) {
        System.out.println("\n❌ " + message);
    }

    public static void waitForKey(Scanner scanner) {
        System.out.print("\n> Press ENTER to continue...");
        scanner.nextLine();
    }
}
