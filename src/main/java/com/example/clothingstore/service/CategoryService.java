package com.example.clothingstore.service;

import com.example.clothingstore.dto.request.CategoryCreateDto;
import com.example.clothingstore.dto.response.CategoryDto;

import java.util.List;

public interface CategoryService {
    CategoryDto create(CategoryCreateDto dto);
    List<CategoryDto> getAll();
}
