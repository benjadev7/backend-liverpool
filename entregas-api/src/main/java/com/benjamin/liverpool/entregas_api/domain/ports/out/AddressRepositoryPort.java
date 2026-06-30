package com.benjamin.liverpool.entregas_api.domain.ports.out;

import com.benjamin.liverpool.entregas_api.domain.models.Delivery;

import java.util.List;
import java.util.Optional;

public interface AddressRepositoryPort {
    Delivery saveDelivery(Delivery delivery);
    Optional<Delivery> findById(String id);
    List<Delivery> findByUserId(String userId);
    Delivery deleteAddress(String addressId);
}
