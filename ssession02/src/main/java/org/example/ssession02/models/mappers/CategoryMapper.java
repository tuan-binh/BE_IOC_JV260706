package org.example.ssession02.models.mappers;

import org.example.ssession02.models.dto.requests.CategoryReq;
import org.example.ssession02.models.entities.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

// Chỉ dành cho chuyển đổi dữ liệu
@Mapper(componentModel = "spring")
public interface CategoryMapper {

    @Mapping(source = "name", target = "name")
    @Mapping(source = "description", target = "description")
    Category toEntity(CategoryReq req);

}
