package com.minicommercecampus.orderservice;

public class StockQuantityRequest {
    private Integer stock;

    public StockQuantityRequest(Integer quantity) {
        this.stock = quantity;
    }

    public Integer getStock() {
        return stock;
    }
}