package com.benjamin.liverpool.entregas_api.infrastructure.out.api.dto;

public record ItemResponse(
        String itemId,
        String skuId,
        int quantity,
        String displayName,
        String deliveryStatus,
        String id
) {
}
