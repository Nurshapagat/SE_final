package com.example.clothingstore.service;

import com.example.clothingstore.dto.request.CategoryCreateDto;
import com.example.clothingstore.mapper.CategoryMapper;
import com.example.clothingstore.model.Category;
import com.example.clothingstore.repository.CategoryRepository;
import com.example.clothingstore.service.impl.CategoryServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class CategoryServiceTest {

    private final CategoryRepository repository = Mockito.mock(CategoryRepository.class);
    private final CategoryMapper mapper = Mockito.mock(CategoryMapper.class);

    private final CategoryService service =
            new CategoryServiceImpl(repository, mapper);

    @Test
    void createCategory_success() {
        CategoryCreateDto dto = new CategoryCreateDto();
        dto.name = "Shoes";

        Category category = new Category();

        Mockito.when(mapper.toEntity(dto)).thenReturn(category);
        Mockito.when(repository.save(category)).thenReturn(category);
        Mockito.when(mapper.toDto(category)).thenReturn(null);

        assertDoesNotThrow(() -> service.create(dto));
    }
}
