package org.example.productservice.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.productservice.models.dto.requests.ProductReq;
import org.example.productservice.models.dto.responses.ProductRes;
import org.example.productservice.models.services.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductRes>> findAll() {
        return ResponseEntity.status(200).body(productService.findAll());
    }

    @PostMapping
    public ResponseEntity<ProductRes> save(@Valid @RequestBody ProductReq req) {
        return ResponseEntity.status(201).body(productService.addNewProduct(req));
    }

}
