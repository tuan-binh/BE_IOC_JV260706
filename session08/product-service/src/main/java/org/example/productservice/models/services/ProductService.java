package org.example.productservice.models.services;

import org.example.productservice.models.dto.responses.ProductRes;

public interface ProductService {
    ProductRes findById(Long id);
}
