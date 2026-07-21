package com.example.KoalaShop.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("KoalaShop API")
                        .version("0.0.1")
                        .description("REST API documentation for KoalaShop")
                        .contact(new Contact().name("KoalaShop Team").email("dev@example.com")))
                .addServersItem(new Server().url("http://localhost:8080").description("Local server"));
    }

    @Bean
    public GroupedOpenApi publicApi() {
        return GroupedOpenApi.builder()
                .group("public")
                .packagesToScan("com.example.KoalaShop.controller")
                .build();
    }
}

