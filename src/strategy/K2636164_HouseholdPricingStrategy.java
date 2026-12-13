
package strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class K2636164_HouseholdPricingStrategy
        implements K2636164_PricingStrategy {

    // ==============================
    // Pricing Constants
    // ==============================

    private static final BigDecimal DELIVERY_FEE =
            new BigDecimal("500.00");

    private static final BigDecimal MINIMUM_ORDER_VALUE =
            new BigDecimal("4000.00");

    private static final BigDecimal DISCOUNT_RATE =
            new BigDecimal("0.10");

    private static final BigDecimal TAX_RATE =
            new BigDecimal("0.10");

    // ==============================
    // Get Delivery Fee
    // ==============================

    @Override
    public BigDecimal getDeliveryFee() {

        return DELIVERY_FEE;
    }

    // ==============================
    // Get Minimum Order Value
    // ==============================

    @Override
    public BigDecimal getMinimumOrderValue() {

        return MINIMUM_ORDER_VALUE;
    }

    // ==============================
    // Calculate Discount
    // ==============================

    @Override
    public BigDecimal calculateDiscount(BigDecimal amount) {

        if (amount == null || amount.signum() < 0) {

            throw new IllegalArgumentException(
                    "Invalid discount calculation amount.");
        }

        return amount.multiply(DISCOUNT_RATE)
                .setScale(2, RoundingMode.HALF_UP);
    }

    // ==============================
    // Calculate Tax
    // ==============================

    @Override
    public BigDecimal calculateTax(BigDecimal taxableAmount) {

        if (taxableAmount == null ||
                taxableAmount.signum() < 0) {

            throw new IllegalArgumentException(
                    "Invalid taxable amount.");
        }

        return taxableAmount.multiply(TAX_RATE)
                .setScale(2, RoundingMode.HALF_UP);
    }
}
