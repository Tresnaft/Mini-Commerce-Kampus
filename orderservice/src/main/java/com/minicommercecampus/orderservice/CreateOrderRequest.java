package com.minicommercecampus.orderservice;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class CreateOrderRequest {
    @NotBlank(message = "Customer name is required")
    private String customerName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotEmpty(message = "Order items cannot be empty")
    @Valid
    private List<CreateOrderItemRequest> orderItems;


    // Constructors, getters, and setters
    public CreateOrderRequest() {}
    
    public CreateOrderRequest(String customerName, List<CreateOrderItemRequest> orderItems) {
        this.customerName = customerName;
        this.orderItems = orderItems;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmail() {
        return email;
    }

    public List<CreateOrderItemRequest> getOrderItems() {
        return orderItems;
    }
}
