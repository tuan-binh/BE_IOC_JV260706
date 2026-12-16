package org.example.categoryservice.models.services;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.example.categoryservice.models.dto.req.CreateCategoryRequest;
import org.example.categoryservice.models.dto.res.CategoryResponse;
import org.example.categoryservice.models.entities.Category;
import org.example.categoryservice.models.repositories.CategoryRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public List<CategoryResponse> findAll() {
        return categoryRepository.findAll(Sort.by("id")).stream()
                .map(this::toResponse)
                .toList();
    }

    public CategoryResponse create(CreateCategoryRequest request) {
        return toResponse(categoryRepository.save(new Category(request.name())));
    }

    private CategoryResponse toResponse(Category category) {
        return new CategoryResponse(category.getId(), category.getName());
    }
}
