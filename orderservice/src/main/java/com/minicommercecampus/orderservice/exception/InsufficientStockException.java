package com.minicommercecampus.orderservice.exception;


public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String name) {
        super("Stock produk dengan nama: " + name + " tidak mencukupi untuk melakukan pembelian");
    }

}

