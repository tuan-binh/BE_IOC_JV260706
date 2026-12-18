package org.example.productservice.controllers;

import lombok.RequiredArgsConstructor;
import org.example.productservice.models.dto.responses.ProductRes;
import org.example.productservice.models.services.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping("/{productId}")
    public ResponseEntity<ProductRes> findById(@PathVariable Long productId) {
        return ResponseEntity.ok(productService.findById(productId));
    }

}
