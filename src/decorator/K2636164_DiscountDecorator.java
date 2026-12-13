
package decorator;

import enums.K2636164_ProductCategory;

import model.K2636164_BillBreakdown;

import strategy.K2636164_PricingStrategy;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;

public class K2636164_DiscountDecorator
        extends K2636164_BillDecorator {

    // ==============================
    // Attributes
    // ==============================

    private static final BigDecimal DISCOUNT_THRESHOLD =
            new BigDecimal("10000.00");

    private final Map<K2636164_ProductCategory,
            K2636164_PricingStrategy> pricingStrategies;

    // ==============================
    // Constructor
    // ==============================

    public K2636164_DiscountDecorator(
            K2636164_BillComponent component,
            Map<K2636164_ProductCategory,
                    K2636164_PricingStrategy>
                    pricingStrategies) {

        super(component);

        if (pricingStrategies == null ||
                pricingStrategies.isEmpty()) {

            throw new IllegalArgumentException(
                    "Pricing strategies are required.");
        }

        this.pricingStrategies =
                Map.copyOf(pricingStrategies);
    }

    // ==============================
    // Calculate Discount
    // ==============================

    @Override
    public K2636164_BillBreakdown calculate() {

        // Get Previous Billing Result

        K2636164_BillBreakdown previousBill =
                component.calculate();

        // Check Discount Eligibility

        if (previousBill.getProductTotal()
                .compareTo(DISCOUNT_THRESHOLD) <= 0) {

            return previousBill;
        }

        // Initialize Total Discount

        BigDecimal totalDiscount =
                BigDecimal.ZERO;

        // Initialize Category Discounts

        Map<K2636164_ProductCategory, BigDecimal>
                categoryDiscounts =
                new EnumMap<>(
                        K2636164_ProductCategory.class);

        // Calculate Category-wise Discounts

        for (Map.Entry<K2636164_ProductCategory,
                BigDecimal> entry
                : previousBill.getCategorySubtotals()
                .entrySet()) {

            K2636164_ProductCategory category =
                    entry.getKey();

            BigDecimal subtotal =
                    entry.getValue();

            // Retrieve Pricing Strategy

            K2636164_PricingStrategy strategy =
                    pricingStrategies.get(category);

            if (strategy == null) {

                throw new IllegalStateException(
                        "Missing pricing strategy for: "
                                + category);
            }

            // Calculate Category Discount

            BigDecimal discount =
                    strategy.calculateDiscount(
                            subtotal);

            // Store Category Discount

            categoryDiscounts.put(
                    category, discount);

            // Update Total Discount

            totalDiscount =
                    totalDiscount.add(discount);
        }

        // Return Updated Bill Breakdown

        return new K2636164_BillBreakdown(
                previousBill.getProductTotal(),
                totalDiscount,
                previousBill.getDeliveryFee(),
                previousBill.getTaxAmount(),
                previousBill.getCategorySubtotals(),
                categoryDiscounts);
    }
}
