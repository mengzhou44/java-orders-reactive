package com.mengzhou.ordersreactive.dto;

import java.time.Instant;
import java.util.List;

public record OrderResponse(
    Long id,
    String customerName,
    String customerEmail,
    String orderStatus,
    Instant orderedAt,
    List<OrderItemResponse> items
) {}
