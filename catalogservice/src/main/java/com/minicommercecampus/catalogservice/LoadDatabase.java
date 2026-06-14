// package com.minicommercecampus.catalogservice;

// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.boot.CommandLineRunner;

// @Configuration
// class LoadDatabase {
//     private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(LoadDatabase.class);

//     @Bean
//     CommandLineRunner initDatabase(CatalogRepository repository) {
//         return args -> {
//             log.info("Preloading " + repository.save(new Catalog("SKU123", "Product 1", 19.99, 10)));
//             log.info("Preloading " + repository.save(new Catalog("SKU456", "Product 2", 29.99, 20)));
//         };
//     }
// }
