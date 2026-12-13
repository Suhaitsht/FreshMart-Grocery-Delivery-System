
package model;

import enums.K2636164_ProductCategory;
import enums.K2636164_StockStatus;

import java.math.BigDecimal;

public class K2636164_Product {

    // ==============================
    // Attributes
    // ==============================

    private String productId;
    private String productName;
    private K2636164_ProductCategory category;
    private BigDecimal unitPrice;
    private int stockQuantity;
    private K2636164_StockStatus stockStatus;

    // ==============================
    // Constructor
    // ==============================

    public K2636164_Product(
            String productId,
            String productName,
            K2636164_ProductCategory category,
            BigDecimal unitPrice,
            int stockQuantity,
            K2636164_StockStatus stockStatus) {

        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException(
                    "Product ID is required.");
        }

        this.productId = productId;

        updateDetails(productName, category, unitPrice);
        updateStock(stockQuantity);
        setStockStatus(stockStatus);
    }

    // ==============================
    // Getter Methods
    // ==============================

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public K2636164_ProductCategory getCategory() {
        return category;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public K2636164_StockStatus getStockStatus() {
        return stockStatus;
    }

    // ==============================
    // Check Product Availability
    // ==============================

    public boolean isInStock() {

        return stockStatus == K2636164_StockStatus.IN_STOCK
                && stockQuantity > 0;
    }

    // ==============================
    // Update Stock Quantity
    // ==============================

    public void updateStock(int quantity) {

        if (quantity < 0) {
            throw new IllegalArgumentException(
                    "Stock quantity cannot be negative.");
        }

        this.stockQuantity = quantity;

        if (quantity == 0) {

            this.stockStatus =
                    K2636164_StockStatus.OUT_OF_STOCK;

        } else if (stockStatus ==
                K2636164_StockStatus.OUT_OF_STOCK) {

            this.stockStatus =
                    K2636164_StockStatus.IN_STOCK;
        }
    }

    // ==============================
    // Update Stock Status
    // ==============================

    public void setStockStatus(
            K2636164_StockStatus status) {

        if (status == null) {
            throw new IllegalArgumentException(
                    "Stock status cannot be null.");
        }

        if (stockQuantity == 0 &&
                status != K2636164_StockStatus.OUT_OF_STOCK) {

            throw new IllegalArgumentException(
                    "Zero quantity must be OUT_OF_STOCK.");
        }

        this.stockStatus = status;
    }

    // ==============================
    // Update Product Details
    // ==============================

    public void updateDetails(
            String productName,
            K2636164_ProductCategory category,
            BigDecimal unitPrice) {

        if (productName == null || productName.isBlank()) {

            throw new IllegalArgumentException(
                    "Product name is required.");
        }

        if (category == null) {

            throw new IllegalArgumentException(
                    "Product category is required.");
        }

        if (unitPrice == null ||
                unitPrice.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Unit price must be greater than zero.");
        }

        this.productName = productName;
        this.category = category;
        this.unitPrice = unitPrice;
    }
}
