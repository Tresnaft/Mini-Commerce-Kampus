package com.minicommercecampus.catalogservice;

import java.util.UUID;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CatalogRepository extends JpaRepository<Catalog, UUID> {
    boolean existsBySku(String sku);
    Optional<Catalog> findBySku(String sku);

}
