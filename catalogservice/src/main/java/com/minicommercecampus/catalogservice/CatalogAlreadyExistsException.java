package com.minicommercecampus.catalogservice;

public class CatalogAlreadyExistsException extends RuntimeException {
    public CatalogAlreadyExistsException(String sku) {
        super("Produk dengan SKU: " + sku + " sudah ada dalam katalog");
    }
}
