
package model;

import enums.K2636164_ProductCategory;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Map;

public class K2636164_Invoice {

    // ==============================
    // Attributes
    // ==============================

    private final String invoiceId;

    private final K2636164_DeliveryOrder order;

    private final LocalDate invoiceDate;

    private final K2636164_BillBreakdown billBreakdown;

    // ==============================
    // Constructor
    // ==============================

    public K2636164_Invoice(
            String invoiceId,
            K2636164_DeliveryOrder order,
            K2636164_BillBreakdown billBreakdown) {

        if (invoiceId == null ||
                invoiceId.isBlank()) {

            throw new IllegalArgumentException(
                    "Invoice ID is required.");
        }

        if (order == null) {

            throw new IllegalArgumentException(
                    "Delivery order is required.");
        }

        if (billBreakdown == null) {

            throw new IllegalArgumentException(
                    "Bill breakdown is required.");
        }

        this.invoiceId = invoiceId;

        this.order = order;

        this.invoiceDate = LocalDate.now();

        this.billBreakdown = billBreakdown;
    }

    // ==============================
    // Getter Methods
    // ==============================

    public String getInvoiceId() {

        return invoiceId;
    }

    public K2636164_DeliveryOrder getOrder() {

        return order;
    }

    public LocalDate getInvoiceDate() {

        return invoiceDate;
    }

    public K2636164_BillBreakdown getBillBreakdown() {

        return billBreakdown;
    }

    // ==============================
    // Get Final Payable Amount
    // ==============================

    public BigDecimal getFinalAmount() {

        return billBreakdown.getFinalAmount();
    }

    // ==============================
    // Generate Billing Summary
    // ==============================

    public String getBillingSummary() {

        StringBuilder summary =
                new StringBuilder();

        summary.append(
                "\n==================================================\n");

        summary.append(
                "            FRESHMART GROCERY DELIVERY\n");

        summary.append(
                "                     INVOICE\n");

        summary.append(
                "==================================================\n");

        // Invoice Details

        summary.append("Invoice ID    : ")
                .append(invoiceId)
                .append("\n");

        summary.append("Invoice Date  : ")
                .append(invoiceDate)
                .append("\n");

        summary.append("Order ID      : ")
                .append(order.getOrderId())
                .append("\n");

        // Customer Details

        summary.append(
                "--------------------------------------------------\n");

        summary.append("CUSTOMER DETAILS\n");

        summary.append(
                "--------------------------------------------------\n");

        summary.append("Customer Name : ")
                .append(order.getCustomer()
                        .getFullName())
                .append("\n");

        summary.append("Contact No    : ")
                .append(order.getCustomer()
                        .getContactNumber())
                .append("\n");

        summary.append("Address       : ")
                .append(order.getCustomer()
                        .getDeliveryAddress())
                .append("\n");

        // Delivery Details

        summary.append("Delivery Date : ")
                .append(order.getDeliveryDate())
                .append("\n");

        summary.append("Time Slot     : ")
                .append(order.getDeliveryTimeSlot())
                .append("\n");

        // Ordered Products

        summary.append(
                "--------------------------------------------------\n");

        summary.append("ORDERED PRODUCTS\n");

        summary.append(
                "--------------------------------------------------\n");

        summary.append(String.format(
                "%-20s %5s %10s %12s%n",
                "Product",
                "Qty",
                "Price",
                "Subtotal"));

        for (K2636164_OrderItem item
                : order.getItems()) {

            summary.append(String.format(
                    "%-20.20s %5d %10.2f %12.2f%n",
                    item.getProductName(),
                    item.getQuantity(),
                    item.getUnitPrice(),
                    item.calculateSubtotal()));
        }

        // Category Subtotals

        summary.append(
                "--------------------------------------------------\n");

        summary.append("CATEGORY SUBTOTALS\n");

        summary.append(
                "--------------------------------------------------\n");

        for (Map.Entry<K2636164_ProductCategory,
                BigDecimal> entry
                : billBreakdown.getCategorySubtotals()
                .entrySet()) {

            summary.append(String.format(
                    "%-25s : Rs. %,.2f%n",
                    entry.getKey().name(),
                    entry.getValue()));
        }

        // Category Discounts

        summary.append(
                "--------------------------------------------------\n");

        summary.append("CATEGORY DISCOUNTS\n");

        summary.append(
                "--------------------------------------------------\n");

        if (billBreakdown.getCategoryDiscounts()
                .isEmpty()) {

            summary.append(
                    "No discounts applied.\n");

        } else {

            for (Map.Entry<K2636164_ProductCategory,
                    BigDecimal> entry
                    : billBreakdown.getCategoryDiscounts()
                    .entrySet()) {

                summary.append(String.format(
                        "%-25s : Rs. %,.2f%n",
                        entry.getKey().name(),
                        entry.getValue()));
            }
        }

        // Final Billing Details

        summary.append(
                "--------------------------------------------------\n");

        summary.append("BILLING SUMMARY\n");

        summary.append(
                "--------------------------------------------------\n");

        summary.append(String.format(
                "Product Total     : Rs. %,.2f%n",
                billBreakdown.getProductTotal()));

        summary.append(String.format(
                "Discount Amount   : Rs. %,.2f%n",
                billBreakdown.getDiscountAmount()));

        summary.append(String.format(
                "Delivery Fee      : Rs. %,.2f%n",
                billBreakdown.getDeliveryFee()));

        summary.append(String.format(
                "Tax Amount        : Rs. %,.2f%n",
                billBreakdown.getTaxAmount()));

        summary.append(
                "==================================================\n");

        summary.append(String.format(
                "FINAL PAYABLE     : Rs. %,.2f%n",
                getFinalAmount().setScale(
                        2, RoundingMode.HALF_UP)));

        summary.append(
                "==================================================\n");

        summary.append(
                "       Thank you for shopping with FreshMart!\n");

        summary.append(
                "==================================================\n");

        return summary.toString();
    }
}
