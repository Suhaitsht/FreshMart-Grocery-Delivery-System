
package state;

import model.K2636164_DeliveryOrder;

public class K2636164_PlacedState
        implements K2636164_OrderState {

    // ==============================
    // Get Current Status
    // ==============================

    @Override
    public String getStatus() {

        return "Placed";
    }

    // ==============================
    // Cancel Order
    // ==============================

    @Override
    public boolean cancelOrder(
            K2636164_DeliveryOrder order) {

        order.transitionTo(
                new K2636164_CancelledState());

        return true;
    }

    // ==============================
    // Dispatch Order
    // ==============================

    @Override
    public boolean dispatchOrder(
            K2636164_DeliveryOrder order) {

        order.transitionTo(
                new K2636164_OutForDeliveryState());

        return true;
    }

    // ==============================
    // Complete Delivery
    // ==============================

    @Override
    public boolean completeDelivery(
            K2636164_DeliveryOrder order) {

        return false;
    }
}
