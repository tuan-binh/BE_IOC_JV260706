package org.example.productservice.models.services.impl;

import feign.FeignException;
import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.productservice.clients.InventoryClient;
import org.example.productservice.exceptions.HttpNotFoundException;
import org.example.productservice.models.dto.responses.InventoryRes;
import org.example.productservice.models.dto.responses.ProductRes;
import org.example.productservice.models.entities.Product;
import org.example.productservice.models.repositories.ProductRepository;
import org.example.productservice.models.services.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final InventoryClient inventoryClient;

    @Override

    @Retry(
            name = "retryFindById",
            fallbackMethod = "retryFallback"
    )
    @CircuitBreaker(
            name = "circuitBreakerFindById",
            fallbackMethod = "circuitBreakerFallback"
    )
    @RateLimiter(
            name = "rateLimiterFindById",
            fallbackMethod = "rateLimiterFallback"
    )
    public ProductRes findById(Long id) {
        // kiểm tra sản phẩm có tồn tại hay không
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new HttpNotFoundException("Product not found with id = " + id));

        // lấy thông tin inventory
        InventoryRes inventory;
        try {
            inventory = inventoryClient.findByProductId(id);
        } catch (FeignException ex) {
            log.warn("Gọi Inventory thất bại, product={}, status={}", id, ex.status());
            throw ex;
        }

        return new ProductRes(
                product.getId(),
                product.getName(),
                product.getPrice(),
                inventory.availableQuantity()
        );
    }

    public ProductRes circuitBreakerFallback(Long id, CallNotPermittedException ex) {
        log.warn("Circuit Breakers chặn lời gọi từ Inventory, product={}", id);

        throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Inventory call blocked by Circuit Breakers",
                ex
        );
    }

    public ProductRes retryFallback(Long id, FeignException ex) {
        throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Inventory không thể retry được nữa",
                ex
        );
    }

    public ProductRes rateLimiterFallback(Long id, RequestNotPermitted ex) {
        log.warn("Rate limiter từ chối request, product={}",id);

        throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Too many availability requests",
                ex
        );
    }

}
