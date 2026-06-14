package com.minicommercecampus.orderservice;

import java.math.BigDecimal;
import java.util.UUID;

public class CatalogProductResponse {

    private UUID id;
    private String name;
    private BigDecimal price;
    private Integer stock;
    private String status;

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getStock() {
        return stock;
    }

    public String getStatus() {
        return status;
    }
}