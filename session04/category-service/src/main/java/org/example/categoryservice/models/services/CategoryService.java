package org.example.categoryservice.models.services;

import org.example.categoryservice.models.entities.Category;

public interface CategoryService {
    Category findById(Long id);
}
