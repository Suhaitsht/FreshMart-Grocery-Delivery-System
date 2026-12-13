
package main;

import builder.K2636164_OrderBuilder;

import enums.K2636164_ProductCategory;
import enums.K2636164_StockStatus;

import model.K2636164_Product;
import model.K2636164_Customer;
import model.K2636164_DeliveryOrder;
import model.K2636164_OrderItem;
import model.K2636164_Invoice;

import service.K2636164_ProductService;
import service.K2636164_CustomerService;
import service.K2636164_OrderService;
import service.K2636164_InvoiceService;

import strategy.K2636164_VegetablePricingStrategy;
import strategy.K2636164_FruitPricingStrategy;
import strategy.K2636164_DairyPricingStrategy;
import strategy.K2636164_HouseholdPricingStrategy;
import strategy.K2636164_PricingStrategy;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.EnumMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;

public class K2636164_FreshMartGroceryDeliverySystem {

    // ==============================
    // Attributes
    // ==============================

    private final Scanner scanner;

    private final K2636164_ProductService productService;

    private final K2636164_CustomerService customerService;

    private final K2636164_OrderService orderService;

    private final K2636164_InvoiceService invoiceService;

    private final Map<K2636164_ProductCategory,
            K2636164_PricingStrategy> pricingStrategies;

    private final List<K2636164_DeliveryOrder>
            placedOrders;

    // ==============================
    // Constructor
    // ==============================

    public K2636164_FreshMartGroceryDeliverySystem() {

        scanner = new Scanner(System.in);

        productService =
                new K2636164_ProductService();

        customerService =
                new K2636164_CustomerService();

        orderService =
                new K2636164_OrderService(
                        productService,
                        customerService);

        pricingStrategies =
                new EnumMap<>(
                        K2636164_ProductCategory.class);

        pricingStrategies.put(
                K2636164_ProductCategory.VEGETABLES,
                new K2636164_VegetablePricingStrategy());

        pricingStrategies.put(
                K2636164_ProductCategory.FRUITS,
                new K2636164_FruitPricingStrategy());

        pricingStrategies.put(
                K2636164_ProductCategory.DAIRY,
                new K2636164_DairyPricingStrategy());

        pricingStrategies.put(
                K2636164_ProductCategory.HOUSEHOLD_ESSENTIALS,
                new K2636164_HouseholdPricingStrategy());

        invoiceService =
                new K2636164_InvoiceService(
                        pricingStrategies);

        placedOrders = new ArrayList<>();
    }

    // ==============================
    // Main Method
    // ==============================

    public static void main(String[] args) {

        K2636164_FreshMartGroceryDeliverySystem system =
                new K2636164_FreshMartGroceryDeliverySystem();

        system.start();
    }

    // ==============================
    // Start Application
    // ==============================

    public void start() {

        showMainMenu();
    }

    // ==============================
    // Main Menu
    // ==============================

