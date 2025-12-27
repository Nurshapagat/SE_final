package com.example.clothingstore.service;

import com.example.clothingstore.mapper.OrderMapper;
import com.example.clothingstore.repository.OrderRepository;
import com.example.clothingstore.repository.ProductRepository;
import com.example.clothingstore.repository.UserRepository;
import com.example.clothingstore.service.impl.OrderServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private final OrderService service = new OrderServiceImpl(
            Mockito.mock(OrderRepository.class),
            Mockito.mock(ProductRepository.class),
            Mockito.mock(UserRepository.class),
            Mockito.mock(OrderMapper.class)
    );

    @Test
    void contextLoads() {
        assertNotNull(service);
    }
}
