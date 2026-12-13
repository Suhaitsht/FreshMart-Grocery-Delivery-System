
package state;

import model.K2636164_DeliveryOrder;

public class K2636164_OutForDeliveryState
        implements K2636164_OrderState {

    // ==============================
    // Get Current Status
    // ==============================

    @Override
    public String getStatus() {

        return "Out for Delivery";
    }

    // ==============================
    // Cancel Order
    // ==============================

    @Override
    public boolean cancelOrder(
            K2636164_DeliveryOrder order) {

        return false;
    }

    // ==============================
    // Dispatch Order
    // ==============================

    @Override
    public boolean dispatchOrder(
            K2636164_DeliveryOrder order) {

        return false;
    }

    // ==============================
    // Complete Delivery
    // ==============================

    @Override
    public boolean completeDelivery(
            K2636164_DeliveryOrder order) {

        order.transitionTo(
                new K2636164_DeliveredState());

        return true;
    }
}
