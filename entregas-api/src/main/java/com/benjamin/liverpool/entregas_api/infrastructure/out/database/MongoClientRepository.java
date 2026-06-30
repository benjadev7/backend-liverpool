package com.benjamin.liverpool.entregas_api.infrastructure.out.database;

import com.benjamin.liverpool.entregas_api.infrastructure.out.database.entities.ClientEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MongoClientRepository extends MongoRepository<ClientEntity, String> {
    Optional<ClientEntity> findByUserId(String userId);
}
