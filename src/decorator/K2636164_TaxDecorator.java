
package decorator;

import enums.K2636164_ProductCategory;
import strategy.K2636164_PricingStrategy;

import model.K2636164_BillBreakdown;

import java.math.BigDecimal;
import java.util.Map;

public class K2636164_TaxDecorator
        extends K2636164_BillDecorator {

    // ==============================
    // Attribute
    // ==============================

    private final Map<K2636164_ProductCategory,
            K2636164_PricingStrategy> pricingStrategies;

    // ==============================
    // Constructor
    // ==============================

    public K2636164_TaxDecorator(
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
    // Calculate Tax
    // ==============================

    @Override
    public K2636164_BillBreakdown calculate() {

        // Get Previous Billing Result

        K2636164_BillBreakdown previousBill =
                component.calculate();

        // Initialize Total Tax

        BigDecimal totalTax = BigDecimal.ZERO;

        // Calculate Category-wise Taxes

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

            // Retrieve Category Discount

            BigDecimal discount =
                    previousBill.getCategoryDiscounts()
                            .getOrDefault(
                                    category,
                                    BigDecimal.ZERO);

            // Retrieve Category Delivery Fee

            BigDecimal deliveryFee =
                    strategy.getDeliveryFee();

            // Calculate Taxable Amount

            BigDecimal taxableAmount =
                    subtotal.subtract(discount)
                            .add(deliveryFee);

            // Calculate Category Tax

            BigDecimal tax =
                    strategy.calculateTax(
                            taxableAmount);

            // Update Total Tax

            totalTax = totalTax.add(tax);
        }

        // Return Complete Bill Breakdown

        return new K2636164_BillBreakdown(
                previousBill.getProductTotal(),
                previousBill.getDiscountAmount(),
                previousBill.getDeliveryFee(),
                totalTax,
                previousBill.getCategorySubtotals(),
                previousBill.getCategoryDiscounts());
    }
}
