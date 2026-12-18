package org.example.productservice.models.services;

import java.util.List;

import org.example.productservice.models.dto.requests.CreateProductRequest;
import org.example.productservice.models.dto.responses.ProductResponse;

public interface ProductService {

    List<ProductResponse> findAll();

    ProductResponse create(CreateProductRequest request);
}
