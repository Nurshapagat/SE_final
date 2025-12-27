package com.example.clothingstore.mapper;

import com.example.clothingstore.dto.response.OrderDto;
import com.example.clothingstore.model.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(source = "items", target = "items")
    OrderDto toDto(Order order);
}
