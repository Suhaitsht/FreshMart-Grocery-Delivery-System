
package observer;

public interface K2636164_OrderSubject {

    // ==============================
    // Register Observer
    // ==============================

    void attach(K2636164_OrderObserver observer);

    // ==============================
    // Remove Observer
    // ==============================

    void detach(K2636164_OrderObserver observer);

    // ==============================
    // Notify Registered Observers
    // ==============================

    void notifyObservers();

}
