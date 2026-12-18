package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.builder.CallBuilder;
import com.github.sam260803.hackhub.entity.Call;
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
@RequestMapping("/api/calls")
@Tag(name = "Call", description = "Gestione delle call tra mentori e team")
public class BoundaryProponiCall {
    private final GestoreProponiCall gestore;

    public BoundaryProponiCall(GestoreProponiCall gestore) {
        this.gestore = gestore;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Proponi call",
            description = "Propone una call per un ticket aperto, assegnato al mentore indicato, "
                    + "con data futura compresa nel periodo dell'hackathon in corso.")
    @ApiResponse(responseCode = "201", description = "Call proposta")
    @ApiResponse(responseCode = "400", description = "Dati della call non validi")
    @ApiResponse(responseCode = "409", description = "Ticket o hackathon non validi")
    public Map<String, String> proponiCall(@RequestBody Call data) {
        CallBuilder builder = new CallBuilder()
                .ticket(data.getTicket())
                .dataInizio(data.getDataInizio())
                .nota(data.getDescrizione())
                .mentore(data.getMentore());

        gestore.proponiCall(builder);
        return Map.of("message", "Call proposta");
    }
}
