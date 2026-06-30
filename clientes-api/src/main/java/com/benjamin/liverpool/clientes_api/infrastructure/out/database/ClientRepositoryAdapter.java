package com.benjamin.liverpool.clientes_api.infrastructure.out.database;

import com.benjamin.liverpool.clientes_api.domain.models.Client;
import com.benjamin.liverpool.clientes_api.domain.ports.out.ClientRepositoryPort;
import com.benjamin.liverpool.clientes_api.infrastructure.out.database.entities.ClientEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class ClientRepositoryAdapter implements ClientRepositoryPort {
    private final MongoClientRepository mongoClientRepository;

    @Override
    public Client save(Client client) {
        ClientEntity clientEntity = new ClientEntity();

        clientEntity.setUserId(client.getUserId());
        clientEntity.setName(client.getName());
        clientEntity.setFirstName(client.getFirstName());
        clientEntity.setLastName(client.getLastName());
        clientEntity.setEmail(client.getEmail());

        if (client.getId() != null && !client.getId().isEmpty())
            clientEntity.setId(client.getId());

        ClientEntity savedClient = mongoClientRepository.save(clientEntity);

        client.setId(savedClient.getId());

        return client;
    }

    @Override
    public Optional<Client> findById(String id) {
        Optional<ClientEntity> clientEntity = mongoClientRepository.findById(id);

        if (clientEntity.isEmpty()) return Optional.empty();

        ClientEntity clientBD = clientEntity.get();

        Client response = new Client();
        response.setName(clientBD.getName());
        response.setEmail(clientBD.getEmail());
        response.setId(clientBD.getId());
        response.setUserId(clientBD.getUserId());
        response.setLastName(clientBD.getLastName());
        response.setFirstName(clientBD.getFirstName());

        return Optional.of(response);
    }

    @Override
    public void deleteById(String id) {
        mongoClientRepository.deleteById(id);
    }

    @Override
    public List<Client> findAll() {
        List<ClientEntity> clientEntities = mongoClientRepository.findAll();

        return clientEntities.stream().map(c -> {
            Client client = new Client();
            client.setFirstName(c.getFirstName());
            client.setName(c.getName());
            client.setEmail(c.getEmail());
            client.setUserId(c.getUserId());
            client.setId(c.getId());
            client.setLastName(c.getLastName());
            return client;
        }).toList();
    }
}
