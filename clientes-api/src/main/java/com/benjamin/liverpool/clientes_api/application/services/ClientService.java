package com.benjamin.liverpool.clientes_api.application.services;

import com.benjamin.liverpool.clientes_api.domain.exceptions.ClientException;
import com.benjamin.liverpool.clientes_api.domain.models.Client;
import com.benjamin.liverpool.clientes_api.domain.ports.in.ClientUserCase;
import com.benjamin.liverpool.clientes_api.domain.ports.out.ClientRepositoryPort;
import com.benjamin.liverpool.clientes_api.infrastructure.out.api.ApiClient;
import com.benjamin.liverpool.clientes_api.infrastructure.out.api.ApiClientImpl;
import com.benjamin.liverpool.clientes_api.infrastructure.out.api.dto.OrderResponse;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public class ClientService implements ClientUserCase {
    private final ClientRepositoryPort repositoryPort;
    private final ApiClient apiClient;

    public ClientService(ClientRepositoryPort repositoryPort, ApiClient apiClient) {
        this.repositoryPort = repositoryPort;
        this.apiClient = apiClient;
    }

    @Override
    public Client createClient(Client client) {
        return saveClient(client);
    }

    @Override
    @Transactional
    public Client updateClient(String id, Client client) {
        Optional<Client> clientOptional = repositoryPort.findById(id);
        clientOptional.orElseThrow(() -> new ClientException("User with id: " + id + " is not found!"));

        Client clientToUpdated = clientOptional.get();
        clientToUpdated.setUserId(client.getUserId());
        clientToUpdated.setName(client.getName());
        clientToUpdated.setLastName(client.getLastName());
        clientToUpdated.setFirstName(client.getFirstName());
        clientToUpdated.setOrders(client.getOrders());

        return saveClient(clientToUpdated);
    }

    @Override
    @Transactional
    public Client deleteClient(String id) {
        Optional<Client> clientOptional = repositoryPort.findById(id);
        clientOptional.orElseThrow(() -> new ClientException("User with id: " + id + " is not found!"));

        repositoryPort.deleteById(id);
        // Solo se oculta el id
        clientOptional.get().setId(null);

        return clientOptional.get();
    }

    @Override
    public Client findClient(String id) {
        Optional<Client> clientOptional = repositoryPort.findById(id);
        clientOptional.orElseThrow(() -> new ClientException("User with id: " + id + " is not found!"));

        Client client = clientOptional.get();

        // se relaciona el id del usuario con la busqueda de pedidos en la API
        List<String> oderRefs = apiClient.fetchOrders().stream()
                .filter(o -> client.getUserId().equals(o.userId()))
                .map(OrderResponse::orderRef)
                .toList();


        client.setOrders(oderRefs);

        return client;
    }

    @Override
    public List<Client> findAll() {
        return repositoryPort.findAll();
    }


    private Client saveClient(Client client) {
        try {
            return repositoryPort.save(client);
        } catch (DuplicateKeyException ex) {
            throw new ClientException("Error email duplicated!");
        }
    }
}
