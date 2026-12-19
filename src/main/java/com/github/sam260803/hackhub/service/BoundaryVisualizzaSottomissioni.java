package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Sottomissione;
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
@Tag(name = "Sottomissioni", description = "Gestione delle sottomissioni dei team")
public class BoundaryVisualizzaSottomissioni {
    private final GestoreVisualizzaSottomissioni gestore;

    public BoundaryVisualizzaSottomissioni(GestoreVisualizzaSottomissioni gestore) {
        this.gestore = gestore;
    }

    @GetMapping("/{idHackathon}/sottomissioni")
    @Operation(summary = "Visualizza sottomissioni",
            description = "Restituisce le sottomissioni inviate relative all'hackathon indicato.")
    @ApiResponse(responseCode = "200", description = "Elenco delle sottomissioni inviate")
    public List<Sottomissione> visualizzaSottomissioni(
            @Parameter(description = "Identificativo dell'hackathon")
            @PathVariable int idHackathon) {
        return gestore.visualizzaSottomissioni(idHackathon);
    }
}
