package org.example.categoryservice.models.services.impl;

import java.util.List;

import org.example.categoryservice.exceptions.CategoryNotFoundException;
import org.example.categoryservice.models.dto.responses.CategoryResponse;
import org.example.categoryservice.models.entities.Category;
import org.example.categoryservice.models.repositories.CategoryRepository;
import org.example.categoryservice.models.services.CategoryService;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<CategoryResponse> findAll() {
        return categoryRepository.findAll(Sort.by("id")).stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public CategoryResponse findById(Long id) {
        return categoryRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new CategoryNotFoundException(id));
    }

    private CategoryResponse toResponse(Category category) {
        return new CategoryResponse(category.getId(), category.getName());
    }
}
