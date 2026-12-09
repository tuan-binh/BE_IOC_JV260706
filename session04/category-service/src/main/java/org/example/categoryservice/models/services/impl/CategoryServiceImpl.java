package org.example.categoryservice.models.services.impl;

import lombok.RequiredArgsConstructor;
import org.example.categoryservice.exceptions.HttpNotFoundException;
import org.example.categoryservice.models.entities.Category;
import org.example.categoryservice.models.repositories.CategoryRepository;
import org.example.categoryservice.models.services.CategoryService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    @Override
    public Category findById(Long id) {
        return categoryRepository.findById(id).orElseThrow(() -> new HttpNotFoundException("Category not found with id = " + id));
    }
}
