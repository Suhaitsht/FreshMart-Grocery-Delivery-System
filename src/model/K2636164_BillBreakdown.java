
package model;

import enums.K2636164_ProductCategory;

import java.math.BigDecimal;
import java.util.Map;

public class K2636164_BillBreakdown {

    // ==============================
    // Attributes
    // ==============================

    private final BigDecimal productTotal;
    private final BigDecimal discountAmount;
    private final BigDecimal deliveryFee;
    private final BigDecimal taxAmount;

    private final Map<K2636164_ProductCategory, BigDecimal>
            categorySubtotals;

    private final Map<K2636164_ProductCategory, BigDecimal>
            categoryDiscounts;

    // ==============================
    // Constructor
    // ==============================

    public K2636164_BillBreakdown(
            BigDecimal productTotal,
            BigDecimal discountAmount,
            BigDecimal deliveryFee,
            BigDecimal taxAmount,
            Map<K2636164_ProductCategory, BigDecimal>
                    categorySubtotals,
            Map<K2636164_ProductCategory, BigDecimal>
                    categoryDiscounts) {

        // Validate billing amounts

        if (productTotal == null ||
                productTotal.signum() < 0) {
            throw new IllegalArgumentException(
                    "Invalid product total.");
        }

        if (discountAmount == null ||
                discountAmount.signum() < 0) {
            throw new IllegalArgumentException(
                    "Invalid discount amount.");
        }

        if (deliveryFee == null ||
                deliveryFee.signum() < 0) {
            throw new IllegalArgumentException(
                    "Invalid delivery fee.");
        }

        if (taxAmount == null ||
                taxAmount.signum() < 0) {
            throw new IllegalArgumentException(
                    "Invalid tax amount.");
        }

        if (discountAmount.compareTo(productTotal) > 0) {
            throw new IllegalArgumentException(
                    "Discount cannot exceed product total.");
        }

        if (categorySubtotals == null ||
                categoryDiscounts == null) {
            throw new IllegalArgumentException(
                    "Category billing details are required.");
        }

        // Initialize attributes

        this.productTotal = productTotal;
        this.discountAmount = discountAmount;
        this.deliveryFee = deliveryFee;
        this.taxAmount = taxAmount;

        this.categorySubtotals =
                Map.copyOf(categorySubtotals);

        this.categoryDiscounts =
                Map.copyOf(categoryDiscounts);
    }

    // ==============================
    // Getter Methods
    // ==============================

    public BigDecimal getProductTotal() {
        return productTotal;
    }

    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }

    public BigDecimal getDeliveryFee() {
        return deliveryFee;
    }

    public BigDecimal getTaxAmount() {
        return taxAmount;
    }

    public Map<K2636164_ProductCategory, BigDecimal>
    getCategorySubtotals() {

        return categorySubtotals;
    }

    public Map<K2636164_ProductCategory, BigDecimal>
    getCategoryDiscounts() {

        return categoryDiscounts;
    }

    // ==============================
    // Calculate Final Payable Amount
    // ==============================

    public BigDecimal getFinalAmount() {

        return productTotal
                .subtract(discountAmount)
                .add(deliveryFee)
                .add(taxAmount);
    }
}
