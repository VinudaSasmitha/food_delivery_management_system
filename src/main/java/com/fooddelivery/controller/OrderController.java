package com.fooddelivery.controller;

import com.fooddelivery.dto.OrderItemRequest;
import com.fooddelivery.dto.OrderRequest;
import com.fooddelivery.model.Order;
import com.fooddelivery.model.OrderItem;
import com.fooddelivery.enums.OrderStatus;
import com.fooddelivery.service.CustomerService;
import com.fooddelivery.service.MenuItemService;
import com.fooddelivery.service.OrderService;
import com.fooddelivery.service.RestaurantService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final CustomerService customerService;
    private final RestaurantService restaurantService;
    private final MenuItemService menuItemService;

    public OrderController(OrderService orderService,
                           CustomerService customerService,
                           RestaurantService restaurantService,
                           MenuItemService menuItemService) {
        this.orderService = orderService;
        this.customerService = customerService;
        this.restaurantService = restaurantService;
        this.menuItemService = menuItemService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order create(@Valid @RequestBody OrderRequest request) {
        Order order = new Order(
                request.orderId(),
                customerService.getCustomerById(request.customerId()),
                restaurantService.getRestaurantById(request.restaurantId()),
                OrderStatus.PLACED);

        request.items().forEach(item -> order.addOrderItem(toOrderItem(item)));

        return orderService.createOrder(order);
    }

    @GetMapping
    public List<Order> getAll() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order getById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @GetMapping("/customer/{customerId}")
    public List<Order> getByCustomer(@PathVariable Long customerId) {
        return orderService.getOrdersByCustomer(customerId);
    }

    @PatchMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id,
                              @RequestParam OrderStatus status) {
        return orderService.updateOrderStatus(id, status);
    }

    @PostMapping("/{id}/items")
    public Order addItem(@PathVariable Long id,
                         @Valid @RequestBody OrderItemRequest request) {
        return orderService.addOrderItem(id, toOrderItem(request));
    }

    @DeleteMapping("/{id}/items/{itemId}")
    public Order removeItem(@PathVariable Long id, @PathVariable Long itemId) {
        return orderService.removeOrderItem(id, itemId);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        orderService.deleteOrder(id);
    }

    private OrderItem toOrderItem(OrderItemRequest r) {
        return new OrderItem(r.orderItemId(),
                menuItemService.getMenuItemById(r.menuItemId()),
                r.quantity());
    }
}