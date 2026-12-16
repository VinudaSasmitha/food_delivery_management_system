
package com.fooddelivery.entity;

import com.fooddelivery.enums.ItemCategory;
import java.math.BigDecimal;

public class FoodItem extends MenuItem {

    public FoodItem(
            String itemId,
            String itemName,
            BigDecimal itemPrice,
            boolean available) {

        super(
                itemId,
                itemName,
                itemPrice,
                available,
                ItemCategory.FOOD
        );
    }
}
