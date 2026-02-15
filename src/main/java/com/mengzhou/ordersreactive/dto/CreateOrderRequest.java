package com.mengzhou.ordersreactive.dto;

import java.util.List;

public record CreateOrderRequest(
    String customerName,
    String customerEmail,
    String orderStatus,
    List<OrderItemRequest> items
) {}
