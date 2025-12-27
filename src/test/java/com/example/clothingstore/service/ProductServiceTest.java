package com.example.clothingstore.service;

import com.example.clothingstore.dto.request.ProductCreateDto;
import com.example.clothingstore.mapper.ProductMapper;
import com.example.clothingstore.model.Category;
import com.example.clothingstore.repository.CategoryRepository;
import com.example.clothingstore.repository.ProductRepository;
import com.example.clothingstore.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    private final ProductRepository productRepo = Mockito.mock(ProductRepository.class);
    private final CategoryRepository categoryRepo = Mockito.mock(CategoryRepository.class);
    private final ProductMapper mapper = Mockito.mock(ProductMapper.class);

    private final ProductService service =
            new ProductServiceImpl(productRepo, categoryRepo, mapper);

    @Test
    void createProduct_success() {
        ProductCreateDto dto = new ProductCreateDto();
        dto.price = BigDecimal.TEN;
        dto.categoryId = 1L;

        Mockito.when(categoryRepo.findById(1L))
                .thenReturn(Optional.of(new Category()));

        assertDoesNotThrow(() -> service.create(dto));
    }
}
