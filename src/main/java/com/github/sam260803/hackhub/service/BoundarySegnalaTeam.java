package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Segnalazione;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/segnalazioni")
@Tag(name = "Segnalazioni", description = "Gestione delle segnalazioni dei team")
public class BoundarySegnalaTeam {
    private final GestoreSegnalaTeam gestore;

    public BoundarySegnalaTeam(GestoreSegnalaTeam gestore) {
        this.gestore = gestore;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Segnala team",
            description = "Crea una segnalazione APERTA per un team iscritto all'hackathon da "
                    + "parte del mentore assegnato.")
    @ApiResponse(responseCode = "201", description = "Segnalazione creata")
    @ApiResponse(responseCode = "400", description = "Dati della segnalazione non validi")
    @ApiResponse(responseCode = "409", description = "Hackathon, mentore o team non validi")
    public Map<String, String> segnalaTeam(@RequestBody Segnalazione data) {
        if (data.getHackathon() == null || data.getTeam() == null
                || data.getSegnalante() == null) {
            throw new IllegalArgumentException("Hackathon, team o segnalante mancanti");
        }

        gestore.segnalaTeam(
                data.getSegnalante().getId(),
                data.getHackathon().getId(),
                data.getTeam().getNome(),
                data.getMotivo());
        return Map.of("message", "Segnalazione creata");
    }
}
