
package state;

import model.K2636164_DeliveryOrder;

public interface K2636164_OrderState {

    // ==============================
    // Get Current Order Status
    // ==============================

    String getStatus();

    // ==============================
    // Cancel Order
    // ==============================

    boolean cancelOrder(
            K2636164_DeliveryOrder order);

    // ==============================
    // Dispatch Order
    // ==============================

    boolean dispatchOrder(
            K2636164_DeliveryOrder order);

    // ==============================
    // Complete Delivery
    // ==============================

    boolean completeDelivery(
            K2636164_DeliveryOrder order);

}
