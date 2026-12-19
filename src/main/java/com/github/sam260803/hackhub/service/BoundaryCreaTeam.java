package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.builder.TeamBuilder;
import com.github.sam260803.hackhub.entity.Team;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/teams")
@Tag(name = "Team", description = "Gestione dei team")
public class BoundaryCreaTeam {
    private final GestoreCreaTeam gestore;

    public BoundaryCreaTeam(GestoreCreaTeam gestore) {
        this.gestore = gestore;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crea team",
            description = "Crea un nuovo team con il creatore e invia gli inviti agli utenti "
                    + "indicati.")
    @ApiResponse(responseCode = "201", description = "Team creato")
    @ApiResponse(responseCode = "400", description = "Dati del team non validi")
    public Map<String, String> creaTeam(@RequestBody Team data) {
        TeamBuilder builder = new TeamBuilder()
                .nome(data.getNome())
                .creatore(data.getCreatore())
                .dataCreazione(LocalDateTime.now())
                .membro(data.getMembri() == null ? List.of() : data.getMembri());

        gestore.creaTeam(builder);
        return Map.of("message", "Team creato");
    }
}
