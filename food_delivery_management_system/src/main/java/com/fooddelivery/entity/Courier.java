package com.fooddelivery.entity;

public class Courier {

    private final Long courierId;
    private String courierName;
    private String phoneNumber;
    private String email;
    private String vehicleNumber;
    private boolean available;

    public Courier(Long courierId, String courierName,
                   String phoneNumber, String email,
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

    public void setCourierName(String courierName) {
        if (courierName == null || courierName.isBlank()) {
            throw new IllegalArgumentException("Courier name cannot be empty");
        }
        this.courierName = courierName.trim();
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null ||
                !phoneNumber.matches("\\+?[0-9]{10,15}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        if (email == null ||
                !email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Invalid email address");
        }
        this.email = email.trim();
    }

    public void setVehicleNumber(String vehicleNumber) {
        if (vehicleNumber == null || vehicleNumber.isBlank()) {
            throw new IllegalArgumentException("Vehicle number cannot be empty");
        }
        this.vehicleNumber = vehicleNumber.trim();
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void makeAvailable() {
        this.available = true;
    }

    public void makeUnavailable() {
        this.available = false;
    }
}