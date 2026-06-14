package com.minicommercecampus.orderservice.exception;

public class ProductUnavailableException extends RuntimeException{
    public ProductUnavailableException(String name){
        super("Produk dengan nama: " + name + " tidak tersedia.");
    }
}
