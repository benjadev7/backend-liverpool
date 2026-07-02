package com.benjamin.liverpool.pedidos_api.application.services;

import com.benjamin.liverpool.pedidos_api.domain.exceptions.OrdersException;
import com.benjamin.liverpool.pedidos_api.domain.models.Client;
import com.benjamin.liverpool.pedidos_api.domain.models.Order;
import com.benjamin.liverpool.pedidos_api.domain.models.OrderSearchResult;
import com.benjamin.liverpool.pedidos_api.domain.ports.out.ApiClient;
import com.benjamin.liverpool.pedidos_api.domain.ports.out.ClientRepositoryPort;
import com.benjamin.liverpool.pedidos_api.infrastructure.out.api.dto.ItemResponse;
import com.benjamin.liverpool.pedidos_api.infrastructure.out.api.dto.OrderResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private ClientRepositoryPort clientRepositoryPort;

    @Mock
    private ApiClient apiClient;

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService(clientRepositoryPort, apiClient);
    }

    @Test
    void findOrdersByUserId_shouldReturnOrdersOnlyForTheGivenUser() {
        when(clientRepositoryPort.findByUserId("u1")).thenReturn(Optional.of(new Client()));
        when(apiClient.fetchItems()).thenReturn(Mono.just(List.of(
                itemOf("item-1", 2, "Pantalla LED", "EN_RUTA"),
                itemOf("item-2", 1, "Refrigerador", "ENTREGADO")
        )));
        when(apiClient.fetchOrders()).thenReturn(Mono.just(List.of(
                orderOf("ORD-1", "u1", "app", "PENDIENTE", "Centro", List.of("item-1")),
                orderOf("ORD-2", "u2", "web", "PENDIENTE", "Norte", List.of("item-2"))
        )));

        List<Order> orders = orderService.findOrdersByUserId("u1");

        assertThat(orders).hasSize(1);
        Order order = orders.get(0);
        assertThat(order.itemId()).isEqualTo("item-1");
        assertThat(order.quantity()).isEqualTo(2);
        assertThat(order.canal()).isEqualTo("app");
        assertThat(order.deliveryStatus()).isEqualTo("EN_RUTA");
    }

    @Test
    void findOrdersByUserId_shouldThrowOrdersException_whenUserNotFound() {
        when(clientRepositoryPort.findByUserId("missing")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> orderService.findOrdersByUserId("missing"))
                .isInstanceOf(OrdersException.class);

        verify(apiClient, never()).fetchOrders();
    }

    @Test
    void searchOrders_shouldMatchByOrderRefIgnoringCase() {
        mockCatalog();

        List<OrderSearchResult> results = orderService.searchOrders("ord-1");

        assertThat(results).extracting(OrderSearchResult::orderRef).containsExactly("ORD-1");
    }

    @Test
    void searchOrders_shouldMatchByStoreNameIgnoringAccents() {
        mockCatalog();

        List<OrderSearchResult> results = orderService.searchOrders("centro historico");

        assertThat(results).extracting(OrderSearchResult::orderRef).containsExactly("ORD-1");
    }

    @Test
    void searchOrders_shouldMatchByItemDisplayNameWithMinorTypo() {
        mockCatalog();

        List<OrderSearchResult> results = orderService.searchOrders("pantala");

        assertThat(results).extracting(OrderSearchResult::orderRef).containsExactly("ORD-1");
        assertThat(results.get(0).items()).extracting("displayName").containsExactly("Pantalla LED");
    }

    @Test
    void searchOrders_shouldReturnEmptyList_whenNothingMatches() {
        mockCatalog();

        List<OrderSearchResult> results = orderService.searchOrders("bicicleta");

        assertThat(results).isEmpty();
    }

    private void mockCatalog() {
        when(apiClient.fetchItems()).thenReturn(Mono.just(List.of(
                itemOf("item-1", 2, "Pantalla LED", "EN_RUTA"),
                itemOf("item-2", 1, "Refrigerador", "ENTREGADO")
        )));
        when(apiClient.fetchOrders()).thenReturn(Mono.just(List.of(
                orderOf("ORD-1", "u1", "app", "PENDIENTE", "Centro Histórico", List.of("item-1")),
                orderOf("ORD-2", "u2", "web", "CANCELADO", "Norte", List.of("item-2"))
        )));
    }

    private ItemResponse itemOf(String itemId, int quantity, String displayName, String deliveryStatus) {
        return new ItemResponse(itemId, "sku-" + itemId, quantity, displayName, deliveryStatus, "id-" + itemId);
    }

    private OrderResponse orderOf(String orderRef, String userId, String canal, String orderStatus,
                                   String storeName, List<String> items) {
        return new OrderResponse(orderRef, userId, canal, orderStatus, false, false, items, storeName, "id-" + orderRef);
    }
}
