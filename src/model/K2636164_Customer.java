
package model;

public class K2636164_Customer {

    // ==============================
    // Attributes
    // ==============================

    private String nic;
    private String fullName;
    private String contactNumber;
    private String deliveryAddress;
    private String emailAddress;

    // ==============================
    // Constructor
    // ==============================

    public K2636164_Customer(
            String nic,
            String fullName,
            String contactNumber,
            String deliveryAddress,
            String emailAddress) {

        if (nic == null || nic.isBlank()) {
            throw new IllegalArgumentException(
                    "Customer NIC is required.");
        }

        this.nic = nic;

        updateDetails(
                fullName,
                contactNumber,
                deliveryAddress,
                emailAddress);
    }

    // ==============================
    // Getter Methods
    // ==============================

    public String getNic() {
        return nic;
    }

    public String getFullName() {
        return fullName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    // ==============================
    // Update Customer Details
    // ==============================

    public void updateDetails(
            String fullName,
            String contactNumber,
            String deliveryAddress,
            String emailAddress) {

        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException(
                    "Customer name is required.");
        }

        if (contactNumber == null ||
                contactNumber.isBlank()) {

            throw new IllegalArgumentException(
                    "Contact number is required.");
        }

        if (deliveryAddress == null ||
                deliveryAddress.isBlank()) {

            throw new IllegalArgumentException(
                    "Delivery address is required.");
        }

        if (emailAddress == null ||
                emailAddress.isBlank()) {

            throw new IllegalArgumentException(
                    "Email address is required.");
        }

        if (!emailAddress.matches(
                "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            throw new IllegalArgumentException(
                    "Invalid email address.");
        }

        this.fullName = fullName;
        this.contactNumber = contactNumber;
        this.deliveryAddress = deliveryAddress;
        this.emailAddress = emailAddress;
    }
}
