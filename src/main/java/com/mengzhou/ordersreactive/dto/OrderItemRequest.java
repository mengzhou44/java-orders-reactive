package com.mengzhou.ordersreactive.dto;

import java.math.BigDecimal;

public record OrderItemRequest(
    String productName,
    Integer quantity,
    BigDecimal unitPrice
) {}
