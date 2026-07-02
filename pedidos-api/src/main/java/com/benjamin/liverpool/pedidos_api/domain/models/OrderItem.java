package com.benjamin.liverpool.pedidos_api.domain.models;

public record OrderItem(
        String itemId,
        String displayName,
        int quantity,
        String deliveryStatus
) {
}
