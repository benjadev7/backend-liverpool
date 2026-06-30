package com.benjamin.liverpool.pedidos_api.domain.models;

import java.util.List;

public record Order(
        String itemId,
        int quantity,
        String canal,
        String deliveryStatus
) {
}
