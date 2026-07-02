package com.benjamin.liverpool.clientes_api.application.services;

import com.benjamin.liverpool.clientes_api.domain.exceptions.ClientException;
import com.benjamin.liverpool.clientes_api.domain.models.Client;
import com.benjamin.liverpool.clientes_api.domain.ports.out.ApiClient;
import com.benjamin.liverpool.clientes_api.domain.ports.out.ClientRepositoryPort;
import com.benjamin.liverpool.clientes_api.infrastructure.out.api.dto.OrderResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DuplicateKeyException;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClientServiceTest {

    @Mock
    private ClientRepositoryPort repositoryPort;

    @Mock
    private ApiClient apiClient;

    private ClientService clientService;

    @BeforeEach
    void setUp() {
        clientService = new ClientService(repositoryPort, apiClient);
    }

    @Test
    void createClient_shouldSaveAndReturnClient() {
        Client client = clientOf("u1", "Ana");
        when(repositoryPort.save(client)).thenReturn(client);

        Client result = clientService.createClient(client);

        assertThat(result).isSameAs(client);
        verify(repositoryPort).save(client);
    }

    @Test
    void createClient_shouldThrowClientException_whenEmailIsDuplicated() {
        Client client = clientOf("u1", "Ana");
        when(repositoryPort.save(client)).thenThrow(new DuplicateKeyException("dup key"));

        assertThatThrownBy(() -> clientService.createClient(client))
                .isInstanceOf(ClientException.class)
                .hasMessage("Error email duplicated!");
    }

    @Test
    void updateClient_shouldUpdateExistingClientFields() {
        Client existing = clientOf("u1", "Ana");
        existing.setId("1");
        Client changes = clientOf("u1", "Ana Maria");

        when(repositoryPort.findById("1")).thenReturn(Optional.of(existing));
        when(repositoryPort.save(any(Client.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Client result = clientService.updateClient("1", changes);

        assertThat(result.getId()).isEqualTo("1");
        assertThat(result.getName()).isEqualTo("Ana Maria");
    }

    @Test
    void updateClient_shouldThrowClientException_whenClientNotFound() {
        when(repositoryPort.findById("missing")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> clientService.updateClient("missing", clientOf("u1", "Ana")))
                .isInstanceOf(ClientException.class);

        verify(repositoryPort, never()).save(any());
    }

    @Test
    void deleteClient_shouldDeleteAndHideId() {
        Client existing = clientOf("u1", "Ana");
        existing.setId("1");
        when(repositoryPort.findById("1")).thenReturn(Optional.of(existing));

        Client result = clientService.deleteClient("1");

        verify(repositoryPort).deleteById("1");
        assertThat(result.getId()).isNull();
    }

    @Test
    void deleteClient_shouldThrowClientException_whenClientNotFound() {
        when(repositoryPort.findById("missing")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> clientService.deleteClient("missing"))
                .isInstanceOf(ClientException.class);

        verify(repositoryPort, never()).deleteById(any());
    }

    @Test
    void findClient_shouldReturnClientWithOrdersMatchingItsUserId() {
        Client existing = clientOf("u1", "Ana");
        existing.setId("1");
        when(repositoryPort.findById("1")).thenReturn(Optional.of(existing));
        when(apiClient.fetchOrders()).thenReturn(List.of(
                orderOf("ORD-1", "u1"),
                orderOf("ORD-2", "u2"),
                orderOf("ORD-3", "u1")
        ));

        Client result = clientService.findClient("1");

        assertThat(result.getOrders()).containsExactly("ORD-1", "ORD-3");
    }

    @Test
    void findClient_shouldThrowClientException_whenClientNotFound() {
        when(repositoryPort.findById("missing")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> clientService.findClient("missing"))
                .isInstanceOf(ClientException.class);
    }

    @Test
    void findAll_shouldReturnAllClientsFromRepository() {
        List<Client> clients = List.of(clientOf("u1", "Ana"), clientOf("u2", "Beto"));
        when(repositoryPort.findAll()).thenReturn(clients);

        List<Client> result = clientService.findAll();

        assertThat(result).isEqualTo(clients);
    }

    private Client clientOf(String userId, String name) {
        Client client = new Client();
        client.setUserId(userId);
        client.setName(name);
        client.setEmail(userId + "@liverpool.com");
        return client;
    }

    private OrderResponse orderOf(String orderRef, String userId) {
        return new OrderResponse(orderRef, userId, "app", "PENDIENTE", false, false, List.of(), "Centro", "id-" + orderRef);
    }
}
