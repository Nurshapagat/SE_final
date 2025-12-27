package com.example.clothingstore.service.impl;

import com.example.clothingstore.dto.request.CategoryCreateDto;
import com.example.clothingstore.dto.response.CategoryDto;
import com.example.clothingstore.mapper.CategoryMapper;
import com.example.clothingstore.model.Category;
import com.example.clothingstore.repository.CategoryRepository;
import com.example.clothingstore.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repository;
    private final CategoryMapper mapper;

    public CategoryServiceImpl(CategoryRepository repository, CategoryMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public CategoryDto create(CategoryCreateDto dto) {
        Category category = mapper.toEntity(dto);
        repository.save(category);
        return mapper.toDto(category);
    }

    @Override
    public List<CategoryDto> getAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }
}
