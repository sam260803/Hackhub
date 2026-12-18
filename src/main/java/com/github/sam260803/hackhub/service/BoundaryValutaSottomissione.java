package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Valutazione;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sottomissioni")
@Tag(name = "Valutazioni", description = "Valutazione delle sottomissioni da parte del Giudice")
public class BoundaryValutaSottomissione {
    private final GestoreValutaSottomissione gestore;

    public BoundaryValutaSottomissione(GestoreValutaSottomissione gestore) {
        this.gestore = gestore;
    }

    @PostMapping("/{idSottomissione}/valutazione")
    @Operation(summary = "Valuta sottomissione",
            description = "Assegna un giudizio e un punteggio alla sottomissione indicata.")
    @ApiResponse(responseCode = "200", description = "Sottomissione valutata")
    @ApiResponse(responseCode = "400", description = "Punteggio o giudizio non validi")
    @ApiResponse(responseCode = "409", description = "Hackathon non in valutazione")
    public Map<String, String> valutaSottomissione(
            @Parameter(description = "Identificativo della sottomissione")
            @PathVariable int idSottomissione,
            @RequestBody Valutazione data) {
        gestore.valutaSottomissione(
                idSottomissione, data.getGiudizio(), data.getPunteggio());
        return Map.of("message", "Sottomissione valutata");
    }
}
