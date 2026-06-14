package com.minicommercecampus.catalogservice;

import java.util.UUID;

public class CatalogNotFoundException extends RuntimeException {
    public CatalogNotFoundException(UUID id) {
        super("Produk dengan ID: " + id + " tidak ditemukan");
    }

}
