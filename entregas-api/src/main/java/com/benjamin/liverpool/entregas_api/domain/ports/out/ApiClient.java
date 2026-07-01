package com.benjamin.liverpool.entregas_api.domain.ports.out;


import com.benjamin.liverpool.entregas_api.infrastructure.out.api.dto.OrderResponse;

import java.util.List;

public interface ApiClient {
    List<OrderResponse> fetchOrders();
}
