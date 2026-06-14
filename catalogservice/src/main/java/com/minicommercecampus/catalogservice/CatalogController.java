package com.minicommercecampus.catalogservice;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/products")
public class CatalogController {
    private final CatalogService catalogService;

    public CatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @PatchMapping("/{id}/stock/decrease")
    public Catalog decreaseStock(@Valid @RequestBody UpdateProductStockRequest request, @PathVariable UUID id) {
        return catalogService.decreaseStock(id, request.getStock());
    }   

    @PatchMapping("/{id}/stock/increase")
    public Catalog increaseStock(@Valid @RequestBody UpdateProductStockRequest request, @PathVariable UUID id) {
        return catalogService.increaseStock(id, request.getStock());
    }

    @PostMapping()
    public Catalog createProduct(@Valid @RequestBody CreateProductRequest request) {
        return catalogService.createCatalog(request);
    }
    

    @GetMapping("/{id}")
    public Catalog one(@PathVariable UUID id) {
        return catalogService.getCatalogById(id);
    }

    @GetMapping()
    public List<Catalog> all() {
        return catalogService.getCatalog();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        catalogService.deleteCatalog(id);
    }

    @PatchMapping("/{id}/stock")
    public Catalog updateStock(@Valid @RequestBody UpdateProductStockRequest request, @PathVariable UUID id) {
        return catalogService.updateStock(request, id);
    }


    @PatchMapping("/{id}/status")
    public Catalog updateStatus(@Valid @RequestBody UpdateProductStatusRequest request, @PathVariable UUID id) {
        return catalogService.updateStatus(request, id);
    }
}
