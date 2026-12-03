package org.example.ssession02.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ssession02.models.dto.requests.CategoryReq;
import org.example.ssession02.models.dto.wrapper.ApiResponse;
import org.example.ssession02.models.entities.Category;
import org.example.ssession02.models.services.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Category>>> getAllCategories() {
        List<Category> categories = categoryService.findAll();
        return ResponseEntity.ok(
                new ApiResponse<>(
                        categories,
                        200,
                        "Categories retrieved successfully"
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Category>> getCategoryById(@PathVariable Long id) {
        Category category = categoryService.findById(id);
        return ResponseEntity.ok(
                new ApiResponse<>(
                        category,
                        200,
                        "Category retrieved successfully"
                )
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Category>> createCategory(@Valid @RequestBody CategoryReq req) {
        Category createdCategory = categoryService.save(req);
        return ResponseEntity.status(201).body(
                new ApiResponse<>(
                        createdCategory,
                        201,
                        "Category created successfully"
                )
        );
    }

}
