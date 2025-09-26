package com.example.modulithexample.order.api;

public record OrderDto(
        Integer id,
        Integer productId,
        int quantity,
        String status
) {}