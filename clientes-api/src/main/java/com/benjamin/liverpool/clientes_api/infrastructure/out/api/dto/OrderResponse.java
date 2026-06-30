package com.benjamin.liverpool.clientes_api.infrastructure.out.api.dto;

import java.util.List;

public record OrderResponse(
        String orderRef,
        String userId,
        String canal,
        String orderStatus,
        boolean marketPlace,
        boolean giftRegistry,
        List<String> items,
        String storeName,
        String id
) {
}