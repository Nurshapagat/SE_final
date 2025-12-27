package com.example.clothingstore.mapper;

import com.example.clothingstore.dto.response.ProductDto;
import com.example.clothingstore.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(source = "category.name", target = "categoryName")
    ProductDto toDto(Product product);
}
