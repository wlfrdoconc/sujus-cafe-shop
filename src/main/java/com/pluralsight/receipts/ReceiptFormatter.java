package com.pluralsight.receipts;

import com.pluralsight.models.MenuItem;
import com.pluralsight.models.Order;

public class ReceiptFormatter {

    private static final int RECEIPT_WIDTH = 48;

    // Method to format a receipt
    public String formatReceipt(Order order) {

        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        StringBuilder sb = new StringBuilder();

        // Receipt header
        sb.append("""
                           (  )  )
                            ) ( (
                          _________
                         |         |__
                         |  SUJU'S |  |
                         |         |__|
                          \\_______/
                        -------------
                """);

        sb.append("=".repeat(RECEIPT_WIDTH)).append("\n");

        sb.append(centerText("SUJU'S CAFE SHOP")).append("\n");
        sb.append(centerText("Established 1992")).append("\n");

        sb.append("=".repeat(RECEIPT_WIDTH)).append("\n");
        sb.append(centerText("RECEIPT")).append("\n");
        sb.append("-".repeat(RECEIPT_WIDTH)).append("\n");

        // Receipt items
        for (MenuItem item : order.getItems()) {

            sb.append(String.format(
                    "%-36s %11s%n",
                    item.getName(),
                    String.format("$%.2f", item.getPrice())
            ));

            sb.append(item.getDescription()).append("\n");
            sb.append("\n");
        }

        // Receipt totals
        sb.append("-".repeat(RECEIPT_WIDTH)).append("\n");

        sb.append(String.format(
                "%-36s %11s%n",
                "Subtotal:",
                String.format("$%.2f", order.getSubtotal())
        ));

        sb.append(String.format(
                "%-36s %11s%n",
                "Tax:",
                String.format("$%.2f", order.getTax())
        ));

        sb.append("=".repeat(RECEIPT_WIDTH)).append("\n");

        sb.append(String.format(
                "%-36s %11s%n",
                "TOTAL:",
                String.format("$%.2f", order.getTotal())
        ));

        sb.append("=".repeat(RECEIPT_WIDTH)).append("\n");

        sb.append(String.format(
                "Items purchased: %d%n",
                order.getItems().size()
        ));

        // Receipt footer
        sb.append("\n");

        sb.append("•")
                .append("·".repeat(RECEIPT_WIDTH - 2))
                .append("•\n");

        sb.append(centerText(
                "Thank you for visiting Suju's!"
        )).append("\n");

        sb.append(centerText(
                "We hope to see you again!"
        )).append("\n");

        sb.append("•")
                .append("·".repeat(RECEIPT_WIDTH - 2))
                .append("•\n");

        return sb.toString();
    }

    // Helper method to center receipt text
    private String centerText(String text) {

        int padding = Math.max(
                0, (RECEIPT_WIDTH - text.length()) / 2
        );

        return " ".repeat(padding) + text;
    }
}