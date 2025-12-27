package com.example.clothingstore.dto.request;

import java.util.List;

public class OrderCreateDto {
    public List<OrderItemDto> items;

    public static class OrderItemDto {
        public Long productId;
        public int quantity;
    }
}
