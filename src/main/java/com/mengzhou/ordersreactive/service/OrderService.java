package com.mengzhou.ordersreactive.service;

import com.mengzhou.ordersreactive.dto.*;
import com.mengzhou.ordersreactive.entity.Order;
import com.mengzhou.ordersreactive.entity.OrderItem;
import com.mengzhou.ordersreactive.repository.OrderItemRepository;
import com.mengzhou.ordersreactive.repository.OrderRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
    }

    public Mono<OrderResponse> createOrder(CreateOrderRequest request) {
        Instant now = Instant.now();
        Order order = new Order(
            request.customerName(),
            request.customerEmail(),
            request.orderStatus(),
            now
        );
        return orderRepository.save(order)
            .flatMap(saved -> {
                if (request.items() != null && !request.items().isEmpty()) {
                    List<Mono<OrderItem>> itemMonos = request.items().stream()
                        .map(req -> orderItemRepository.save(new OrderItem(
                            req.productName(),
                            req.quantity(),
                            req.unitPrice(),
                            saved.getId()
                        )))
                        .toList();
                    return Flux.merge(itemMonos).then(Mono.just(saved));
                }
                return Mono.just(saved);
            })
            .flatMap(this::toResponse);
    }

    public Flux<OrderResponse> getOrders() {
        return orderRepository.findAll()
            .flatMap(order -> orderItemRepository.findByOrderId(order.getId())
                .map(item -> new OrderItemResponse(
                    item.getId(),
                    item.getProductName(),
                    item.getQuantity(),
                    item.getUnitPrice()
                ))
                .collectList()
                .map(items -> new OrderResponse(
                    order.getId(),
                    order.getCustomerName(),
                    order.getCustomerEmail(),
                    order.getOrderStatus(),
                    order.getOrderedAt(),
                    items
                )));
    }

    public Mono<OrderResponse> getOrderById(Long id) {
        return orderRepository.findById(id)
            .flatMap(this::toResponse);
    }

    public Mono<Boolean> deleteOrder(Long id) {
        return orderRepository.findById(id)
            .flatMap(order -> orderRepository.delete(order).then(Mono.just(true)))
            .defaultIfEmpty(false);
    }

    private Mono<OrderResponse> toResponse(Order order) {
        return orderItemRepository.findByOrderId(order.getId())
            .map(item -> new OrderItemResponse(
                item.getId(),
                item.getProductName(),
                item.getQuantity(),
                item.getUnitPrice()
            ))
            .collectList()
            .map(items -> new OrderResponse(
                order.getId(),
                order.getCustomerName(),
                order.getCustomerEmail(),
                order.getOrderStatus(),
                order.getOrderedAt(),
                items
            ));
    }
}
