package com.example.clothingstore.service;

import com.example.clothingstore.dto.request.OrderCreateDto;
import com.example.clothingstore.dto.response.OrderDto;

import java.util.List;

public interface OrderService {

    OrderDto create(OrderCreateDto dto, String userEmail);

    List<OrderDto> getMyOrders(String userEmail);
}
