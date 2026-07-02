package com.benjamin.liverpool.pedidos_api.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI pedidosApiOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Pedidos API")
                        .description("Consulta y búsqueda de pedidos, combinando la información de los "
                                + "servicios externos /pedidos e /items.")
                        .version("v1")
                        .contact(new Contact().name("Benjamín Colín").email("benjaother@gmail.com")));
    }
}
