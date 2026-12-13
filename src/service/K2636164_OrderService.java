
package service;

import builder.K2636164_OrderBuilder;

import enums.K2636164_StockStatus;

import model.K2636164_Customer;
import model.K2636164_Product;
import model.K2636164_OrderItem;
import model.K2636164_DeliveryOrder;

import observer.K2636164_CustomerObserver;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Locale;

public class K2636164_OrderService {

    // ==============================
    // Attributes
    // ==============================

    private final Map<String, K2636164_DeliveryOrder>
            orders;

    private final K2636164_ProductService
            productService;

    private final K2636164_CustomerService
            customerService;

    // ==============================
    // Constructor
    // ==============================

    public K2636164_OrderService(
            K2636164_ProductService productService,
            K2636164_CustomerService customerService) {

        if (productService == null ||
                customerService == null) {

            throw new IllegalArgumentException(
                    "Product and customer services are required.");
        }

        this.productService = productService;

        this.customerService = customerService;

        this.orders = new LinkedHashMap<>();
    }

    // ==============================
    // Place Order
    // ==============================

    public K2636164_DeliveryOrder placeOrder(
            K2636164_OrderBuilder builder) {

        if (builder == null) {

            throw new IllegalArgumentException(
                    "Order builder is required.");
        }

        // Generate Order ID

        String orderId = generateOrderId();

        // Build Delivery Order

        K2636164_DeliveryOrder order =
                builder.build(orderId);

        // Validate Registered Customer

        K2636164_Customer registeredCustomer =
                customerService.findCustomerByNic(
                        order.getCustomer().getNic());

        if (registeredCustomer == null ||
                registeredCustomer != order.getCustomer()) {

            throw new IllegalStateException(
                    "A registered customer is required.");
        }

        // Store Combined Product Quantities

        Map<String, Long> requestedQuantities =
                new LinkedHashMap<>();

        // Validate Product References

        for (K2636164_OrderItem item
                : order.getItems()) {

            K2636164_Product product =
                    productService.searchProductById(
                            item.getProductId());

            if (product == null) {

                throw new IllegalStateException(
                        "Product not found: "
                                + item.getProductId());
            }

            if (product != item.getProduct()) {

                throw new IllegalStateException(
                        "Invalid inventory product reference.");
            }

            if (!product.isInStock()) {

                throw new IllegalStateException(
                        "Product is not in stock: "
                                + product.getProductName());
            }

            if (product.getCategory() !=
                    item.getCategory() ||
                    product.getUnitPrice().compareTo(
                            item.getUnitPrice()) != 0) {

                throw new IllegalStateException(
                        "Product details have changed. "
                                + "Please rebuild the order.");
            }

            requestedQuantities.merge(
                    item.getProductId(),
                    (long) item.getQuantity(),
                    Long::sum);
        }

        // Validate Aggregate Stock Quantities

        for (Map.Entry<String, Long> entry
                : requestedQuantities.entrySet()) {

            K2636164_Product product =
                    productService.searchProductById(
                            entry.getKey());

            if (entry.getValue() >
                    product.getStockQuantity()) {

                throw new IllegalStateException(
                        "Insufficient stock for product: "
                                + product.getProductName());
            }
        }

        // Deduct Stock Quantities

        for (Map.Entry<String, Long> entry
                : requestedQuantities.entrySet()) {

            K2636164_Product product =
                    productService.searchProductById(
                            entry.getKey());

            int remainingStock =
                    product.getStockQuantity()
                            - entry.getValue().intValue();

            productService.updateStockQuantity(
                    product.getProductId(),
                    remainingStock);
        }

        // Store Order

        orders.put(orderId, order);

        // Register Customer Observer

        K2636164_CustomerObserver customerObserver =
                new K2636164_CustomerObserver(
                        registeredCustomer);

        order.attach(customerObserver);

        // Send Initial Order Notification

        order.notifyObservers();

        return order;
    }

    // ==============================
    // Find Order by ID
    // ==============================

    public K2636164_DeliveryOrder findOrderById(
            String orderId) {

        if (orderId == null ||
                orderId.isBlank()) {

            return null;
        }

        return orders.get(orderId);
    }

    // ==============================
    // Get Customer Order History
    // ==============================

    public List<K2636164_DeliveryOrder>
    getOrderHistory(String nic) {

        List<K2636164_DeliveryOrder> history =
                new ArrayList<>();

        if (nic == null || nic.isBlank()) {

            return history;
        }

        for (K2636164_DeliveryOrder order
                : orders.values()) {

            if (order.getCustomer()
                    .getNic().equals(nic)) {

                history.add(order);
            }
        }

        return history;
    }

    // ==============================
    // Cancel Order
    // ==============================

    public boolean cancelOrder(
            String orderId,
            String nic) {

        K2636164_DeliveryOrder order =
                findOrderById(orderId);

        // Validate Order and Customer Ownership

        if (order == null ||
                nic == null ||
                !order.getCustomer()
                        .getNic().equals(nic)) {

            return false;
        }

        // Reject Non-cancellable Orders

        if (!"Placed".equals(order.getStatus())) {

            return false;
        }

        // Calculate Quantities to Restore

        Map<String, Long> restoreQuantities =
                new LinkedHashMap<>();

        for (K2636164_OrderItem item
                : order.getItems()) {

            K2636164_Product product =
                    productService.searchProductById(
                            item.getProductId());

            if (product == null ||
                    product != item.getProduct()) {

                return false;
            }

            restoreQuantities.merge(
                    item.getProductId(),
                    (long) item.getQuantity(),
                    Long::sum);
        }

        // Validate Restored Stock Quantities

        for (Map.Entry<String, Long> entry
                : restoreQuantities.entrySet()) {

            K2636164_Product product =
                    productService.searchProductById(
                            entry.getKey());

            long restoredStock =
                    product.getStockQuantity()
                            + entry.getValue();

            if (restoredStock > Integer.MAX_VALUE) {

                return false;
            }
        }

        // Cancel Using State Pattern

        if (!order.cancelOrder()) {

            return false;
        }

        // Restore Stock Quantities

        for (Map.Entry<String, Long> entry
                : restoreQuantities.entrySet()) {

            K2636164_Product product =
                    productService.searchProductById(
                            entry.getKey());

            int restoredStock =
                    product.getStockQuantity()
                            + entry.getValue().intValue();

            productService.updateStockQuantity(
                    product.getProductId(),
                    restoredStock);
        }

        return true;
    }

    // ==============================
    // Dispatch Order
    // ==============================

    public boolean dispatchOrder(
            String orderId) {

        K2636164_DeliveryOrder order =
                findOrderById(orderId);

        if (order == null) {

            return false;
        }

        return order.dispatchOrder();
    }

    // ==============================
    // Complete Delivery
    // ==============================

    public boolean completeDelivery(
            String orderId) {

        K2636164_DeliveryOrder order =
                findOrderById(orderId);

        if (order == null) {

            return false;
        }

        return order.completeDelivery();
    }

    // ==============================
    // Generate Unique Order ID
    // ==============================

    private String generateOrderId() {

        int nextNumber = orders.size() + 1;

        String orderId;

        do {

            orderId = String.format(
                    Locale.ROOT,
                    "ORD%03d",
                    nextNumber++);

        } while (orders.containsKey(orderId));

        return orderId;
    }
}
