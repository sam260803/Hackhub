package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Invito;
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
@RequestMapping("/api/inviti")
@Tag(name = "Inviti", description = "Gestione degli inviti ai team")
public class BoundaryAccettaInvito {
    private final GestoreAccettaInvito gestore;

    public BoundaryAccettaInvito(GestoreAccettaInvito gestore) {
        this.gestore = gestore;
    }

    @PostMapping("/{idInvito}/accettazione")
    @Operation(summary = "Accetta invito",
            description = "Accetta l'invito indicato e aggiunge l'utente al team.")
    @ApiResponse(responseCode = "200", description = "Invito accettato")
    @ApiResponse(responseCode = "400", description = "Invito inesistente")
    @ApiResponse(responseCode = "409",
            description = "Invito non più pendente o utente già in un team")
    public Map<String, String> accettaInvito(
            @Parameter(description = "Identificativo dell'invito") @PathVariable int idInvito) {
        Invito invito = new Invito();
        invito.setId(idInvito);
        gestore.accettaInvito(invito);
        return Map.of("message", "Invito accettato");
    }
}
