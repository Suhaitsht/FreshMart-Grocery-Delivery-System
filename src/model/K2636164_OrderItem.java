
package model;

import enums.K2636164_ProductCategory;

import java.math.BigDecimal;

public class K2636164_OrderItem {

    // ==============================
    // Attributes
    // ==============================

    private K2636164_Product product;
    private String productId;
    private String productName;
    private K2636164_ProductCategory category;
    private int quantity;
    private BigDecimal unitPrice;

    // ==============================
    // Constructor
    // ==============================

    public K2636164_OrderItem(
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
                    "Product is not available for ordering.");
        }

        if (quantity > product.getStockQuantity()) {
            throw new IllegalArgumentException(
                    "Insufficient stock quantity.");
        }

        this.product = product;
        this.productId = product.getProductId();
        this.productName = product.getProductName();
        this.category = product.getCategory();
        this.quantity = quantity;
        this.unitPrice = product.getUnitPrice();
    }

    // ==============================
    // Getter Methods
    // ==============================

    public K2636164_Product getProduct() {
        return product;
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public K2636164_ProductCategory getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    // ==============================
    // Calculate Product Subtotal
    // ==============================

    public BigDecimal calculateSubtotal() {

        return unitPrice.multiply(
                BigDecimal.valueOf(quantity));
    }
}
