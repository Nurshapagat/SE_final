package com.example.clothingstore.mapper;

import com.example.clothingstore.dto.request.CategoryCreateDto;
import com.example.clothingstore.dto.response.CategoryDto;
import com.example.clothingstore.model.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category toEntity(CategoryCreateDto dto);

    CategoryDto toDto(Category category);
}
