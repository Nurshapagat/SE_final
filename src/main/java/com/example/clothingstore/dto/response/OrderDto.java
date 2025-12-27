package com.example.clothingstore.dto.response;

import java.time.LocalDateTime;
import java.util.List;

public class OrderDto {
    public Long id;
    public LocalDateTime createdAt;
    public String status;
    public List<OrderItemDto> items;

    public static class OrderItemDto {
        public String productTitle;
        public int quantity;
    }
}
