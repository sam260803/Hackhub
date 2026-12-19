package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Valutazione;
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
@Tag(name = "Classifica", description = "Consultazione della classifica di un hackathon")
public class BoundaryVisualizzaClassifica {
    private final GestoreVisualizzaClassifica gestore;

    public BoundaryVisualizzaClassifica(GestoreVisualizzaClassifica gestore) {
        this.gestore = gestore;
    }

    @GetMapping("/{idHackathon}/classifica")
    @Operation(summary = "Visualizza classifica",
            description = "Restituisce la classifica dell'hackathon (in stato InValutazione o "
                    + "Concluso) ordinata per punteggio decrescente.")
    @ApiResponse(responseCode = "200", description = "Classifica dell'hackathon")
    @ApiResponse(responseCode = "400", description = "Hackathon inesistente")
    @ApiResponse(responseCode = "409", description = "Hackathon non in valutazione o concluso")
    public List<Valutazione> visualizzaClassifica(
            @Parameter(description = "Identificativo dell'hackathon")
            @PathVariable int idHackathon) {
        return gestore.visualizzaClassifica(idHackathon);
    }
}
