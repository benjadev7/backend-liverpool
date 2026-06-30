package com.benjamin.liverpool.entregas_api.infrastructure.config;

import com.benjamin.liverpool.entregas_api.application.services.DeliveryService;
import com.benjamin.liverpool.entregas_api.domain.ports.in.DeliveryUserCase;
import com.benjamin.liverpool.entregas_api.domain.ports.out.ClientRepositoryPort;
import com.benjamin.liverpool.entregas_api.domain.ports.out.AddressRepositoryPort;
import com.benjamin.liverpool.entregas_api.infrastructure.out.api.ApiClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DeliveryConfig {
    @Bean
    public DeliveryUserCase deliveryService(AddressRepositoryPort repositoryPort,
                                            ClientRepositoryPort clientRepositoryPort,
                                            ApiClient apiClient) {
        return new DeliveryService(repositoryPort, clientRepositoryPort, apiClient);
    }
}
