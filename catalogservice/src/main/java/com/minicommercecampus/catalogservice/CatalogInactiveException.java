package com.minicommercecampus.catalogservice;

import java.util.UUID;

public class CatalogInactiveException extends RuntimeException {
    public CatalogInactiveException(UUID id) {
        super("Produk dengan ID: " + id + " inaktif dan tidak dapat dibeli");
    }
}
