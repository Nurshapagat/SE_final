package com.example.clothingstore.service.impl;

import com.example.clothingstore.dto.request.OrderCreateDto;
import com.example.clothingstore.dto.response.OrderDto;
import com.example.clothingstore.mapper.OrderMapper;
import com.example.clothingstore.model.*;
import com.example.clothingstore.repository.OrderRepository;
import com.example.clothingstore.repository.ProductRepository;
import com.example.clothingstore.repository.UserRepository;
import com.example.clothingstore.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final OrderMapper mapper;

    public OrderServiceImpl(OrderRepository orderRepository,
                            ProductRepository productRepository,
                            UserRepository userRepository,
                            OrderMapper mapper) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.mapper = mapper;
    }

    @Override
    public OrderDto create(OrderCreateDto dto, String userEmail) {
        User user = userRepository.findByEmail(userEmail).orElseThrow();

        Order order = new Order();
        order.setUser(user);
        order.setStatus("CREATED");

        List<OrderItem> items = new ArrayList<>();

        for (OrderCreateDto.OrderItemDto itemDto : dto.items) {
            Product product = productRepository.findById(itemDto.productId).orElseThrow();

            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(itemDto.quantity);
            item.setOrder(order);

            items.add(item);
        }

        order.setItems(items);
        orderRepository.save(order);

        return mapper.toDto(order);
    }

    @Override
    public List<OrderDto> getMyOrders(String userEmail) {
        User user = userRepository.findByEmail(userEmail).orElseThrow();

        return orderRepository.findAll().stream()
                .filter(o -> o.getUser().getId().equals(user.getId()))
                .map(mapper::toDto)
                .toList();
    }
}
