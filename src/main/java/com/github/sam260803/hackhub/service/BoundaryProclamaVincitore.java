package com.github.sam260803.hackhub.service;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hackathons")
@Tag(name = "Hackathon", description = "Gestione e consultazione degli hackathon")
public class BoundaryProclamaVincitore {
    private final GestoreProclamaVincitore gestore;

    public BoundaryProclamaVincitore(GestoreProclamaVincitore gestore) {
        this.gestore = gestore;
    }

    @PostMapping("/{idHackathon}/vincitore")
    @Operation(summary = "Proclama vincitore",
            description = "Proclama il team vincitore dell'hackathon, che deve essere in stato "
                    + "InValutazione con tutte le sottomissioni inviate già valutate.")
    @ApiResponse(responseCode = "200", description = "Vincitore proclamato")
    @ApiResponse(responseCode = "400", description = "Hackathon o team non validi")
    @ApiResponse(responseCode = "409", description = "Stato o sottomissioni non compatibili")
    public Map<String, String> proclamaVincitore(
            @Parameter(description = "Identificativo dell'hackathon") @PathVariable int idHackathon,
            @Parameter(description = "Nome del team vincitore") @RequestParam String nomeTeam) {
        gestore.proclamaVincitore(idHackathon, nomeTeam);
        return Map.of("message", "Vincitore proclamato");
    }
}
