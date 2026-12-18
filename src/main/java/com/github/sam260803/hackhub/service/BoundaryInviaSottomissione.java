package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Sottomissione;
import com.github.sam260803.hackhub.repository.SottomissioneRepository;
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
@RequestMapping("/api/sottomissioni")
@Tag(name = "Sottomissioni", description = "Gestione delle sottomissioni dei team")
public class BoundaryInviaSottomissione {
    private final GestoreInviaSottomissione gestore;
    private final SottomissioneRepository sottomissioneRepository;

    public BoundaryInviaSottomissione(GestoreInviaSottomissione gestore,
                                      SottomissioneRepository sottomissioneRepository) {
        this.gestore = gestore;
        this.sottomissioneRepository = sottomissioneRepository;
    }

    @PostMapping("/{idSottomissione}/invio")
    @Operation(summary = "Invia sottomissione",
            description = "Invia la sottomissione in bozza indicata.")
    @ApiResponse(responseCode = "200", description = "Sottomissione inviata")
    @ApiResponse(responseCode = "400", description = "Sottomissione inesistente")
    @ApiResponse(responseCode = "409", description = "Hackathon non in corso o nessuna bozza")
    public Map<String, String> inviaSottomissione(
            @Parameter(description = "Identificativo della sottomissione")
            @PathVariable int idSottomissione) {
        Sottomissione sottomissione = sottomissioneRepository.getSottomissione(idSottomissione);
        if (sottomissione == null) {
            throw new IllegalArgumentException("Sottomissione inesistente");
        }
        gestore.inviaSottomissione(sottomissione);
        return Map.of("message", "Sottomissione inviata");
    }
}
