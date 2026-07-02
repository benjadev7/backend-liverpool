package com.benjamin.liverpool.entregas_api.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI entregasApiOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Entregas API")
                        .description("Gestión de direcciones de entrega asociadas a los pedidos de un cliente.")
                        .version("v1")
                        .contact(new Contact().name("Benjamín Colín").email("benjaother@gmail.com")));
    }
}
