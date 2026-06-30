package com.benjamin.liverpool.entregas_api.domain.ports.out;


import com.benjamin.liverpool.entregas_api.domain.models.Client;

import java.util.List;
import java.util.Optional;

public interface ClientRepositoryPort {
    Optional<Client> findByUserId(String id);
}
