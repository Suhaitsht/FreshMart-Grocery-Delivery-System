
package service;

import model.K2636164_Customer;

import java.util.LinkedHashMap;
import java.util.Map;

public class K2636164_CustomerService {

    // ==============================
    // Attribute
    // ==============================

    private final Map<String, K2636164_Customer>
            customers;

    // ==============================
    // Constructor
    // ==============================

    public K2636164_CustomerService() {

        this.customers = new LinkedHashMap<>();
    }

    // ==============================
    // Register Customer
    // ==============================

    public boolean registerCustomer(
            K2636164_Customer customer) {

        // Validate Customer Details

        if (!validateCustomer(customer)) {

            return false;
        }

        String nic = customer.getNic();

        // Check Duplicate NIC

        if (customers.containsKey(nic)) {

            return false;
        }

        // Register Customer

        customers.put(nic, customer);

        return true;
    }

    // ==============================
    // Find Customer by NIC
    // ==============================

    public K2636164_Customer findCustomerByNic(
            String nic) {

        if (nic == null || nic.isBlank()) {

            return null;
        }

        return customers.get(nic);
    }

    // ==============================
    // Update Customer
    // ==============================

    public boolean updateCustomer(
            K2636164_Customer customer) {

        // Validate Updated Details

        if (!validateCustomer(customer)) {

            return false;
        }

        // Find Existing Customer

        K2636164_Customer existingCustomer =
                findCustomerByNic(
                        customer.getNic());

        if (existingCustomer == null) {

            return false;
        }

        // Update Existing Customer Details

        existingCustomer.updateDetails(
                customer.getFullName(),
                customer.getContactNumber(),
                customer.getDeliveryAddress(),
                customer.getEmailAddress());

        return true;
    }

    // ==============================
    // Validate Customer
    // ==============================

    private boolean validateCustomer(
            K2636164_Customer customer) {

        if (customer == null) {

            return false;
        }

        if (customer.getNic() == null ||
                customer.getNic().isBlank()) {

            return false;
        }

        if (customer.getFullName() == null ||
                customer.getFullName().isBlank()) {

            return false;
        }

        if (customer.getContactNumber() == null ||
                customer.getContactNumber().isBlank()) {

            return false;
        }

        if (customer.getDeliveryAddress() == null ||
                customer.getDeliveryAddress().isBlank()) {

            return false;
        }

        if (customer.getEmailAddress() == null ||
                customer.getEmailAddress().isBlank()) {

            return false;
        }

        // Validate Email Format

        return customer.getEmailAddress().matches(
                "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    }
}
