package com.benjamin.liverpool.entregas_api.application.services;

import com.benjamin.liverpool.entregas_api.domain.exceptions.DeliveryException;
import com.benjamin.liverpool.entregas_api.domain.models.Client;
import com.benjamin.liverpool.entregas_api.domain.models.Delivery;
import com.benjamin.liverpool.entregas_api.domain.ports.in.DeliveryUserCase;
import com.benjamin.liverpool.entregas_api.domain.ports.out.ClientRepositoryPort;
import com.benjamin.liverpool.entregas_api.domain.ports.out.AddressRepositoryPort;
import com.benjamin.liverpool.entregas_api.infrastructure.out.api.ApiClient;
import com.benjamin.liverpool.entregas_api.infrastructure.out.api.dto.OrderResponse;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;

public class DeliveryService implements DeliveryUserCase {
    private final AddressRepositoryPort addressRepositoryPort;
    private final ClientRepositoryPort clientRepositoryPort;
    private final ApiClient apiClient;

    public DeliveryService(AddressRepositoryPort addressRepositoryPort,
                           ClientRepositoryPort clientRepositoryPort,
                           ApiClient apiClient) {
        this.addressRepositoryPort = addressRepositoryPort;
        this.clientRepositoryPort = clientRepositoryPort;
        this.apiClient = apiClient;
    }

    @Override
    public Delivery makeDelivery(Delivery delivery) {
        Optional<Client> clientOptional = clientRepositoryPort.findByUserId(delivery.getUserId());
        clientOptional.orElseThrow(() -> new DeliveryException(HttpStatus.NOT_FOUND.value(), "User with id: " + delivery.getUserId()
                + " not found!"));

        List<OrderResponse> orderResponseList = apiClient.fetchOrders();
        Optional<OrderResponse> orderRefOptional = orderResponseList.stream()
                .filter(o -> o.orderRef().equals(delivery.getOrderRef()))
                .filter(o -> o.userId().equals(delivery.getUserId()))
                .findFirst();

        orderRefOptional.orElseThrow(() -> new DeliveryException(HttpStatus.NOT_FOUND.value(), "Order with id: " + delivery.getOrderRef() +
                " and userId: " + delivery.getUserId() + " is not found!"));
        delivery.setOrderRef(orderRefOptional.get().orderRef());

        return addressRepositoryPort.saveDelivery(delivery);
    }

    @Override
    public Delivery deleteDelivery(String addressId) {
        return addressRepositoryPort.deleteAddress(addressId);
    }

    @Override
    public Delivery updateDelivery(String addressId, Delivery delivery) {
        Optional<Delivery> deliveryBD = addressRepositoryPort.findById(addressId);
        deliveryBD.orElseThrow(() -> new DeliveryException(HttpStatus.NOT_FOUND.value(), "Address with id: " + addressId
                + " not found!"));

        Delivery deliveryUpdate = deliveryBD.get();
        deliveryUpdate.setAddress(delivery.getAddress());
        deliveryUpdate.setUserId(delivery.getUserId());

        List<OrderResponse> orderResponseList = apiClient.fetchOrders();
        Optional<OrderResponse> orderRefOptional = orderResponseList.stream()
                .filter(o -> o.orderRef().equals(delivery.getOrderRef()))
                .findFirst();

        orderRefOptional.orElseThrow(() -> new DeliveryException(HttpStatus.NOT_FOUND.value(), "Order with id: " + delivery.getOrderRef() + " is not found!"));
        deliveryUpdate.setOrderRef(orderRefOptional.get().orderRef());

        return addressRepositoryPort.saveDelivery(deliveryUpdate);
    }

    @Override
    public List<Delivery> searchAddress(String userId) {
        return addressRepositoryPort.findByUserId(userId);
    }
}
