package com.fooddelivery.controller;

import io.swagger.v3.oas.annotations.Operation;
import com.fooddelivery.dto.OrderItemRequest;
import com.fooddelivery.dto.OrderRequest;
import com.fooddelivery.dto.OrderSummary;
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
    @Operation(summary = "Create a order")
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
    @Operation(summary = "List all orders")
    public List<Order> getAll() {
        return orderService.getAllOrders();
    }

    @GetMapping("/summary")
    @Operation(summary = "Order count, paid revenue and orders per status")
    public OrderSummary getSummary() {
        return orderService.getSummary();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get one order by ID")
    public Order getById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @GetMapping("/customer/{customerId}")
    @Operation(summary = "List the orders of one customer")
    public List<Order> getByCustomer(@PathVariable Long customerId) {
        return orderService.getOrdersByCustomer(customerId);
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Change the status of a order")
    public Order updateStatus(@PathVariable Long id,
                              @RequestParam OrderStatus status) {
        return orderService.updateOrderStatus(id, status);
    }

    @PostMapping("/{id}/items")
    @Operation(summary = "Add an item to an order")
    public Order addItem(@PathVariable Long id,
                         @Valid @RequestBody OrderItemRequest request) {
        return orderService.addOrderItem(id, toOrderItem(request));
    }

    @DeleteMapping("/{id}/items/{itemId}")
    @Operation(summary = "Remove an item from an order")
    public Order removeItem(@PathVariable Long id, @PathVariable Long itemId) {
        return orderService.removeOrderItem(id, itemId);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a order")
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