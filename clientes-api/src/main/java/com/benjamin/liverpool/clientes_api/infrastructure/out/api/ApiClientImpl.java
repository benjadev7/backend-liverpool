package com.benjamin.liverpool.clientes_api.infrastructure.out.api;

import com.benjamin.liverpool.clientes_api.domain.ports.out.ApiClient;
import com.benjamin.liverpool.clientes_api.infrastructure.out.api.dto.ItemResponse;
import com.benjamin.liverpool.clientes_api.infrastructure.out.api.dto.OrderResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
@Slf4j
public class ApiClientImpl implements ApiClient {

    private final WebClient webClient;

    public ApiClientImpl(WebClient.Builder webClientBuilder,
                         @Value("${app.api.api-url}") String apiUrl) {
        log.info("Url de API: {}", apiUrl);
        this.webClient = webClientBuilder.baseUrl(apiUrl).build();
    }


    @Override
    public List<OrderResponse> fetchOrders() {
        return this.webClient.get().uri("/pedidos")
                .retrieve().bodyToFlux(OrderResponse.class).collectList().block();
    }

    @Override
    public List<ItemResponse> fetchItems() {
        return this.webClient.get().uri("/items")
                .retrieve().bodyToFlux(ItemResponse.class).collectList().block();
    }

}
