package org.example.ssession02.models.services.impl;

import lombok.RequiredArgsConstructor;
import org.example.ssession02.exceptions.HttpNotFoundException;
import org.example.ssession02.models.dto.requests.CategoryReq;
import org.example.ssession02.models.entities.Category;
import org.example.ssession02.models.mappers.CategoryMapper;
import org.example.ssession02.models.repositories.CategoryRepository;
import org.example.ssession02.models.services.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Category findById(Long id) {
        return categoryRepository.findById(id).orElseThrow(() -> new HttpNotFoundException("Category not found with id: " + id));
    }

    @Override
    public Category save(CategoryReq req) {
        Category category = categoryMapper.toEntity(req);
        return categoryRepository.save(category);
    }
}
