package com.benjamin.liverpool.pedidos_api.application.services;

import com.benjamin.liverpool.pedidos_api.domain.exceptions.OrdersException;
import com.benjamin.liverpool.pedidos_api.domain.models.Client;
import com.benjamin.liverpool.pedidos_api.domain.models.Order;
import com.benjamin.liverpool.pedidos_api.domain.models.OrderItem;
import com.benjamin.liverpool.pedidos_api.domain.models.OrderSearchResult;
import com.benjamin.liverpool.pedidos_api.domain.ports.in.OrderUserCase;
import com.benjamin.liverpool.pedidos_api.domain.ports.out.ClientRepositoryPort;
import com.benjamin.liverpool.pedidos_api.domain.ports.out.ApiClient;
import com.benjamin.liverpool.pedidos_api.domain.util.FuzzySearch;
import com.benjamin.liverpool.pedidos_api.infrastructure.out.api.dto.ItemResponse;
import com.benjamin.liverpool.pedidos_api.infrastructure.out.api.dto.OrderResponse;
import org.springframework.http.HttpStatus;
import reactor.core.publisher.Mono;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OrderService implements OrderUserCase {
    private final ClientRepositoryPort clientRepositoryPort;
    private final ApiClient apiClient;

    public OrderService(ClientRepositoryPort clientRepositoryPort,
                        ApiClient apiClient) {
        this.clientRepositoryPort = clientRepositoryPort;
        this.apiClient = apiClient;
    }

    @Override
    public List<Order> findOrdersByUserId(String userId) {
        Optional<Client> clientOptional = clientRepositoryPort.findByUserId(userId);
        clientOptional.orElseThrow(() ->
                new OrdersException(HttpStatus.NOT_FOUND.value(), "User with id: " + userId + " not found!"
                ));

        return Mono.zip(
                apiClient.fetchItems(),
                apiClient.fetchOrders()
        ).map(tuple -> {
            List<ItemResponse> items = tuple.getT1();
            List<OrderResponse> orders = tuple.getT2();

            Map<String, ItemResponse> itemMap = items.stream()
                    .collect(Collectors.toMap(ItemResponse::itemId, Function.identity(),
                            (a, b) -> a));

            return orders.stream()
                    .filter(o -> userId.equals(o.userId()))
                    .flatMap(o -> o.items().stream()
                            .filter(itemMap::containsKey)
                            .map(itemId -> {
                                ItemResponse item = itemMap.get(itemId);
                                return new Order(itemId, item.quantity(), o.canal(), item.deliveryStatus());
                            })).toList();
        })
                .defaultIfEmpty(Collections.emptyList())
                .block();
    }

    @Override
    public List<OrderSearchResult> searchOrders(String query) {
        return Mono.zip(
                apiClient.fetchItems(),
                apiClient.fetchOrders()
        ).map(tuple -> {
            List<ItemResponse> items = tuple.getT1();
            List<OrderResponse> orders = tuple.getT2();

            Map<String, ItemResponse> itemMap = items.stream()
                    .collect(Collectors.toMap(ItemResponse::itemId, Function.identity(),
                            (a, b) -> a));

            return orders.stream()
                    .map(order -> toSearchResult(order, itemMap))
                    .filter(result -> matchesQuery(result, query))
                    .toList();
        })
                .defaultIfEmpty(Collections.emptyList())
                .block();
    }

    private OrderSearchResult toSearchResult(OrderResponse order, Map<String, ItemResponse> itemMap) {
        List<OrderItem> orderItems = order.items().stream()
                .map(itemMap::get)
                .filter(Objects::nonNull)
                .map(item -> new OrderItem(item.itemId(), item.displayName(), item.quantity(), item.deliveryStatus()))
                .toList();

        return new OrderSearchResult(order.orderRef(), order.orderStatus(), order.storeName(), order.canal(), orderItems);
    }

    private boolean matchesQuery(OrderSearchResult result, String query) {
        boolean orderFieldsMatch = FuzzySearch.matches(result.orderRef(), query)
                || FuzzySearch.matches(result.orderStatus(), query)
                || FuzzySearch.matches(result.storeName(), query);

        boolean itemMatch = result.items().stream()
                .anyMatch(item -> FuzzySearch.matches(item.displayName(), query));

        return orderFieldsMatch || itemMatch;
    }
}
