package com.benjamin.liverpool.clientes_api.infrastructure.config;

import com.benjamin.liverpool.clientes_api.application.services.ClientService;
import com.benjamin.liverpool.clientes_api.domain.ports.in.ClientUserCase;
import com.benjamin.liverpool.clientes_api.domain.ports.out.ClientRepositoryPort;
import com.benjamin.liverpool.clientes_api.infrastructure.out.api.ApiClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class ClientConfig {
    @Bean
    public ClientUserCase clientUserCase(ClientRepositoryPort clientRepositoryPort, ApiClient apiClient) {
        return new ClientService(clientRepositoryPort, apiClient);
    }
}
