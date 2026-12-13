
package decorator;

import enums.K2636164_ProductCategory;
import model.K2636164_BillBreakdown;
import strategy.K2636164_PricingStrategy;

import java.math.BigDecimal;
import java.util.Map;

public class K2636164_DeliveryFeeDecorator
        extends K2636164_BillDecorator {

    // ==============================
    // Attribute
    // ==============================

    private final Map<K2636164_ProductCategory,
            K2636164_PricingStrategy> pricingStrategies;

    // ==============================
    // Constructor
    // ==============================

    public K2636164_DeliveryFeeDecorator(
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
    // Calculate Delivery Fee
    // ==============================
    @Override
    public K2636164_BillBreakdown calculate() {

        // Get Previous Billing Result

        K2636164_BillBreakdown previousBill =
                component.calculate();

        // Initialize Total Delivery Fee

        BigDecimal totalDeliveryFee =
                BigDecimal.ZERO;

        // Calculate Category-wise Delivery Fees

        for (K2636164_ProductCategory category
                : previousBill.getCategorySubtotals()
                .keySet()) {

            // Retrieve Pricing Strategy

            K2636164_PricingStrategy strategy =
                    pricingStrategies.get(category);

            if (strategy == null) {

                throw new IllegalStateException(
                        "Missing pricing strategy for: "
                                + category);
            }

            // Retrieve Category Delivery Fee

            BigDecimal deliveryFee =
                    strategy.getDeliveryFee();

            // Update Total Delivery Fee

            totalDeliveryFee =
                    totalDeliveryFee.add(deliveryFee);
        }

        // Return Updated Bill Breakdown

        return new K2636164_BillBreakdown(
                previousBill.getProductTotal(),
                previousBill.getDiscountAmount(),
                totalDeliveryFee,
                previousBill.getTaxAmount(),
                previousBill.getCategorySubtotals(),
                previousBill.getCategoryDiscounts());
    }

}
