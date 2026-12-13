
package builder;

import enums.K2636164_ProductCategory;
import strategy.K2636164_PricingStrategy;

import model.K2636164_Customer;
import model.K2636164_Product;
import model.K2636164_OrderItem;
import model.K2636164_DeliveryOrder;

import java.math.BigDecimal;
import java.time.LocalDate;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class K2636164_OrderBuilder {

    // ==============================
    // Attributes
    // ==============================

    private K2636164_Customer customer;

    private final List<K2636164_OrderItem> items;

    private LocalDate deliveryDate;

    private String deliveryTimeSlot;

    private final Map<K2636164_ProductCategory,
            K2636164_PricingStrategy> pricingStrategies;

    // ==============================
    // Constructor
    // ==============================

    public K2636164_OrderBuilder(
            Map<K2636164_ProductCategory,
                    K2636164_PricingStrategy>
                    pricingStrategies) {

        if (pricingStrategies == null ||
                pricingStrategies.isEmpty()) {

            throw new IllegalArgumentException(
                    "Pricing strategies are required.");
        }

        this.pricingStrategies =
                Map.copyOf(pricingStrategies);

        this.items = new ArrayList<>();
    }

    // ==============================
    // Set Customer
    // ==============================

    public K2636164_OrderBuilder setCustomer(
            K2636164_Customer customer) {

        if (customer == null) {

            throw new IllegalArgumentException(
                    "Customer is required.");
        }

        this.customer = customer;

        return this;
    }

    // ==============================
    // Add Product
    // ==============================

    public K2636164_OrderBuilder addProduct(
            K2636164_Product product,
            int quantity) {

        if (product == null) {

            throw new IllegalArgumentException(
                    "Product is required.");
        }

        if (quantity <= 0) {

            throw new IllegalArgumentException(
                    "Quantity must be greater than zero.");
        }

        if (!product.isInStock()) {

            throw new IllegalArgumentException(
                    "Product is not in stock.");
        }

        if (!pricingStrategies.containsKey(
                product.getCategory())) {

            throw new IllegalArgumentException(
                    "Pricing strategy is not available.");
        }

        // Check combined quantity of repeated products

        long totalQuantity = quantity;

        for (K2636164_OrderItem item : items) {

            if (item.getProductId().equals(
                    product.getProductId())) {

                totalQuantity += item.getQuantity();
            }
        }

        if (totalQuantity > product.getStockQuantity()) {

            throw new IllegalArgumentException(
                    "Insufficient stock for product: "
                            + product.getProductName());
        }

        // Create OrderItem

        K2636164_OrderItem item =
                new K2636164_OrderItem(
                        product, quantity);

        items.add(item);

        return this;
    }

    // ==============================
    // Set Delivery Date
    // ==============================

    public K2636164_OrderBuilder setDeliveryDate(
            LocalDate deliveryDate) {

        if (deliveryDate == null ||
                !deliveryDate.isAfter(LocalDate.now())) {

            throw new IllegalArgumentException(
                    "Delivery date must be after today.");
        }

        this.deliveryDate = deliveryDate;

        return this;
    }

    // ==============================
    // Set Delivery Time Slot
    // ==============================

    public K2636164_OrderBuilder setDeliveryTimeSlot(
            String deliveryTimeSlot) {

        if (deliveryTimeSlot == null ||
                deliveryTimeSlot.isBlank()) {

            throw new IllegalArgumentException(
                    "Delivery time slot is required.");
        }

        this.deliveryTimeSlot =
                deliveryTimeSlot.trim();

        return this;
    }

    // ==============================
    // Validate Order
    // ==============================

    private void validate() {

        // Validate Customer

        if (customer == null) {

            throw new IllegalStateException(
                    "Customer must be selected.");
        }

        // Validate Order Items

        if (items.isEmpty()) {

            throw new IllegalStateException(
                    "Order must contain at least one product.");
        }

        // Validate Delivery Date

        if (deliveryDate == null ||
                !deliveryDate.isAfter(LocalDate.now())) {

            throw new IllegalStateException(
                    "A valid future delivery date is required.");
        }

        // Validate Delivery Time Slot

        if (deliveryTimeSlot == null ||
                deliveryTimeSlot.isBlank()) {

            throw new IllegalStateException(
                    "Delivery time slot is required.");
        }

        // Store combined product quantities

        Map<String, Long> requestedQuantities =
                new HashMap<>();

        // Store category subtotals

        Map<K2636164_ProductCategory, BigDecimal>
                categorySubtotals =
                new EnumMap<>(
                        K2636164_ProductCategory.class);

        // Validate Stock and Calculate Subtotals

        for (K2636164_OrderItem item : items) {

            K2636164_Product product =
                    item.getProduct();

            if (!product.isInStock()) {

                throw new IllegalStateException(
                        "Product is no longer in stock: "
                                + item.getProductName());
            }

            if (product.getCategory() !=
                    item.getCategory()) {

                throw new IllegalStateException(
                        "Product category has changed. "
                                + "Please rebuild the order.");
            }

            long requestedQuantity =
                    requestedQuantities.merge(
                            item.getProductId(),
                            (long) item.getQuantity(),
                            Long::sum);

            if (requestedQuantity >
                    product.getStockQuantity()) {

                throw new IllegalStateException(
                        "Insufficient stock for product: "
                                + item.getProductName());
            }

            categorySubtotals.merge(
                    item.getCategory(),
                    item.calculateSubtotal(),
                    BigDecimal::add);
        }

        // Validate Category Minimum Order Values

        for (Map.Entry<K2636164_ProductCategory,
                BigDecimal> entry
                : categorySubtotals.entrySet()) {

            K2636164_ProductCategory category =
                    entry.getKey();

            BigDecimal subtotal = entry.getValue();

            K2636164_PricingStrategy strategy =
                    pricingStrategies.get(category);

            if (strategy == null) {

                throw new IllegalStateException(
                        "Missing pricing strategy for: "
                                + category);
            }

            BigDecimal minimumOrderValue =
                    strategy.getMinimumOrderValue();

            if (subtotal.compareTo(
                    minimumOrderValue) < 0) {

                throw new IllegalStateException(
                        "Minimum order value for "
                                + category
                                + " is Rs. "
                                + minimumOrderValue
                                + ". Current subtotal is Rs. "
                                + subtotal);
            }
        }
    }

    // ==============================
    // Build Delivery Order
    // ==============================

    public K2636164_DeliveryOrder build(
            String orderId) {

        validate();

        return new K2636164_DeliveryOrder(
                orderId,
                customer,
                items,
                deliveryDate,
                deliveryTimeSlot);
    }
}
