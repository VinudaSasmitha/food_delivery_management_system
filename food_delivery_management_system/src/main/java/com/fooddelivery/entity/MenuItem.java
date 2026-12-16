
package com.fooddelivery.entity;

import java.math.BigDecimal;

public abstract class MenuItem {

    // Attributes
    private final String itemId;
    private String itemName;
    private BigDecimal itemPrice;
    private boolean available;
    private ItemCategory itemCategory;

    // Constructor
    public MenuItem(String itemId,
                    String itemName,
                    BigDecimal itemPrice,
                    boolean available,
                    ItemCategory itemCategory) {

        if (itemId == null || itemId.isBlank()) {
            throw new IllegalArgumentException("Item ID cannot be empty");
        }

        this.itemId = itemId.trim();

        setItemName(itemName);
        setItemPrice(itemPrice);

        this.available = available;

        if (itemCategory == null) {
            throw new IllegalArgumentException("Item category cannot be null");
        }

        this.itemCategory = itemCategory;
    }

    // Getters
    public String getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public BigDecimal getItemPrice() {
        return itemPrice;
    }

    public boolean isAvailable() {
        return available;
    }

    public ItemCategory getItemCategory() {
        return itemCategory;
    }

    // Setters with validation
    public void setItemName(String itemName) {

        if (itemName == null || itemName.isBlank()) {
            throw new IllegalArgumentException("Item name cannot be empty");
        }

        this.itemName = itemName.trim();
    }

    public void setItemPrice(BigDecimal itemPrice) {

        if (itemPrice == null ||
                itemPrice.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException("Invalid item price");
        }

        this.itemPrice = itemPrice;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Availability methods
    public void makeAvailable() {
        this.available = true;
    }

    public void makeUnavailable() {
        this.available = false;
    }

    // Display item information
    public void displayItemDetails() {

        System.out.println("===== Menu Item Details =====");
        System.out.println("Item ID: " + itemId);
        System.out.println("Item Name: " + itemName);
        System.out.println("Item Price: " + itemPrice);
        System.out.println("Availability: " + (available ? "Available" : "Unavailable"));
        System.out.println("Category: " + itemCategory);
        System.out.println("=============================");
    }
}
