package com.benjamin.liverpool.clientes_api.infrastructure.out.database;

import com.benjamin.liverpool.clientes_api.domain.models.Client;
import com.benjamin.liverpool.clientes_api.infrastructure.out.database.entities.ClientEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MongoClientRepository extends MongoRepository<ClientEntity, String> {
}
