package com.benjamin.liverpool.entregas_api.infrastructure.out.database;

import com.benjamin.liverpool.entregas_api.domain.exceptions.DeliveryException;
import com.benjamin.liverpool.entregas_api.domain.models.Delivery;
import com.benjamin.liverpool.entregas_api.domain.ports.out.AddressRepositoryPort;
import com.benjamin.liverpool.entregas_api.infrastructure.out.database.entities.AddressEntity;
import lombok.AllArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;

@Controller
@AllArgsConstructor
public class AddressRepositoryAdapter implements AddressRepositoryPort {
    private final MongoAddressRepository mongoAddressRepository;

    @Override
    public Delivery saveDelivery(Delivery delivery) {

        AddressEntity addressEntity = new AddressEntity();
        addressEntity.setAddress(delivery.getAddress());
        addressEntity.setUserId(delivery.getUserId());
        addressEntity.setOrderRef(delivery.getOrderRef());

        Delivery response = new Delivery();

        try {
            AddressEntity addressSaved = mongoAddressRepository.save(addressEntity);
            response.setAddress(addressEntity.getAddress());
            response.setUserId(addressSaved.getUserId());
            response.setId(addressSaved.getId());
            response.setOrderRef(addressEntity.getOrderRef());
        } catch (DuplicateKeyException ex) {
          throw new DeliveryException(HttpStatus.BAD_REQUEST.value(), "The order already has an address");
        }

        return response;
    }

    @Override
    public Optional<Delivery> findById(String id) {
        Optional<AddressEntity> address = mongoAddressRepository.findById(id);
        if (address.isEmpty()) return Optional.empty();

        AddressEntity entity = address.get();
        Delivery delivery = new Delivery();
        delivery.setUserId(entity.getUserId());
        delivery.setAddress(entity.getAddress());

        return Optional.of(delivery);
    }

    @Override
    public List<Delivery> findByUserId(String userId) {
        List<AddressEntity> addressEntityList = mongoAddressRepository.findByUserId(userId);

        return addressEntityList.stream().map(a -> {
            Delivery delivery = new Delivery();
            delivery.setUserId(a.getUserId());
            delivery.setAddress(a.getAddress());
            delivery.setId(a.getId());
            delivery.setOrderRef(a.getOrderRef());
            return delivery;
        }).toList();
    }

    @Override
    public Delivery deleteAddress(String addressId) {
        Optional<AddressEntity> addressEntityOptional = mongoAddressRepository.findById(addressId);
        addressEntityOptional.orElseThrow(() -> new DeliveryException(HttpStatus.NOT_FOUND.value(), "Address with id: " + addressId
                + " not found!"));

        mongoAddressRepository.delete(addressEntityOptional.get());

        Delivery delivery = new Delivery();
        delivery.setAddress(addressEntityOptional.get().getAddress());
        delivery.setUserId(addressEntityOptional.get().getUserId());
        delivery.setOrderRef(addressEntityOptional.get().getOrderRef());

        return delivery;
    }
}
