package com.example.clothingstore.service;

import com.example.clothingstore.dto.request.ProductCreateDto;
import com.example.clothingstore.dto.response.ProductDto;

import java.util.List;

public interface ProductService {
    ProductDto create(ProductCreateDto dto);
    List<ProductDto> getAll();
}
