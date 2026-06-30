package com.benjamin.liverpool.clientes_api.domain.ports.out;

import com.benjamin.liverpool.clientes_api.domain.models.Client;

import java.util.List;
import java.util.Optional;

public interface ClientRepositoryPort {
    Client save(Client client);
    Optional<Client> findById(String id);
    void deleteById(String id);
    List<Client> findAll();
}
