package com.github.sam260803.hackhub.service;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hackathons")
@Tag(name = "Hackathon", description = "Gestione e consultazione degli hackathon")
public class BoundaryAggiungiStaff {
    private final GestoreAggiungiStaff gestore;

    public BoundaryAggiungiStaff(GestoreAggiungiStaff gestore) {
        this.gestore = gestore;
    }

    @PostMapping("/{idHackathon}/staff/{idStaff}")
    @Operation(summary = "Aggiungi staff",
            description = "Aggiunge un Giudice o un Mentore all'hackathon indicato.")
    @ApiResponse(responseCode = "200", description = "Staff aggiunto")
    @ApiResponse(responseCode = "400", description = "Staff o ruolo non validi")
    @ApiResponse(responseCode = "409", description = "Stato dell'hackathon non compatibile")
    public Map<String, String> aggiungiStaff(
            @Parameter(description = "Identificativo dell'hackathon") @PathVariable int idHackathon,
            @Parameter(description = "Identificativo del membro dello staff")
            @PathVariable int idStaff) {
        gestore.aggiungiStaff(idStaff, idHackathon);
        return Map.of("message", "Staff aggiunto all'hackathon");
    }
}
