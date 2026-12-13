
package strategy;

import java.math.BigDecimal;

public interface K2636164_PricingStrategy {

    // ==============================
    // Get Delivery Fee
    // ==============================

    BigDecimal getDeliveryFee();

    // ==============================
    // Get Minimum Order Value
    // ==============================

    BigDecimal getMinimumOrderValue();

    // ==============================
    // Calculate Discount
    // ==============================

    BigDecimal calculateDiscount(BigDecimal amount);

    // ==============================
    // Calculate Tax
    // ==============================

    BigDecimal calculateTax(BigDecimal taxableAmount);

}
