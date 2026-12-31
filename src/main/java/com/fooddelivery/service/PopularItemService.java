package com.fooddelivery.service;

import com.fooddelivery.dto.PopularItem;
import com.fooddelivery.enums.OrderStatus;
import com.fooddelivery.model.OrderItem;
import com.fooddelivery.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PopularItemService {

    private final OrderRepository orderRepository;

    public PopularItemService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Best selling menu items; cancelled orders are not counted
    public List<PopularItem> getPopularItems(int limit) {
        if (limit <= 0) {
            throw new IllegalArgumentException("Limit must be positive");
        }

        return orderRepository.findAll().stream()
                .filter(order -> order.getOrderStatus() != OrderStatus.CANCELLED)
                .flatMap(order -> order.getOrderItems().stream())
                .collect(Collectors.groupingBy(item -> item.getMenuItem().getItemId()))
                .values().stream()
                .map(this::toPopularItem)
                .sorted(Comparator.comparingLong(PopularItem::quantitySold).reversed()
                        .thenComparing(PopularItem::itemId))
                .limit(limit)
                .toList();
    }

    private PopularItem toPopularItem(List<OrderItem> sales) {
        long quantity = sales.stream().mapToLong(OrderItem::getQuantity).sum();

        return new PopularItem(sales.get(0).getMenuItem().getItemId(),
                sales.get(0).getMenuItem().getItemName(), quantity);
    }
}
