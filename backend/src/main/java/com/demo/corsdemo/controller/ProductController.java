package com.demo.corsdemo.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.corsdemo.model.Product;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class ProductController {

    private static final Logger log = LoggerFactory.getLogger(ProductController.class);

    @GetMapping("/products")
    public List<Product> getProducts(HttpServletRequest request) {
        log.info("Handling /products - Origin header: {}", request.getHeader("Origin"));

        return List.of(
                new Product(1L, "Laptop", 1499.0),
                new Product(2L, "Mouse", 29.0),
                new Product(3L, "Keyboard", 79.0)
        );
    }
}
