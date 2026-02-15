package com.mengzhou.ordersreactive.repository;

import com.mengzhou.ordersreactive.entity.Order;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface OrderRepository extends ReactiveCrudRepository<Order, Long> {
}
