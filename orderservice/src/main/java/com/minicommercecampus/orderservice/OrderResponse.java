package com.minicommercecampus.orderservice;

import java.util.List;
import java.math.BigDecimal;

public class OrderResponse {
    private Long orderId;
    private String customerName;
    private String email;
    private List<OrderItemResponse> orderItems;
    private BigDecimal totalPrice;
    private String status;

    // Constructors, getters, and setters
    public OrderResponse() {}

    public OrderResponse(Long orderId, String customerName, String email, List<OrderItemResponse> orderItems, BigDecimal totalPrice, String status) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.email = email;
        this.orderItems = orderItems;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmail() {
        return email;
    }

    public List<OrderItemResponse> getOrderItems() {
        return orderItems;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }
}
