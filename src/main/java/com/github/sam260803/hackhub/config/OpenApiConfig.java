package com.github.sam260803.hackhub.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI hackhubOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("HackHub API")
                .version("1.0")
                .description("API REST della piattaforma HackHub per la gestione di "
                        + "hackathon, team, sottomissioni, ticket, call e segnalazioni."));
    }
}
