package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.Ticket;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Ticket", description = "Gestione dei ticket di supporto dei team")
public class BoundaryVisualizzaTicket {
    private final GestoreVisualizzaTicket gestore;

    public BoundaryVisualizzaTicket(GestoreVisualizzaTicket gestore) {
        this.gestore = gestore;
    }

    @GetMapping("/api/membri-staff/{idMentore}/hackathons")
    @Operation(summary = "Hackathon del mentore",
            description = "Restituisce gli hackathon assegnati al mentore indicato.")
    @ApiResponse(responseCode = "200", description = "Elenco degli hackathon del mentore")
    public List<Hackathon> visualizzaHackathon(
            @Parameter(description = "Identificativo del mentore") @PathVariable int idMentore) {
        return gestore.visualizzaHackathon(idMentore);
    }

    @GetMapping("/api/hackathons/{idHackathon}/tickets")
    @Operation(summary = "Visualizza ticket",
            description = "Restituisce i ticket aperti relativi all'hackathon indicato.")
    @ApiResponse(responseCode = "200", description = "Elenco dei ticket aperti")
    public List<Ticket> visualizzaTicket(
            @Parameter(description = "Identificativo dell'hackathon")
            @PathVariable int idHackathon) {
        return gestore.visualizzaTicket(idHackathon);
    }
}
