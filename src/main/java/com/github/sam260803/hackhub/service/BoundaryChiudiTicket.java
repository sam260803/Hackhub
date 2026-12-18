package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Ticket;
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
@RequestMapping("/api/tickets")
@Tag(name = "Ticket", description = "Gestione dei ticket di supporto dei team")
public class BoundaryChiudiTicket {
    private final GestoreChiudiTicket gestore;

    public BoundaryChiudiTicket(GestoreChiudiTicket gestore) {
        this.gestore = gestore;
    }

    @PostMapping("/{idTicket}/chiusura")
    @Operation(summary = "Chiudi ticket",
            description = "Chiude il ticket indicato se è aperto e l'hackathon è in corso.")
    @ApiResponse(responseCode = "200", description = "Ticket chiuso")
    @ApiResponse(responseCode = "400", description = "Ticket inesistente")
    @ApiResponse(responseCode = "409", description = "Ticket non aperto o hackathon non in corso")
    public Map<String, String> chiudiTicket(
            @Parameter(description = "Identificativo del ticket") @PathVariable int idTicket) {
        Ticket ticket = new Ticket();
        ticket.setId(idTicket);
        gestore.chiudiTicket(ticket);
        return Map.of("message", "Ticket chiuso");
    }
}
