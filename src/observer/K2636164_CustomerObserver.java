
package observer;

import model.K2636164_Customer;

public class K2636164_CustomerObserver
        implements K2636164_OrderObserver {

    // ==============================
    // Attribute
    // ==============================

    private K2636164_Customer customer;

    // ==============================
    // Constructor
    // ==============================

    public K2636164_CustomerObserver(
            K2636164_Customer customer) {

        if (customer == null) {
            throw new IllegalArgumentException(
                    "Customer is required.");
        }

        this.customer = customer;
    }

    // ==============================
    // Receive Order Status Update
    // ==============================

    @Override
    public void update(String orderId, String status) {

        System.out.println();
        System.out.println("==============================");
        System.out.println("    FRESHMART NOTIFICATION");
        System.out.println("==============================");

        System.out.println("Customer : "
                + customer.getFullName());

        System.out.println("Order ID : " + orderId);

        System.out.println("Status   : " + status);

        System.out.println("Dear " + customer.getFullName()
                + ", your order status has been updated to "
                + status + ".");

        System.out.println("==============================");
        System.out.println();
    }
}
