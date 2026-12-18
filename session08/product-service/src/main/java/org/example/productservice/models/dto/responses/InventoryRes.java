package org.example.productservice.models.dto.responses;

public record InventoryRes(
        Long id,
        Long productId,
        Integer availableQuantity
) {
}
