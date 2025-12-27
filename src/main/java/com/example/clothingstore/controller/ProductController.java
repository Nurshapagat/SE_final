package com.example.clothingstore.controller;

import com.example.clothingstore.dto.request.ProductCreateDto;
import com.example.clothingstore.dto.response.ProductDto;
import com.example.clothingstore.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public ProductDto create(@RequestBody ProductCreateDto dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<ProductDto> getAll() {
        return service.getAll();
    }
}