    private void showMainMenu() {

        while (true) {

            System.out.println(
                    "\n========================================");

            System.out.println(
                    "    FRESHMART GROCERY DELIVERY SYSTEM");

            System.out.println(
                    "========================================");

            System.out.println("1. Administrator");
            System.out.println("2. Customer");
            System.out.println("0. Exit");

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    showAdministratorMenu();
                    break;

                case 2:
                    showCustomerMenu();
                    break;

                case 0:
                    System.out.println(
                            "Thank you for using FreshMart!");

                    scanner.close();
                    return;

                default:
                    System.out.println(
                            "Invalid choice. Please try again.");
            }
        }
    }

    // ==============================
    // Administrator Menu
    // ==============================

    private void showAdministratorMenu() {

        while (true) {

            System.out.println(
                    "\n========================================");

            System.out.println("          ADMINISTRATOR MENU");

            System.out.println(
                    "========================================");

            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Remove Product");
            System.out.println("4. View Inventory");
            System.out.println("5. Update Stock Quantity");
            System.out.println("6. Update Stock Status");
            System.out.println("7. Dispatch Order");
            System.out.println("8. Complete Delivery");
            System.out.println("0. Back to Main Menu");

            int choice = readInt("Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        addProduct();
                        break;

                    case 2:
                        updateProduct();
                        break;

                    case 3:
                        removeProduct();
                        break;

                    case 4:
                        viewInventory();
                        break;

                    case 5:
                        updateStockQuantity();
                        break;

                    case 6:
                        updateStockStatus();
                        break;

                    case 7:
                        dispatchOrder();
                        break;

                    case 8:
                        completeDelivery();
                        break;

                    case 0:
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (RuntimeException e) {

                System.out.println(
                        "Error: " + e.getMessage());
            }
        }
    }

    // ==============================
    // Customer Menu
    // ==============================

    private void showCustomerMenu() {

        while (true) {

            System.out.println(
                    "\n========================================");

            System.out.println("             CUSTOMER MENU");

            System.out.println(
                    "========================================");

            System.out.println("1. Register Customer");
            System.out.println("2. Update Account");
            System.out.println("3. Browse Products");
            System.out.println("4. Search Products");
            System.out.println("5. Place Order");
            System.out.println("6. View Order History");
            System.out.println("7. Cancel Order");
            System.out.println("8. View Invoice");
            System.out.println("0. Back to Main Menu");

            int choice = readInt("Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        registerCustomer();
                        break;

                    case 2:
                        updateCustomer();
                        break;

                    case 3:
                        viewInventory();
                        break;

                    case 4:
                        searchProducts();
                        break;

                    case 5:
                        placeOrder();
                        break;

                    case 6:
                        viewOrderHistory();
                        break;

                    case 7:
                        cancelOrder();
                        break;

                    case 8:
                        viewInvoice();
                        break;

                    case 0:
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (RuntimeException e) {

                System.out.println(
                        "Error: " + e.getMessage());
            }
        }
    }

    // ==============================
    // Add Product
    // ==============================

    private void addProduct() {

        System.out.println("\n--- ADD PRODUCT ---");

        String productId =
                readText("Product ID: ");

        if (productService.searchProductById(
                productId) != null) {

            System.out.println(
                    "Product ID already exists.");

            return;
        }

        String productName =
                readText("Product Name: ");

        K2636164_ProductCategory category =
                selectCategory();

        BigDecimal unitPrice =
                readDecimal("Unit Price (Rs.): ");

        int quantity =
                readInt("Stock Quantity: ");

        K2636164_StockStatus status =
                selectStockStatus();

        K2636164_Product product =
                new K2636164_Product(
                        productId,
                        productName,
                        category,
                        unitPrice,
                        quantity,
                        status);

        if (productService.addProduct(product)) {

            System.out.println(
                    "Product added successfully.");

        } else {

            System.out.println(
                    "Unable to add product.");
        }
    }

    // ==============================
    // Update Product
    // ==============================

    private void updateProduct() {

        System.out.println("\n--- UPDATE PRODUCT ---");

        String productId =
                readText("Product ID: ");

        K2636164_Product existingProduct =
                productService.searchProductById(productId);

        if (existingProduct == null) {

            System.out.println("Product not found.");

            return;
        }

        System.out.println(
                "Current Name: "
                        + existingProduct.getProductName());

        String productName =
                readText("New Product Name: ");

        K2636164_ProductCategory category =
                selectCategory();

        BigDecimal unitPrice =
                readDecimal("New Unit Price (Rs.): ");

        K2636164_Product updatedProduct =
                new K2636164_Product(
                        productId,
                        productName,
                        category,
                        unitPrice,
                        existingProduct.getStockQuantity(),
                        existingProduct.getStockStatus());

        if (productService.updateProduct(updatedProduct)) {

            System.out.println(
                    "Product updated successfully.");

        } else {

            System.out.println(
                    "Unable to update product.");
        }
    }

    // ==============================
    // Remove Product
    // ==============================

    private void removeProduct() {

        System.out.println("\n--- REMOVE PRODUCT ---");

        String productId =
                readText("Product ID: ");

        K2636164_Product product =
                productService.searchProductById(productId);

        if (product == null) {

            System.out.println("Product not found.");

            return;
        }

        // Protect Products in Active Orders

        for (K2636164_DeliveryOrder order : placedOrders) {

            if ("Placed".equals(order.getStatus()) ||
                    "Out for Delivery".equals(
                            order.getStatus())) {

                for (K2636164_OrderItem item
                        : order.getItems()) {

                    if (item.getProductId().equals(
                            productId)) {

                        System.out.println(
                                "Cannot remove product. "
                                        + "It belongs to an active order.");

                        return;
                    }
                }
            }
        }

        if (productService.removeProduct(productId)) {

            System.out.println(
                    "Product removed successfully.");

        } else {

            System.out.println("Product not found.");
        }
    }

    // ==============================
    // View Inventory
    // ==============================

    private void viewInventory() {

        System.out.println("\n--- PRODUCT INVENTORY ---");

        for (K2636164_ProductCategory category
                : K2636164_ProductCategory.values()) {

            System.out.println(
                    "\nCategory: "
                            + category.name()
                            .replace('_', ' '));

            displayProducts(
                    productService.getProductsByCategory(
                            category));
        }
    }

    // ==============================
    // Update Stock Quantity
    // ==============================

    private void updateStockQuantity() {

        System.out.println(
                "\n--- UPDATE STOCK QUANTITY ---");

        String productId =
                readText("Product ID: ");

        int quantity =
                readInt("New Stock Quantity: ");

        if (productService.updateStockQuantity(
                productId, quantity)) {

            System.out.println(
                    "Stock quantity updated successfully.");

        } else {

            System.out.println(
                    "Invalid product ID or quantity.");
        }
    }

    // ==============================
    // Update Stock Status
    // ==============================

    private void updateStockStatus() {

        System.out.println(
                "\n--- UPDATE STOCK STATUS ---");

        String productId =
                readText("Product ID: ");

        K2636164_StockStatus status =
                selectStockStatus();

        if (productService.updateStockStatus(
                productId, status)) {

            System.out.println(
                    "Stock status updated successfully.");

        } else {

            System.out.println(
                    "Invalid product ID or stock status.");
        }
    }

    // ==============================
    // Dispatch Order
    // ==============================

    private void dispatchOrder() {

        System.out.println("\n--- DISPATCH ORDER ---");

        String orderId =
                readText("Order ID: ");

        if (orderService.dispatchOrder(orderId)) {

            System.out.println(
                    "Order dispatched successfully.");

        } else {

            System.out.println(
                    "Order not found or cannot be dispatched.");
        }
    }

    // ==============================
    // Complete Delivery
    // ==============================

    private void completeDelivery() {

        System.out.println(
                "\n--- COMPLETE DELIVERY ---");

        String orderId =
                readText("Order ID: ");

        if (orderService.completeDelivery(orderId)) {

            System.out.println(
                    "Delivery completed successfully.");

        } else {

            System.out.println(
                    "Order not found or invalid order status.");
        }
    }

    // ==============================
    // Register Customer
    // ==============================

    private void registerCustomer() {

        System.out.println(
                "\n--- CUSTOMER REGISTRATION ---");

        String nic =
                readText("NIC: ");

        if (customerService.findCustomerByNic(nic)
                != null) {

            System.out.println(
                    "Customer NIC already registered.");

            return;
        }

        String fullName =
                readText("Full Name: ");

        String contactNumber =
                readText("Contact Number: ");

        String deliveryAddress =
                readText("Delivery Address: ");

        String emailAddress =
                readText("Email Address: ");

        K2636164_Customer customer =
                new K2636164_Customer(
                        nic,
                        fullName,
                        contactNumber,
                        deliveryAddress,
                        emailAddress);

        if (customerService.registerCustomer(customer)) {

            System.out.println(
                    "Customer registered successfully.");

        } else {

            System.out.println(
                    "Customer registration failed.");
        }
    }

    // ==============================
    // Update Customer
    // ==============================

    private void updateCustomer() {

        System.out.println(
                "\n--- UPDATE CUSTOMER ACCOUNT ---");

        String nic = readText("NIC: ");

        K2636164_Customer customer =
                customerService.findCustomerByNic(nic);

        if (customer == null) {

            System.out.println("Customer not found.");

            return;
        }

        String fullName =
                readText("New Full Name: ");

        String contactNumber =
                readText("New Contact Number: ");

        String deliveryAddress =
                readText("New Delivery Address: ");

        String emailAddress =
                readText("New Email Address: ");

        K2636164_Customer updatedCustomer =
                new K2636164_Customer(
                        nic,
                        fullName,
                        contactNumber,
                        deliveryAddress,
                        emailAddress);

        if (customerService.updateCustomer(
                updatedCustomer)) {

            System.out.println(
                    "Customer account updated successfully.");

        } else {

            System.out.println(
                    "Customer update failed.");
        }
    }

    // ==============================
    // Search Products
    // ==============================

    private void searchProducts() {

        System.out.println("\n--- SEARCH PRODUCTS ---");

        System.out.println("1. Search by Product ID");
        System.out.println("2. Search by Product Name");

        int choice =
                readInt("Enter your choice: ");

        if (choice == 1) {

            String productId =
                    readText("Product ID: ");

            K2636164_Product product =
                    productService.searchProductById(
                            productId);

            if (product == null) {

                System.out.println("Product not found.");

            } else {

                displayProducts(List.of(product));
            }

        } else if (choice == 2) {

            String name =
                    readText("Product Name: ");

            displayProducts(
                    productService.searchProductsByName(
                            name));

        } else {

            System.out.println("Invalid choice.");
        }
    }

    // ==============================
    // Place Order - Builder Pattern
    // ==============================

    private void placeOrder() {

        System.out.println("\n--- PLACE DELIVERY ORDER ---");

        String nic =
                readText("Enter Customer NIC: ");

        K2636164_Customer customer =
                customerService.findCustomerByNic(nic);

        if (customer == null) {

            System.out.println(
                    "Please register before placing an order.");

            return;
        }

        if (productService.getAllProducts().isEmpty()) {

            System.out.println(
                    "No products available.");

            return;
        }

        // Create Order Builder

        K2636164_OrderBuilder builder =
                new K2636164_OrderBuilder(
                        pricingStrategies);

        builder.setCustomer(customer);

        // Display Inventory

        displayProducts(
                productService.getAllProducts());

        // Select Multiple Products

        int itemCount = 0;

        while (true) {

            String productId =
                    readText(
                            "\nProduct ID (0 to finish): ");

            if ("0".equals(productId)) {

                break;
            }

            K2636164_Product product =
                    productService.searchProductById(
                            productId);

            if (product == null) {

                System.out.println("Product not found.");

                continue;
            }

            int quantity =
                    readInt("Quantity: ");

            try {

                builder.addProduct(product, quantity);

                itemCount++;

                System.out.println(
                        "Product added to order.");

            } catch (RuntimeException e) {

                System.out.println(
                        "Error: " + e.getMessage());
            }
        }

        if (itemCount == 0) {

            System.out.println(
                    "Order must contain at least one product.");

            return;
        }

        // Display Category Minimum Values

        System.out.println(
                "\n--- MINIMUM ORDER VALUES ---");

        for (K2636164_ProductCategory category
                : K2636164_ProductCategory.values()) {

            System.out.println(
                    category.name()
                            .replace('_', ' ')
                            + ": Rs. "
                            + pricingStrategies.get(category)
                            .getMinimumOrderValue());
        }

        // Select Delivery Date

        LocalDate deliveryDate;

        while (true) {

            deliveryDate = readDate(
                    "Delivery Date (yyyy-MM-dd): ");

            if (deliveryDate.isAfter(LocalDate.now())) {

                break;
            }

            System.out.println(
                    "Delivery date must be after today.");
        }

        // Select Delivery Time Slot

        String deliveryTimeSlot =
                readText(
                        "Delivery Time Slot: ");

        builder.setDeliveryDate(deliveryDate);

        builder.setDeliveryTimeSlot(deliveryTimeSlot);

        // Customer Confirmation

        String confirmation =
                readText("Confirm order? (Y/N): ");

        if (!"Y".equalsIgnoreCase(confirmation)) {

            System.out.println("Order placement abandoned.");

            return;
        }

        // Place Order Using OrderService

        K2636164_DeliveryOrder order =
                orderService.placeOrder(builder);

        placedOrders.add(order);

        System.out.println(
                "\nOrder placed successfully!");

        System.out.println(
                "Order ID: " + order.getOrderId());

        System.out.println(
                "Order Status: " + order.getStatus());

        // Generate Invoice Using Decorator Pattern

        try {

            K2636164_Invoice invoice =
                    invoiceService.generateInvoice(order);

            System.out.println(
                    invoice.getBillingSummary());

        } catch (RuntimeException e) {

            System.out.println(
                    "Order placed, but invoice generation failed.");

            System.out.println(
                    "Use View Invoice to try again.");

            System.out.println(
                    "Reason: " + e.getMessage());
        }
    }

    // ==============================
    // View Order History
    // ==============================

    private void viewOrderHistory() {

        System.out.println(
                "\n--- CUSTOMER ORDER HISTORY ---");

        String nic =
                readText("Enter Customer NIC: ");

        if (customerService.findCustomerByNic(nic)
                == null) {

            System.out.println("Customer not found.");

            return;
        }

        List<K2636164_DeliveryOrder> orders =
                orderService.getOrderHistory(nic);

        if (orders.isEmpty()) {

            System.out.println("No orders found.");

            return;
        }

        for (K2636164_DeliveryOrder order : orders) {

            System.out.println(
                    "\n----------------------------------------");

            System.out.println(
                    "Order ID: " + order.getOrderId());

            System.out.println(
                    "Status: " + order.getStatus());

            System.out.println(
                    "Delivery Date: "
                            + order.getDeliveryDate());

            System.out.println(
                    "Time Slot: "
                            + order.getDeliveryTimeSlot());

            System.out.println(
                    "Product Total: Rs. "
                            + order.calculateProductTotal());

            K2636164_Invoice invoice =
                    invoiceService.findInvoiceByOrderId(
                            order.getOrderId());

            if (invoice != null) {

                System.out.println(
                        "Invoice ID: "
                                + invoice.getInvoiceId());

                System.out.println(
                        "Original Invoice Amount: Rs. "
                                + invoice.getFinalAmount());
            }

            System.out.println("Ordered Products:");

            for (K2636164_OrderItem item
                    : order.getItems()) {

                System.out.println(
                        item.getProductName()
                                + " x "
                                + item.getQuantity()
                                + " = Rs. "
                                + item.calculateSubtotal());
            }
        }
    }

    // ==============================
    // Cancel Order - State Pattern
    // ==============================

    private void cancelOrder() {

        System.out.println("\n--- CANCEL ORDER ---");

        String nic =
                readText("Enter Customer NIC: ");

        String orderId =
                readText("Enter Order ID: ");

        String confirmation =
                readText("Confirm cancellation? (Y/N): ");

        if (!"Y".equalsIgnoreCase(confirmation)) {

            System.out.println(
                    "Cancellation abandoned.");

            return;
        }

        if (orderService.cancelOrder(orderId, nic)) {

            System.out.println(
                    "Order cancelled successfully.");

            System.out.println(
                    "Stock quantities restored.");

        } else {

            System.out.println(
                    "Cancellation rejected.");

            System.out.println(
                    "Check order ID, customer NIC "
                            + "and order status.");
        }
    }

    // ==============================
    // View Invoice
    // ==============================

    private void viewInvoice() {

        System.out.println("\n--- VIEW INVOICE ---");

        String nic =
                readText("Enter Customer NIC: ");

        String orderId =
                readText("Enter Order ID: ");

        K2636164_DeliveryOrder order =
                orderService.findOrderById(orderId);

        if (order == null ||
                !order.getCustomer().getNic().equals(nic)) {

            System.out.println(
                    "Order not found for this customer.");

            return;
        }

        K2636164_Invoice invoice =
                invoiceService.generateInvoice(order);

        System.out.println(
                invoice.getBillingSummary());

        if ("Cancelled".equals(order.getStatus())) {

            System.out.println(
                    "NOTICE: This order is cancelled.");

            System.out.println(
                    "This invoice is a historical record.");
        }
    }

    // ==============================
    // Display Products
    // ==============================

    private void displayProducts(
            List<K2636164_Product> products) {

        if (products.isEmpty()) {

            System.out.println("No products found.");

            return;
        }

        System.out.println(
                "---------------------------------------------------------------");

        System.out.printf(
                "%-8s %-20s %10s %6s %-15s%n",
                "ID",
                "Product Name",
                "Price",
                "Qty",
                "Status");

        System.out.println(
                "---------------------------------------------------------------");

        for (K2636164_Product product : products) {

            System.out.printf(
                    "%-8s %-20.20s %10.2f %6d %-15s%n",
                    product.getProductId(),
                    product.getProductName(),
                    product.getUnitPrice(),
                    product.getStockQuantity(),
                    product.getStockStatus());
        }

        System.out.println(
                "---------------------------------------------------------------");
    }

    // ==============================
    // Select Product Category
    // ==============================

    private K2636164_ProductCategory selectCategory() {

        K2636164_ProductCategory[] categories =
                K2636164_ProductCategory.values();

        while (true) {

            System.out.println("\nSelect Product Category:");

            for (int i = 0; i < categories.length; i++) {

                System.out.println(
                        (i + 1) + ". "
                                + categories[i].name()
                                .replace('_', ' '));
            }

            int choice =
                    readInt("Enter category: ");

            if (choice >= 1 &&
                    choice <= categories.length) {

                return categories[choice - 1];
            }

            System.out.println("Invalid category.");
        }
    }

    // ==============================
    // Select Stock Status
    // ==============================

    private K2636164_StockStatus selectStockStatus() {

        K2636164_StockStatus[] statuses =
                K2636164_StockStatus.values();

        while (true) {

            System.out.println("\nSelect Stock Status:");

            for (int i = 0; i < statuses.length; i++) {

                System.out.println(
                        (i + 1) + ". "
                                + statuses[i].name()
                                .replace('_', ' '));
            }

            int choice =
                    readInt("Enter stock status: ");

            if (choice >= 1 &&
                    choice <= statuses.length) {

                return statuses[choice - 1];
            }

            System.out.println("Invalid stock status.");
        }
    }

    // ==============================
    // Read Text Input
    // ==============================

    private String readText(String message) {

        while (true) {

            System.out.print(message);

            String input =
                    scanner.nextLine().trim();

            if (!input.isEmpty()) {

                return input;
            }

            System.out.println(
                    "Input cannot be empty.");
        }
    }

    // ==============================
    // Read Integer Input
    // ==============================

    private int readInt(String message) {

        while (true) {

            try {

                return Integer.parseInt(
                        readText(message));

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid integer.");
            }
        }
    }

    // ==============================
    // Read Decimal Input
    // ==============================

    private BigDecimal readDecimal(String message) {

        while (true) {

            try {

                BigDecimal amount =
                        new BigDecimal(
                                readText(message));

                if (amount.signum() <= 0) {

                    System.out.println(
                            "Amount must be greater than zero.");

                    continue;
                }

                return amount;

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid amount.");
            }
        }
    }

    // ==============================
    // Read Date Input
    // ==============================

    private LocalDate readDate(String message) {

        while (true) {

            try {

                return LocalDate.parse(
                        readText(message));

            } catch (java.time.format.DateTimeParseException e) {

                System.out.println(
                        "Invalid date. Use yyyy-MM-dd.");
            }
        }
    }
}
