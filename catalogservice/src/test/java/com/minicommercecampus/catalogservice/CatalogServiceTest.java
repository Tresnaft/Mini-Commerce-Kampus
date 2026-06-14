package com.minicommercecampus.catalogservice;

import com.minicommercecampus.catalogservice.CatalogRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

@SpringBootTest
class CatalogServiceTest {

	@Mock
    private CatalogRepository catalogRepository;

    @InjectMocks
    private CatalogService catalogService;

    @Test
    void createProduct_success(){
        CreateProductRequest request = new CreateProductRequest(
                "SKU001",
                "Pensil",
                BigDecimal.valueOf(5),
                100
        );
    }
}
