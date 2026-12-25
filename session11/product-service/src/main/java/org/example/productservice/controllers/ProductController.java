package org.example.productservice.controllers;

import lombok.RequiredArgsConstructor;
import org.example.productservice.models.dto.req.ProductReq;
import org.example.productservice.models.entities.Product;
import org.example.productservice.models.services.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    // 3 API
    @GetMapping("/{productId}")
    public ResponseEntity<?> findById(@PathVariable Long productId) {
        return ResponseEntity.ok(productService.findById(productId));
    }

    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(@PathVariable Long productId, @RequestBody Product product) {

        product.setId(productId);
        return ResponseEntity.ok(productService.updateProduct(product));
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long productId) {
        productService.deleteProduct(productId);
        return ResponseEntity.ok("Delete Product Successfully");
    }

    // 1. cần 2 thư viện: data-redis và starter-cache
    // 2. cấu hình file application.yaml -> về redis
    // 3. bật chacing sử dụng @EnableCaching
    // 4. Sử dụng các annotation @Cacheable và @CachePut và @CacheEvict

    @PostMapping("/{productId}/buy")
    public ResponseEntity<?> buyProduct(@PathVariable Long productId) {
        productService.buyProduct(productId);
        return ResponseEntity.status(201).body("Buy Product Successfully");
    }

}
