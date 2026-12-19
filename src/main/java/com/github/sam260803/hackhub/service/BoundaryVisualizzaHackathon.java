package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Hackathon;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hackathons")
@Tag(name = "Hackathon", description = "Gestione e consultazione degli hackathon")
public class BoundaryVisualizzaHackathon {
    private final GestoreVisualizzaHackathon gestore;

    public BoundaryVisualizzaHackathon(GestoreVisualizzaHackathon gestore) {
        this.gestore = gestore;
    }

    @GetMapping
    @Operation(summary = "Visualizza hackathon",
            description = "Restituisce tutti gli hackathon non archiviati con le informazioni "
                    + "pubbliche.")
    @ApiResponse(responseCode = "200", description = "Elenco degli hackathon")
    public List<Hackathon> visualizzaHackathon() {
        return gestore.visualizzaHackathon();
    }
}
