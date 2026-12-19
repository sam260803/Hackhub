package com.github.sam260803.hackhub.service;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hackathons")
@Tag(name = "Hackathon", description = "Gestione e consultazione degli hackathon")
public class BoundaryAggiornaStatoHackathon {
    private final GestoreAggiornaStatoHackathon gestore;

    public BoundaryAggiornaStatoHackathon(GestoreAggiornaStatoHackathon gestore) {
        this.gestore = gestore;
    }

    @PostMapping("/aggiorna-stato")
    @Operation(summary = "Aggiorna stato hackathon",
            description = "Avvia la verifica degli hackathon in iscrizione o in corso e ne "
                    + "aggiorna lo stato in base alle date.")
    @ApiResponse(responseCode = "200", description = "Verifica completata")
    public Map<String, String> innescaVerifica() {
        gestore.innescaVerifica();
        return Map.of("message", "Stato hackathon aggiornato");
    }

    @Scheduled(fixedDelay = 60_000)
    public void aggiornaStatoAutomatico() {
        gestore.innescaVerifica();
    }
}
