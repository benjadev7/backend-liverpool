package com.benjamin.liverpool.entregas_api.infrastructure.out.database;

import com.benjamin.liverpool.entregas_api.domain.models.Client;
import com.benjamin.liverpool.entregas_api.domain.ports.out.ClientRepositoryPort;
import com.benjamin.liverpool.entregas_api.infrastructure.out.database.entities.ClientEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Controller
@AllArgsConstructor
public class ClientRepositoryAdapter implements ClientRepositoryPort {
    private final MongoClientRepository clientRepository;

    @Override
    public Optional<Client> findByUserId(String userId) {
        Optional<ClientEntity> clientOptional = clientRepository.findByUserId(userId);
        if (clientOptional.isEmpty()) return Optional.empty();

        ClientEntity clientEntity = clientOptional.get();
        Client client = new Client();
        client.setId(clientEntity.getId());
        client.setName(clientEntity.getName());
        client.setEmail(clientEntity.getEmail());
        client.setFirstName(client.getFirstName());
        client.setLastName(clientEntity.getLastName());
        client.setUserId(clientEntity.getUserId());


        return Optional.of(client);
    }
}
