package com.minicommercecampus.orderservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.util.UUID;
import org.springframework.web.client.RestClient;

@Service
public class CatalogClient {

    private final RestClient restClient;

    public CatalogClient(
            RestClient.Builder builder,
            @Value("${catalog.service.url}") String catalogServiceUrl
    ) {
        this.restClient = builder
                .baseUrl(catalogServiceUrl)
                .build();
    }

    public CatalogProductResponse getProductById(UUID productId) {
        return restClient.get()
                .uri("/api/products/{id}", productId)
                .retrieve()
                .body(CatalogProductResponse.class);
    }

    public boolean isProductAvailable(UUID productId, int quantity) {
        CatalogProductResponse product = getProductById(productId);
        return product.getStock() >= quantity && "ACTIVE".equalsIgnoreCase(product.getStatus());
    }

    public void increaseStock(UUID productId, int quantity) {
        StockQuantityRequest request = new StockQuantityRequest(quantity);
        restClient.patch()
                .uri("/api/products/{id}/stock/increase", productId)
                .body(request)
                .retrieve()
                .toBodilessEntity();
    }

    public void decreaseStock(UUID productId, int quantity) {
        StockQuantityRequest request = new StockQuantityRequest(quantity);
        restClient.patch()
                .uri("/api/products/{id}/stock/decrease", productId)
                .body(request)
                .retrieve()
                .toBodilessEntity();
    }
}
