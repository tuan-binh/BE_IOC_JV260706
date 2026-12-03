package org.example.ssession02.models.services;

import org.example.ssession02.models.dto.requests.CategoryReq;
import org.example.ssession02.models.entities.Category;

import java.util.List;

public interface CategoryService {

    // 1. Lấy danh sách
    List<Category> findAll();

    // 2. Lấy chi tiết theo id
    Category findById(Long id);

    // 3. Thêm mới
    Category save(CategoryReq req);

}
