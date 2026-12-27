
package com.fooddelivery.entity;

public class Courier {

    // Attributes
    private final Long courierId;
    private String courierName;
    private String phoneNumber;
    private String email;
    private String vehicleNumber;
    private boolean available;

    // Constructor
    public Courier(
            Long courierId,
            String courierName,
            String phoneNumber,
            String email,
            String vehicleNumber) {

        if (courierId == null || courierId <= 0) {
            throw new IllegalArgumentException("Invalid courier ID");
        }

        this.courierId = courierId;

        setCourierName(courierName);
        setPhoneNumber(phoneNumber);
        setEmail(email);
        setVehicleNumber(vehicleNumber);

        this.available = true;
    }

    // Getters
    public Long getCourierId() {
        return courierId;
    }

    public String getCourierName() {
        return courierName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public boolean isAvailable() {
        return available;
    }

    // Setters with validation
    public void setCourierName(String courierName) {

        if (courierName == null || courierName.isBlank()) {
            throw new IllegalArgumentException("Invalid courier name");
        }

        this.courierName = courierName.trim();
    }

    public void setPhoneNumber(String phoneNumber) {

        if (phoneNumber == null ||
                !phoneNumber.matches("\\+?[0-9]{10,15}")) {

            throw new IllegalArgumentException("Invalid phone number");
        }

        this.phoneNumber = phoneNumber.trim();
    }

    public void setEmail(String email) {

        if (email == null ||
                !email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            throw new IllegalArgumentException("Invalid email");
        }

        this.email = email.trim();
    }

    public void setVehicleNumber(String vehicleNumber) {

        if (vehicleNumber == null || vehicleNumber.isBlank()) {
            throw new IllegalArgumentException("Invalid vehicle number");
        }

        this.vehicleNumber = vehicleNumber.trim();
    }

    // Delivery availability methods
    public void assignDelivery() {

        if (!available) {
            throw new IllegalStateException(
                    "Courier already has an active delivery");
        }

        available = false;
    }

    public void completeDelivery() {

        if (available) {
            throw new IllegalStateException(
                    "Courier has no active delivery");
        }

        available = true;
    }

    public void makeUnavailable() {

        if (!available) {
            throw new IllegalStateException(
                    "Courier is already unavailable");
        }

        available = false;
    }
}
