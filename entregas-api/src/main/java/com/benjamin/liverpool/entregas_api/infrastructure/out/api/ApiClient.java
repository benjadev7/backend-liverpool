package com.benjamin.liverpool.entregas_api.infrastructure.out.api;


import com.benjamin.liverpool.entregas_api.infrastructure.out.api.dto.ItemResponse;
import com.benjamin.liverpool.entregas_api.infrastructure.out.api.dto.OrderResponse;

import java.util.List;

public interface ApiClient {
    List<OrderResponse> fetchOrders();
    public List<ItemResponse> fetchItems();
}
