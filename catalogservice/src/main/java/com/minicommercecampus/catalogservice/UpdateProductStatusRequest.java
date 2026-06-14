package com.minicommercecampus.catalogservice;

import jakarta.validation.constraints.NotNull;

public class UpdateProductStatusRequest {
    @NotNull(message = "Status tidak boleh kosong")
    private Catalog.Status status;

    public Catalog.Status getStatus() {
        return status;
    }
}
