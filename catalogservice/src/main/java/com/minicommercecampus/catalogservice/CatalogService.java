package com.minicommercecampus.catalogservice;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class CatalogService {
    private final CatalogRepository catalogRepository;

    public CatalogService(CatalogRepository catalogRepository) {
        this.catalogRepository = catalogRepository;
    }

    public Catalog createCatalog(CreateProductRequest request) {
        if (catalogRepository.existsBySku(request.getSku())) {
            throw new CatalogAlreadyExistsException(request.getSku());
        }
        Catalog catalog = new Catalog(
            request.getSku(), 
            request.getName(), 
            request.getPrice(), 
            request.getStock());
        return catalogRepository.save(catalog);
    }

    public List<Catalog> getCatalog() {
        return catalogRepository.findAll();
    }

    public Catalog getCatalogById(UUID id) {
        return catalogRepository.findById(id)
                .orElseThrow(() -> new CatalogNotFoundException(id));
    }

    public void deleteCatalog(UUID id) {
        if (!catalogRepository.existsById(id)) {
            throw new CatalogNotFoundException(id);
        }
        catalogRepository.deleteById(id);
    }

    public Catalog updateStock(UpdateProductStockRequest request, UUID id) {
        return catalogRepository.findById(id)
                .map(catalog -> {
                    catalog.setStock(request.getStock());
                    return catalogRepository.save(catalog);
                })
                .orElseThrow(() -> new CatalogNotFoundException(id));
    }

    public Catalog updateStatus(UpdateProductStatusRequest request, UUID id) {
        return catalogRepository.findById(id)
                .map(catalog -> {
                    catalog.setStatus(request.getStatus());
                    return catalogRepository.save(catalog);
                })
                .orElseThrow(() -> new CatalogNotFoundException(id));
    }

    @Transactional
    public Catalog decreaseStock(UUID id, int quantity) {
        Catalog catalog = catalogRepository.findById(id)
                .orElseThrow(() -> new CatalogNotFoundException(id));
        
        if (catalog.getStatus().name() == "INACTIVE") {
            throw new CatalogInactiveException(id);
        }

        if (catalog.getStock() < quantity) {
            throw new InsufficientStockException(id);
        }

        catalog.setStock(catalog.getStock() - quantity);
        return catalogRepository.save(catalog);
    }

    @Transactional
    public Catalog increaseStock(UUID id, int quantity) {
        Catalog catalog = catalogRepository.findById(id)
                .orElseThrow(() -> new CatalogNotFoundException(id));
        
        if (catalog.getStatus().name() == "INACTIVE") {
            throw new CatalogInactiveException(id);
        }

        catalog.setStock(catalog.getStock() + quantity);
        return catalogRepository.save(catalog);
    }
}
