package com.fooddelivery.model;

import com.fooddelivery.enums.OrderStatus;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {
    private Restaurant restaurant() { return new Restaurant(1L,"Demo","Colombo","0712345678","demo@example.com",true); }
    private Customer customer() { return new Customer(1L,"Test","User","test@example.com","0771234567","Colombo"); }
    private FoodItem item() { return new FoodItem("F1","Rice",new BigDecimal("500"),true,restaurant()); }

    @Test void createsOrderWithPlacedStatus() { assertEquals(OrderStatus.PLACED,new Order(1L,customer(),restaurant(),OrderStatus.PLACED).getOrderStatus()); }
    @Test void addsOrderItemAndCalculatesTotal() {
        Order order=new Order(1L,customer(),restaurant(),OrderStatus.PLACED);
        order.addOrderItem(new OrderItem(1L,item(),2));
        assertEquals(new BigDecimal("1000"),order.calculateTotalAmount());
    }
    @Test void rejectsItemsFromAnotherRestaurant() {
        Order order=new Order(1L,customer(),restaurant(),OrderStatus.PLACED);
        Restaurant other=new Restaurant(2L,"Other","Kandy","0812345678","other@example.com",true);
        assertThrows(IllegalArgumentException.class,()->order.addOrderItem(new OrderItem(1L,new FoodItem("F2","Rice",new BigDecimal("500"),true,other),1)));
    }
    @Test void rejectsEmptyOrderValidation() {
        Order order=new Order(1L,customer(),restaurant(),OrderStatus.PLACED);
        assertThrows(IllegalStateException.class,order::validateOrder);
    }
    @Test void removesOrderItem() {
        Order order=new Order(1L,customer(),restaurant(),OrderStatus.PLACED);
        order.addOrderItem(new OrderItem(1L,item(),1));
        order.removeOrderItem(1L);
        assertEquals(0,order.getOrderItems().size());
    }
}
