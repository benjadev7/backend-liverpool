package com.benjamin.liverpool.pedidos_api.domain.models;

import java.util.List;

public record OrderSearchResult(
        String orderRef,
        String orderStatus,
        String storeName,
        String canal,
        List<OrderItem> items
) {
}
