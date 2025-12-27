package com.example.clothingstore.service.impl;

import com.example.clothingstore.dto.request.ProductCreateDto;
import com.example.clothingstore.dto.response.ProductDto;
import com.example.clothingstore.mapper.ProductMapper;
import com.example.clothingstore.model.Category;
import com.example.clothingstore.model.Product;
import com.example.clothingstore.repository.CategoryRepository;
import com.example.clothingstore.repository.ProductRepository;
import com.example.clothingstore.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper mapper;

    public ProductServiceImpl(ProductRepository productRepository,
                              CategoryRepository categoryRepository,
                              ProductMapper mapper) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.mapper = mapper;
    }

    @Override
    public ProductDto create(ProductCreateDto dto) {
        Category category = categoryRepository.findById(dto.categoryId).orElseThrow();

        Product product = new Product();
        product.setTitle(dto.title);
        product.setPrice(dto.price);
        product.setCategory(category);

        productRepository.save(product);
        return mapper.toDto(product);
    }

    @Override
    public List<ProductDto> getAll() {
        return productRepository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }
}
