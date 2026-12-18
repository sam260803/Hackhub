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
@Tag(name = "Pagamento", description = "Erogazione del premio al team vincitore")
public class BoundaryInviaPagamento {
    private final GestoreInviaPagamento gestore;

    public BoundaryInviaPagamento(GestoreInviaPagamento gestore) {
        this.gestore = gestore;
    }

    @PostMapping("/{idHackathon}/pagamento/{idOrganizzatore}")
    @Operation(summary = "Invia pagamento",
            description = "Eroga il premio al team vincitore di un hackathon Concluso e archivia "
                    + "l'hackathon.")
    @ApiResponse(responseCode = "200", description = "Pagamento eseguito")
    @ApiResponse(responseCode = "400", description = "Hackathon inesistente")
    @ApiResponse(responseCode = "409", description = "Stato, vincitore o organizzatore non validi")
    public Map<String, String> inviaPagamento(
            @Parameter(description = "Identificativo dell'hackathon") @PathVariable int idHackathon,
            @Parameter(description = "Identificativo dell'organizzatore")
            @PathVariable int idOrganizzatore) {
        gestore.inviaPagamento(idHackathon, idOrganizzatore);
        return Map.of("message", "Pagamento eseguito");
    }
}
