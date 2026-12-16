
package com.fooddelivery.entity;

import com.fooddelivery.enums.ItemCategory;
import java.math.BigDecimal;

public class DessertItem extends MenuItem {

    public DessertItem(
            String itemId,
            String itemName,
            BigDecimal itemPrice,
            boolean available) {

        super(
                itemId,
                itemName,
                itemPrice,
                available,
                ItemCategory.DESSERT
        );
    }
}
