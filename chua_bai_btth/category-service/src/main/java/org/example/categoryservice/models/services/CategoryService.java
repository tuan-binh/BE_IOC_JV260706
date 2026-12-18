package org.example.categoryservice.models.services;

import java.util.List;

import org.example.categoryservice.models.dto.responses.CategoryResponse;

public interface CategoryService {

    List<CategoryResponse> findAll();

    CategoryResponse findById(Long id);

}
