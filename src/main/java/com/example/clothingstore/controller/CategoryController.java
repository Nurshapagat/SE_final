package com.example.clothingstore.controller;

import com.example.clothingstore.dto.request.CategoryCreateDto;
import com.example.clothingstore.dto.response.CategoryDto;
import com.example.clothingstore.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }

    @PostMapping
    public CategoryDto create(@RequestBody CategoryCreateDto dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<CategoryDto> getAll() {
        return service.getAll();
    }
}
