package com.minicommercecampus.catalogservice;

import java.util.UUID;

public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(UUID id) {
        super("Stock produk dengan ID: " + id + " tidak mencukupi untuk melakukan pembelian");
    }

}
