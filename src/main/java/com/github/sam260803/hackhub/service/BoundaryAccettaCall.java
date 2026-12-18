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
@RequestMapping("/api/calls")
@Tag(name = "Call", description = "Gestione delle call tra mentori e team")
public class BoundaryAccettaCall {
    private final GestoreAccettaCall gestore;

    public BoundaryAccettaCall(GestoreAccettaCall gestore) {
        this.gestore = gestore;
    }

    @PostMapping("/{idCall}/accettazione/{idMembro}")
    @Operation(summary = "Accetta call",
            description = "Accetta la call indicata prenotando lo slot sul sistema di calendar.")
    @ApiResponse(responseCode = "200", description = "Call accettata")
    @ApiResponse(responseCode = "400", description = "Call non valida")
    @ApiResponse(responseCode = "409", description = "Team o calendar non validi")
    public Map<String, String> accettaCall(
            @Parameter(description = "Identificativo della call") @PathVariable int idCall,
            @Parameter(description = "Identificativo del membro del team")
            @PathVariable int idMembro) {
        gestore.accettaCall(idMembro, idCall);
        return Map.of("message", "Call accettata");
    }
}
