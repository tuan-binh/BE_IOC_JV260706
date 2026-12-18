package org.example.productservice.models.services.impl;

import java.util.List;

import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.example.productservice.clients.CategoryClient;
import org.example.productservice.exceptions.CategoryNotFoundException;
import org.example.productservice.exceptions.CategoryServiceUnavailableException;
import org.example.productservice.models.dto.requests.CreateProductRequest;
import org.example.productservice.models.dto.responses.ProductResponse;
import org.example.productservice.models.entities.Product;
import org.example.productservice.models.repositories.ProductRepository;
import org.example.productservice.models.services.ProductService;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryClient categoryClient;

    @Override
    public List<ProductResponse> findAll() {
        return productRepository.findAll(Sort.by("id")).stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public ProductResponse create(CreateProductRequest request) {
        try {
            categoryClient.requireCategory(request.categoryId());
        } catch (FeignException.NotFound exception) {
            throw new CategoryNotFoundException(request.categoryId());
        } catch (FeignException exception) {
            throw new CategoryServiceUnavailableException(exception);
        }

        Product product = new Product(request.name(), request.price(), request.stock(), request.categoryId());
        return toResponse(productRepository.save(product));
    }

    private ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(), product.getName(), product.getPrice(), product.getStock(), product.getCategoryId()
        );
    }
}
