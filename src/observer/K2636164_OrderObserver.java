
package observer;

public interface K2636164_OrderObserver {

    // ==============================
    // Receive Order Status Updates
    // ==============================

    void update(String orderId, String status);

}
