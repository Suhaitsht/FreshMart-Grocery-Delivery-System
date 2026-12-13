
package decorator;

import enums.K2636164_ProductCategory;

import model.K2636164_DeliveryOrder;
import model.K2636164_OrderItem;
import model.K2636164_BillBreakdown;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;

public class K2636164_BaseBill
        implements K2636164_BillComponent {

    // ==============================
    // Attribute
    // ==============================

    private final K2636164_DeliveryOrder order;

    // ==============================
    // Constructor
    // ==============================

    public K2636164_BaseBill(
            K2636164_DeliveryOrder order) {

        if (order == null) {

            throw new IllegalArgumentException(
                    "Delivery order is required.");
        }

        this.order = order;
    }

    // ==============================
    // Calculate Base Bill
    // ==============================

    @Override
    public K2636164_BillBreakdown calculate() {
        // Calculate Original Product Total
        BigDecimal productTotal =
                order.calculateProductTotal();

        // Initialize Category Subtotals

        Map<K2636164_ProductCategory, BigDecimal>
                categorySubtotals =
                new EnumMap<>(
                        K2636164_ProductCategory.class);

        // Calculate Category-wise Subtotals

        for (K2636164_OrderItem item
                : order.getItems()) {

            K2636164_ProductCategory category =
                    item.getCategory();

            BigDecimal subtotal =
                    item.calculateSubtotal();

            categorySubtotals.merge(
                    category,
                    subtotal,
                    BigDecimal::add);
        }

        // Initialize Category Discounts

        Map<K2636164_ProductCategory, BigDecimal>
                categoryDiscounts =
                new EnumMap<>(
                        K2636164_ProductCategory.class);

        // Return Initial Bill Breakdown

        return new K2636164_BillBreakdown(
                productTotal,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                categorySubtotals,
                categoryDiscounts);
    }
}
