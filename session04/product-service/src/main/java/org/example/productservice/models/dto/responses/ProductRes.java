package org.example.productservice.models.dto.responses;

public record ProductRes(
        Long id,
        String name,
        Double price,
        Integer stock,
        CategoryRes category
) {
}
