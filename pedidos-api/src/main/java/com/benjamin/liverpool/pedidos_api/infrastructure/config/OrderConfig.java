package com.benjamin.liverpool.pedidos_api.infrastructure.config;

import com.benjamin.liverpool.pedidos_api.application.services.OrderService;
import com.benjamin.liverpool.pedidos_api.domain.ports.in.OrderUserCase;
import com.benjamin.liverpool.pedidos_api.domain.ports.out.ClientRepositoryPort;
import com.benjamin.liverpool.pedidos_api.domain.ports.out.ApiClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrderConfig {

    @Bean
    public OrderUserCase orderUserCase(ClientRepositoryPort clientRepositoryPort,
                                       ApiClient apiClient) {
        return new OrderService(clientRepositoryPort, apiClient);
    }
}
