package com.benjamin.liverpool.entregas_api.domain.ports.in;

import com.benjamin.liverpool.entregas_api.domain.models.Delivery;

import java.util.List;

public interface DeliveryUserCase {
    Delivery makeDelivery(Delivery delivery);
    Delivery deleteDelivery(String addressId);
    Delivery updateDelivery(String addressId, Delivery delivery);
    List<Delivery> searchAddress(String userId);
}
