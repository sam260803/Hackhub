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
                        + "hackathon, team, sottomissioni, ticket, call e segnalazioni. "
                        + "Dati demo: staff id 1=Organizzatore, 2=Giudice, 3=Mentore, "
                        + "4=Giudice2, 5=Mentore2, 6=Mentore3, 7=Organizzatore2; "
                        + "utenti id 1=Mario, 2=Luigi (team Alpha), 3=Anna, 4=Paolo "
                        + "(team Beta), 5=Giulia, 6=Marco (senza team); hackathon id "
                        + "1=In Iscrizione, 2=In Corso, 3=In Valutazione, 4=Concluso."));
    }
}
