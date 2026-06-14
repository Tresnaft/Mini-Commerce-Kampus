package com.minicommercecampus.catalogservice;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@RestControllerAdvice
public class CatalogNotFoundAdvice {
    @ExceptionHandler(CatalogNotFoundException.class)
    String catalogNotFoundHandler(CatalogNotFoundException ex) {
        return ex.getMessage();
    }
}
