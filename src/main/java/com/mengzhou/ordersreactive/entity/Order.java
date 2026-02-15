package com.mengzhou.ordersreactive.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;

@Table("orders")
public class Order {

    @Id
    private Long id;

    @Column("customer_name")
    private String customerName;

    @Column("customer_email")
    private String customerEmail;

    @Column("order_status")
    private String orderStatus;

    @Column("ordered_at")
    private Instant orderedAt;

    public Order() {}

    public Order(String customerName, String customerEmail, String orderStatus, Instant orderedAt) {
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.orderStatus = orderStatus;
        this.orderedAt = orderedAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    public String getOrderStatus() { return orderStatus; }
    public void setOrderStatus(String orderStatus) { this.orderStatus = orderStatus; }
    public Instant getOrderedAt() { return orderedAt; }
    public void setOrderedAt(Instant orderedAt) { this.orderedAt = orderedAt; }
}
