
package com.fooddelivery.entity;

public class Restaurant {

    private final Long restaurantId;
    private String restaurantName;
    private String address;
    private String phoneNumber;
    private String email;
    private boolean available;

    // Constructor
    public Restaurant(Long restaurantId, String restaurantName, String address, String phoneNumber, String email, boolean available) {

        if (restaurantId == null || restaurantId <= 0) {
            throw new IllegalArgumentException("Invalid restaurant ID");
        }

        this.restaurantId = restaurantId;
        setRestaurantName(restaurantName);
        setAddress(address);
        setPhoneNumber(phoneNumber);
        setEmail(email);
        this.available = available;
    }

    // Getters
    public Long getRestaurantId() {
        return restaurantId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public boolean isAvailable() {
        return available;
    }

    // Setters with validation
    public void setRestaurantName(String restaurantName) {
        if (restaurantName == null || restaurantName.trim().isEmpty()) {
            throw new IllegalArgumentException("Restaurant name cannot be empty");
        }
        this.restaurantName = restaurantName;
    }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Address cannot be empty");
        }
        this.address = address;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || !phoneNumber.matches("\\+?[0-9]{10,15}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        if (email == null ||
                !email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Invalid email address");
        }
        this.email = email;
    }

    // Business methods
    public void openRestaurant() {
        this.available = true;
    }

    public void closeRestaurant() {
        this.available = false;
    }

    // Display restaurant information
    public void displayRestaurantInformation() {

        System.out.println("===== Restaurant Information =====");
        System.out.println("Restaurant ID: " + restaurantId);
        System.out.println("Restaurant Name: " + restaurantName);
        System.out.println("Address: " + address);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Email: " + email);
        System.out.println("Availability: " + (available ? "Open" : "Closed"));
        System.out.println("==================================");
    }
}
