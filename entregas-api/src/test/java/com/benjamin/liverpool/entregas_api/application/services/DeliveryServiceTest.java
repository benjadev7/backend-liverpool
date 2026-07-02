package com.benjamin.liverpool.entregas_api.application.services;

import com.benjamin.liverpool.entregas_api.domain.exceptions.DeliveryException;
import com.benjamin.liverpool.entregas_api.domain.models.Client;
import com.benjamin.liverpool.entregas_api.domain.models.Delivery;
import com.benjamin.liverpool.entregas_api.domain.ports.out.AddressRepositoryPort;
import com.benjamin.liverpool.entregas_api.domain.ports.out.ApiClient;
import com.benjamin.liverpool.entregas_api.domain.ports.out.ClientRepositoryPort;
import com.benjamin.liverpool.entregas_api.infrastructure.out.api.dto.OrderResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DeliveryServiceTest {

    @Mock
    private AddressRepositoryPort addressRepositoryPort;

    @Mock
    private ClientRepositoryPort clientRepositoryPort;

    @Mock
    private ApiClient apiClient;

    private DeliveryService deliveryService;

    @BeforeEach
    void setUp() {
        deliveryService = new DeliveryService(addressRepositoryPort, clientRepositoryPort, apiClient);
    }

    @Test
    void makeDelivery_shouldSaveDelivery_whenClientAndOrderExist() {
        Delivery delivery = deliveryOf("u1", "ORD-1", "Calle Falsa 123");
        when(clientRepositoryPort.findByUserId("u1")).thenReturn(Optional.of(new Client()));
        when(apiClient.fetchOrders()).thenReturn(List.of(orderOf("ORD-1", "u1")));
        when(addressRepositoryPort.saveDelivery(delivery)).thenReturn(delivery);

        Delivery result = deliveryService.makeDelivery(delivery);

        assertThat(result).isSameAs(delivery);
        verify(addressRepositoryPort).saveDelivery(delivery);
    }

    @Test
    void makeDelivery_shouldThrowDeliveryException_whenClientNotFound() {
        Delivery delivery = deliveryOf("missing", "ORD-1", "Calle Falsa 123");
        when(clientRepositoryPort.findByUserId("missing")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> deliveryService.makeDelivery(delivery))
                .isInstanceOf(DeliveryException.class);

        verify(addressRepositoryPort, never()).saveDelivery(any());
    }

    @Test
    void makeDelivery_shouldThrowDeliveryException_whenOrderNotFoundForUser() {
        Delivery delivery = deliveryOf("u1", "ORD-404", "Calle Falsa 123");
        when(clientRepositoryPort.findByUserId("u1")).thenReturn(Optional.of(new Client()));
        when(apiClient.fetchOrders()).thenReturn(List.of(orderOf("ORD-1", "u1")));

        assertThatThrownBy(() -> deliveryService.makeDelivery(delivery))
                .isInstanceOf(DeliveryException.class);

        verify(addressRepositoryPort, never()).saveDelivery(any());
    }

    @Test
    void deleteDelivery_shouldReturnDeletedDelivery() {
        Delivery deleted = deliveryOf("u1", "ORD-1", "Calle Falsa 123");
        when(addressRepositoryPort.deleteAddress("addr-1")).thenReturn(deleted);

        Delivery result = deliveryService.deleteDelivery("addr-1");

        assertThat(result).isSameAs(deleted);
    }

    @Test
    void updateDelivery_shouldUpdateAddressAndOrderRef() {
        Delivery existing = deliveryOf("u1", "ORD-1", "Calle Vieja 1");
        existing.setId("addr-1");
        Delivery changes = deliveryOf("u1", "ORD-1", "Calle Nueva 2");

        when(addressRepositoryPort.findById("addr-1")).thenReturn(Optional.of(existing));
        when(apiClient.fetchOrders()).thenReturn(List.of(orderOf("ORD-1", "u1")));
        when(addressRepositoryPort.saveDelivery(any(Delivery.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Delivery result = deliveryService.updateDelivery("addr-1", changes);

        assertThat(result.getAddress()).isEqualTo("Calle Nueva 2");
        assertThat(result.getOrderRef()).isEqualTo("ORD-1");
    }

    @Test
    void updateDelivery_shouldThrowDeliveryException_whenAddressNotFound() {
        when(addressRepositoryPort.findById("missing")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> deliveryService.updateDelivery("missing", deliveryOf("u1", "ORD-1", "Calle Nueva")))
                .isInstanceOf(DeliveryException.class);
    }

    @Test
    void updateDelivery_shouldThrowDeliveryException_whenOrderNotFound() {
        Delivery existing = deliveryOf("u1", "ORD-1", "Calle Vieja 1");
        existing.setId("addr-1");
        Delivery changes = deliveryOf("u1", "ORD-404", "Calle Nueva 2");

        when(addressRepositoryPort.findById("addr-1")).thenReturn(Optional.of(existing));
        when(apiClient.fetchOrders()).thenReturn(List.of(orderOf("ORD-1", "u1")));

        assertThatThrownBy(() -> deliveryService.updateDelivery("addr-1", changes))
                .isInstanceOf(DeliveryException.class);

        verify(addressRepositoryPort, never()).saveDelivery(any());
    }

    @Test
    void searchAddress_shouldReturnAddressesForUser() {
        List<Delivery> addresses = List.of(deliveryOf("u1", "ORD-1", "Calle Falsa 123"));
        when(addressRepositoryPort.findByUserId("u1")).thenReturn(addresses);

        List<Delivery> result = deliveryService.searchAddress("u1");

        assertThat(result).isEqualTo(addresses);
    }

    private Delivery deliveryOf(String userId, String orderRef, String address) {
        Delivery delivery = new Delivery();
        delivery.setUserId(userId);
        delivery.setOrderRef(orderRef);
        delivery.setAddress(address);
        return delivery;
    }

    private OrderResponse orderOf(String orderRef, String userId) {
        return new OrderResponse(orderRef, userId, "app", "PENDIENTE", false, false, List.of(), "Centro", "id-" + orderRef);
    }
}
