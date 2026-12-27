
package com.fooddelivery.entity;

import com.fooddelivery.enums.ItemCategory;
import java.math.BigDecimal;

public abstract class MenuItem {

    private final String itemId;
    private final ItemCategory itemCategory;
    private final Restaurant restaurant;

    private String itemName;
    private BigDecimal itemPrice;
    private boolean available;

    public MenuItem(
            String itemId,
            String itemName,
            BigDecimal itemPrice,
            boolean available,
            ItemCategory itemCategory,
            Restaurant restaurant) {

        if (itemId == null || itemId.isBlank())
            throw new IllegalArgumentException("Invalid item ID");

        if (itemCategory == null)
            throw new IllegalArgumentException("Category cannot be null");

        if (restaurant == null)
            throw new IllegalArgumentException("Restaurant cannot be null");

        this.itemId = itemId.trim();
        this.itemCategory = itemCategory;
        this.restaurant = restaurant;

        setItemName(itemName);
        setItemPrice(itemPrice);
        this.available = available;
    }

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

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setItemName(String itemName) {
        if (itemName == null || itemName.isBlank())
            throw new IllegalArgumentException("Invalid item name");

        this.itemName = itemName.trim();
    }

    public void setItemPrice(BigDecimal itemPrice) {
        if (itemPrice == null ||
                itemPrice.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Invalid item price");

        this.itemPrice = itemPrice;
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
