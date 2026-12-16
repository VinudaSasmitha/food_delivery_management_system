
package com.fooddelivery.entity;

import com.fooddelivery.enums.ItemCategory;
import java.math.BigDecimal;

public class DrinkItem extends MenuItem {

    public DrinkItem(
            String itemId,
            String itemName,
            BigDecimal itemPrice,
            boolean available) {

        super(
                itemId,
                itemName,
                itemPrice,
                available,
                ItemCategory.DRINK
        );
    }
}
