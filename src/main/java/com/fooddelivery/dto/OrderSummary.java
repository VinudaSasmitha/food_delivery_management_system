package com.fooddelivery.dto;

import com.fooddelivery.enums.OrderStatus;

import java.math.BigDecimal;
import java.util.Map;

public record OrderSummary(
        long totalOrders,
        BigDecimal totalRevenue,
        Map<OrderStatus, Long> ordersByStatus) {
}
