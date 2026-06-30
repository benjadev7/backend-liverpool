package com.benjamin.liverpool.pedidos_api.domain.ports.out;



import com.benjamin.liverpool.pedidos_api.domain.models.Client;

import java.util.Optional;

public interface ClientRepositoryPort {
    Optional<Client> findByUserId(String id);
}
