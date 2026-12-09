package org.example.productservice.models.services.impl;

import lombok.RequiredArgsConstructor;
import org.example.productservice.clients.CategoryClient;
import org.example.productservice.models.dto.requests.ProductReq;
import org.example.productservice.models.dto.responses.CategoryRes;
import org.example.productservice.models.dto.responses.ProductRes;
import org.example.productservice.models.entities.Product;
import org.example.productservice.models.repositories.ProductRepository;
import org.example.productservice.models.services.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryClient categoryClient;

    @Override
    public List<ProductRes> findAll() {
        return productRepository.findAll().stream().map(
                p -> new ProductRes(
                        p.getId(),
                        p.getName(),
                        p.getPrice(),
                        p.getStock(),
                        categoryClient.findById(p.getCategoryId())
                )
        ).toList();
    }

    @Override
    public ProductRes addNewProduct(ProductReq req) {
        // bên category có ném lỗi chưa FeignException
        CategoryRes category = categoryClient.findById(req.categoryId());

        Product product = Product.builder()
                .name(req.name())
                .price(req.price())
                .stock(req.stock())
                .categoryId(req.categoryId())
                .build();

        product = productRepository.save(product);

        return new ProductRes(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStock(),
                category
        );
    }
}
