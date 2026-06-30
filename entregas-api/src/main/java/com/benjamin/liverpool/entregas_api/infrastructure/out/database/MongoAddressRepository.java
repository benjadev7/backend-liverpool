package com.benjamin.liverpool.entregas_api.infrastructure.out.database;

import com.benjamin.liverpool.entregas_api.infrastructure.out.database.entities.AddressEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MongoAddressRepository extends MongoRepository<AddressEntity, String> {
    List<AddressEntity> findByUserId(String userId);
}
