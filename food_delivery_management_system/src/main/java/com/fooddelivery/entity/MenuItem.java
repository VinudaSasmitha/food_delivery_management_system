
package com.fooddelivery.entity;

import com.fooddelivery.enums.ItemCategory;
import java.math.BigDecimal;

public abstract class MenuItem {

    // Attributes
    private final String itemId;
    private String itemName;
    private BigDecimal itemPrice;
    private boolean available;
    private final ItemCategory itemCategory;

    // Constructor
    public MenuItem(
            String itemId,
            String itemName,
            BigDecimal itemPrice,
            boolean available,
            ItemCategory itemCategory) {

        if (itemId == null || itemId.isBlank()) {
            throw new IllegalArgumentException("Item ID cannot be empty");
        }

        if (itemCategory == null) {
            throw new IllegalArgumentException("Item category cannot be null");
        }

        this.itemId = itemId.trim();
        this.itemCategory = itemCategory;

        setItemName(itemName);
        setItemPrice(itemPrice);

        this.available = available;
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
}
