package com.minicommercecampus.catalogservice;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class UpdateProductStockRequest {
    @NotNull(message = "Stock tidak boleh kosong")
    @Min(value = 0, message = "Stock tidak boleh kurang dari 0")
    private Integer stock;

    public Integer getStock() {
        return stock;
    }
}
