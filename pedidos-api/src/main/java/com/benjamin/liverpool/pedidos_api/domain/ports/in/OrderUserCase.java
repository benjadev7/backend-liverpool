package com.benjamin.liverpool.pedidos_api.domain.ports.in;


import com.benjamin.liverpool.pedidos_api.domain.models.Order;
import com.benjamin.liverpool.pedidos_api.domain.models.OrderSearchResult;

import java.util.List;

public interface OrderUserCase {
    List<Order> findOrdersByUserId(String userId);

    List<OrderSearchResult> searchOrders(String query);
}
