package com.fooddelivery.config;

import com.fooddelivery.enums.OrderStatus;
import com.fooddelivery.model.*;
import com.fooddelivery.repository.*;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

/** Loads deterministic demonstration records into the in-memory repositories. */
@Configuration
public class SampleDataConfig {
    @Bean
    ApplicationRunner loadSampleData(RestaurantRepository restaurants,
                                     CustomerRepository customers,
                                     CourierRepository couriers,
                                     MenuItemRepository menuItems,
                                     OrderRepository orders) {
        return args -> {
            if (!restaurants.findAll().isEmpty()) return;

            for (long i = 1; i <= 5; i++) {
                Restaurant restaurant = new Restaurant(i, "Vinuda  Restaurant " + i,
                        "No. " + i + ", Main Street, Colombo", "+94382291496" + i,
                        "restaurant" + i + "@example.com", true);
                restaurants.save(restaurant);

                Customer customer = new Customer(i, "Sasmitha" + i, "Edirisooriya",
                        "sasmitha" + i + "@gmail.com", "+94779765310" + i,
                        "No. " + i + ", Colombo");
                customers.save(customer);

                Courier courier = new Courier(i, "Courier " + i,
                        "+9476744061" + i, "courier" + i + "@example.com",
                        "WP " + ("ABC" + i));
                couriers.save(courier);

                MenuItem item = new FoodItem("FOOD" + i, "Sample Rice Meal " + i,
                        new BigDecimal("850.00").add(BigDecimal.valueOf(i * 50)),
                        true, restaurant);
                menuItems.save(item);

                Order order = new Order(i, customer, restaurant, OrderStatus.PLACED);
                order.addOrderItem(new OrderItem(i, item, 1));
                orders.save(order);
            }
        };
    }
}
