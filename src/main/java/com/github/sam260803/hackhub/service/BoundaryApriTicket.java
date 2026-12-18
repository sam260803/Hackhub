package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.builder.TicketBuilder;
import com.github.sam260803.hackhub.entity.StatoTicket;
import com.github.sam260803.hackhub.entity.Ticket;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tickets")
@Tag(name = "Ticket", description = "Gestione dei ticket di supporto dei team")
public class BoundaryApriTicket {
    private final GestoreApriTicket gestore;

    public BoundaryApriTicket(GestoreApriTicket gestore) {
        this.gestore = gestore;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Apri ticket",
            description = "Apre un ticket di supporto per il team del membro indicato "
                    + "nell'hackathon in corso.")
    @ApiResponse(responseCode = "201", description = "Ticket aperto")
    @ApiResponse(responseCode = "400", description = "Dati del ticket non validi")
    @ApiResponse(responseCode = "409", description = "Team o hackathon non validi")
    public Map<String, String> apriTicket(@RequestBody Ticket data) {
        TicketBuilder builder = new TicketBuilder()
                .titolo(data.getTitolo())
                .descrizione(data.getDescrizione())
                .stato(StatoTicket.APERTO)
                .hackathon(data.getHackathon())
                .autore(data.getAutore());

        gestore.apriTicket(builder);
        return Map.of("message", "Ticket aperto");
    }
}
