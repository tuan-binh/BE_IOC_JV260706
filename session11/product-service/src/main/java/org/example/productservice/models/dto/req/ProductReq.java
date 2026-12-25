package org.example.productservice.models.dto.req;

import jakarta.persistence.Column;

public record ProductReq(
        String name,

        Double price,

        Integer stock
) {
}
