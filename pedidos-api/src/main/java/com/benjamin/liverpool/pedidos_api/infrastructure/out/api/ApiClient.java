package com.benjamin.liverpool.pedidos_api.infrastructure.out.api;



import com.benjamin.liverpool.pedidos_api.infrastructure.out.api.dto.ItemResponse;
import com.benjamin.liverpool.pedidos_api.infrastructure.out.api.dto.OrderResponse;
import reactor.core.publisher.Mono;

import java.util.List;

public interface ApiClient {
    Mono<List<OrderResponse>> fetchOrders();
    Mono<List<ItemResponse>> fetchItems();
}
