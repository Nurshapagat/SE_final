package com.example.clothingstore.controller;

import com.example.clothingstore.dto.request.OrderCreateDto;
import com.example.clothingstore.dto.response.OrderDto;
import com.example.clothingstore.service.OrderService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public OrderDto create(@RequestBody OrderCreateDto dto,
                           Authentication auth) {
        return service.create(dto, auth.getName());
    }

    @GetMapping
    public List<OrderDto> myOrders(Authentication auth) {
        return service.getMyOrders(auth.getName());
    }
}
