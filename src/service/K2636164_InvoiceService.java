
package service;

import decorator.K2636164_BillComponent;
import decorator.K2636164_BaseBill;
import decorator.K2636164_DiscountDecorator;
import decorator.K2636164_DeliveryFeeDecorator;
import decorator.K2636164_TaxDecorator;

import strategy.K2636164_PricingStrategy;

import enums.K2636164_ProductCategory;


import model.K2636164_DeliveryOrder;
import model.K2636164_Invoice;
import model.K2636164_BillBreakdown;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class K2636164_InvoiceService {

    // ==============================
    // Attributes
    // ==============================

    private final Map<String, K2636164_Invoice>
            invoices;

    private final Map<K2636164_ProductCategory,
            K2636164_PricingStrategy> pricingStrategies;

    // ==============================
    // Constructor
    // ==============================

    public K2636164_InvoiceService(
            Map<K2636164_ProductCategory,
                    K2636164_PricingStrategy>
                    pricingStrategies) {

        if (pricingStrategies == null ||
                pricingStrategies.isEmpty()) {

            throw new IllegalArgumentException(
                    "Pricing strategies are required.");
        }

        // Validate All Category Strategies

        for (K2636164_ProductCategory category
                : K2636164_ProductCategory.values()) {

            if (pricingStrategies.get(category) == null) {

                throw new IllegalArgumentException(
                        "Missing pricing strategy for: "
                                + category);
            }
        }

        this.pricingStrategies =
                Map.copyOf(pricingStrategies);

        this.invoices = new LinkedHashMap<>();
    }

    // ==============================
    // Generate Invoice
    // ==============================

    public K2636164_Invoice generateInvoice(
            K2636164_DeliveryOrder order) {

        if (order == null) {

            throw new IllegalArgumentException(
                    "Delivery order is required.");
        }

        // Check Existing Invoice

        K2636164_Invoice existingInvoice =
                findInvoiceByOrderId(
                        order.getOrderId());

        if (existingInvoice != null) {

            if (existingInvoice.getOrder() != order) {

                throw new IllegalStateException(
                        "Order ID belongs to a different order.");
            }

            return existingInvoice;
        }

        // Reject Cancelled Orders

        if ("Cancelled".equals(order.getStatus())) {

            throw new IllegalStateException(
                    "Cannot generate an invoice "
                            + "for a cancelled order.");
        }

        // Calculate Complete Bill

        K2636164_BillBreakdown billBreakdown =
                calculateBill(order);

        // Generate Unique Invoice ID

        String invoiceId =
                generateInvoiceId();

        // Create Invoice Object

        K2636164_Invoice invoice =
                new K2636164_Invoice(
                        invoiceId,
                        order,
                        billBreakdown);

        // Store Invoice Using Order ID

        invoices.put(
                order.getOrderId(),
                invoice);

        return invoice;
    }

    // ==============================
    // Find Invoice by Order ID
    // ==============================

    public K2636164_Invoice findInvoiceByOrderId(
            String orderId) {

        if (orderId == null ||
                orderId.isBlank()) {

            return null;
        }

        return invoices.get(orderId);
    }

    // ==============================
    // Calculate Complete Bill
    // ==============================

    private K2636164_BillBreakdown calculateBill(
            K2636164_DeliveryOrder order) {

        // Step 1 - Base Bill

        K2636164_BillComponent bill =
                new K2636164_BaseBill(order);

        // Step 2 - Apply Discount

        bill = new K2636164_DiscountDecorator(
                bill,
                pricingStrategies);

        // Step 3 - Apply Delivery Fee

        bill = new K2636164_DeliveryFeeDecorator(
                bill,
                pricingStrategies);

        // Step 4 - Apply Tax

        bill = new K2636164_TaxDecorator(
                bill,
                pricingStrategies);

        // Execute Complete Billing Chain

        return bill.calculate();
    }

    // ==============================
    // Generate Unique Invoice ID
    // ==============================

    private String generateInvoiceId() {

        int nextNumber = invoices.size() + 1;

        String invoiceId;

        boolean duplicate;

        do {

            invoiceId = String.format(
                    Locale.ROOT,
                    "INV%03d",
                    nextNumber++);

            duplicate = false;

            for (K2636164_Invoice invoice
                    : invoices.values()) {

                if (invoice.getInvoiceId()
                        .equals(invoiceId)) {

                    duplicate = true;

                    break;
                }
            }

        } while (duplicate);

        return invoiceId;
    }
}
