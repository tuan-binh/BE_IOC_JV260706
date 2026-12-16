package org.example.categoryservice.models.dto.req;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.example.categoryservice.models.entities.Category;

public record CreateCategoryRequest(
        @NotBlank(message = "Tên danh mục không được để trống")
        @Size(max = Category.NAME_MAX_LENGTH, message = "Tên danh mục tối đa {max} ký tự")
        String name
) {
    public CreateCategoryRequest {
        if (name != null) {
            name = name.strip();
        }
    }
}
