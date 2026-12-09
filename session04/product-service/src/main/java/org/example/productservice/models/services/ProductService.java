package org.example.productservice.models.services;

import org.example.productservice.models.dto.requests.ProductReq;
import org.example.productservice.models.dto.responses.ProductRes;

import java.util.List;

public interface ProductService {
    // 1. danh sách
    List<ProductRes> findAll();

    // 2. thêm mới
    ProductRes addNewProduct(ProductReq req);
}
