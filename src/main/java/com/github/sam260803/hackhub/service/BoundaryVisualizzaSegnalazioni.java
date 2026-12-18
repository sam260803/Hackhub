package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Segnalazione;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hackathons")
@Tag(name = "Segnalazioni", description = "Gestione delle segnalazioni dei team")
public class BoundaryVisualizzaSegnalazioni {
    private final GestoreVisualizzaSegnalazioni gestore;

    public BoundaryVisualizzaSegnalazioni(GestoreVisualizzaSegnalazioni gestore) {
        this.gestore = gestore;
    }

    @GetMapping("/{idHackathon}/segnalazioni/{idOrganizzatore}")
    @Operation(summary = "Visualizza segnalazioni",
            description = "Restituisce le segnalazioni dell'hackathon se organizzato "
                    + "dall'organizzatore indicato.")
    @ApiResponse(responseCode = "200", description = "Elenco delle segnalazioni")
    @ApiResponse(responseCode = "400", description = "Hackathon inesistente")
    @ApiResponse(responseCode = "409", description = "Hackathon non organizzato dall'organizzatore")
    public List<Segnalazione> visualizzaSegnalazioni(
            @Parameter(description = "Identificativo dell'hackathon") @PathVariable int idHackathon,
            @Parameter(description = "Identificativo dell'organizzatore")
            @PathVariable int idOrganizzatore) {
        return gestore.visualizzaSegnalazioni(idHackathon, idOrganizzatore);
    }
}
