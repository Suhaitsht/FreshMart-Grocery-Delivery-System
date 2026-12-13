
package model;

import observer.K2636164_OrderObserver;
import observer.K2636164_OrderSubject;

import state.K2636164_OrderState;
import state.K2636164_PlacedState;
import state.K2636164_OutForDeliveryState;
import state.K2636164_DeliveredState;
import state.K2636164_CancelledState;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class K2636164_DeliveryOrder
        implements K2636164_OrderSubject {

    // ==============================
    // Attributes
    // ==============================

    private final String orderId;

    private final K2636164_Customer customer;

    private final List<K2636164_OrderItem> items;

    private final LocalDate orderDate;

    private final LocalDate deliveryDate;

    private final String deliveryTimeSlot;

    private K2636164_OrderState currentState;

    private final List<K2636164_OrderObserver> observers;

    // ==============================
    // Constructor
    // ==============================

    public K2636164_DeliveryOrder(
            String orderId,
            K2636164_Customer customer,
            List<K2636164_OrderItem> items,
            LocalDate deliveryDate,
            String deliveryTimeSlot) {

        if (orderId == null || orderId.isBlank()) {

            throw new IllegalArgumentException(
                    "Order ID is required.");
        }

        if (customer == null) {

            throw new IllegalArgumentException(
                    "Customer is required.");
        }

        if (items == null || items.isEmpty()) {

            throw new IllegalArgumentException(
                    "Order must contain at least one product.");
        }

        if (items.stream().anyMatch(item -> item == null)) {

            throw new IllegalArgumentException(
                    "Order items cannot contain null values.");
        }

        LocalDate today = LocalDate.now();

        if (deliveryDate == null ||
                !deliveryDate.isAfter(today)) {

            throw new IllegalArgumentException(
                    "Delivery date must be after today.");
        }

        if (deliveryTimeSlot == null ||
                deliveryTimeSlot.isBlank()) {

            throw new IllegalArgumentException(
                    "Delivery time slot is required.");
        }

        // Initialize Order Details

        this.orderId = orderId;

        this.customer = customer;

        this.items = List.copyOf(items);

        this.orderDate = today;

        this.deliveryDate = deliveryDate;

        this.deliveryTimeSlot = deliveryTimeSlot;

        // Initialize State Pattern

        this.currentState =
                new K2636164_PlacedState();

        // Initialize Observer Pattern

        this.observers = new ArrayList<>();
    }

    // ==============================
    // Getter Methods
    // ==============================

    public String getOrderId() {

        return orderId;
    }

    public K2636164_Customer getCustomer() {

        return customer;
    }

    public List<K2636164_OrderItem> getItems() {

        return items;
    }

    public LocalDate getDeliveryDate() {

        return deliveryDate;
    }

    public String getDeliveryTimeSlot() {

        return deliveryTimeSlot;
    }

    // ==============================
    // Calculate Product Total
    // ==============================

    public BigDecimal calculateProductTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for (K2636164_OrderItem item : items) {

            total = total.add(
                    item.calculateSubtotal());
        }

        return total;
    }

    // ==============================
    // Get Current Order Status
    // ==============================

    public String getStatus() {

        return currentState.getStatus();
    }

    // ==============================
    // State Pattern Operations
    // ==============================

    public boolean cancelOrder() {

        return currentState.cancelOrder(this);
    }

    public boolean dispatchOrder() {

        return currentState.dispatchOrder(this);
    }

    public boolean completeDelivery() {

        return currentState.completeDelivery(this);
    }

    // ==============================
    // Change Order State
    // ==============================

    public void transitionTo(
            K2636164_OrderState state) {

        if (state == null) {

            throw new IllegalArgumentException(
                    "Order state is required.");
        }

        // Validate allowed state transitions

        boolean validTransition =

                (currentState.getClass()
                        == K2636164_PlacedState.class
                        &&
                        (state.getClass()
                                == K2636164_CancelledState.class
                                ||
                                state.getClass()
                                        == K2636164_OutForDeliveryState.class))

                        ||

                        (currentState.getClass()
                                == K2636164_OutForDeliveryState.class
                                &&
                                state.getClass()
                                        == K2636164_DeliveredState.class);

        if (!validTransition) {

            throw new IllegalStateException(
                    "Invalid order state transition from "
                            + getStatus()
                            + " to "
                            + state.getStatus());
        }

        // Update the current state

        this.currentState = state;

        // Notify registered observers

        notifyObservers();
    }

    // ==============================
    // Observer Pattern Operations
    // ==============================

    @Override
    public void attach(
            K2636164_OrderObserver observer) {

        if (observer == null) {

            throw new IllegalArgumentException(
                    "Observer is required.");
        }

        if (!observers.contains(observer)) {

            observers.add(observer);
        }
    }

    @Override
    public void detach(
            K2636164_OrderObserver observer) {

        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {

        String status = getStatus();

        for (K2636164_OrderObserver observer
                : List.copyOf(observers)) {

            observer.update(orderId, status);
        }
    }
}
