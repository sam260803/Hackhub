package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Invito;
import com.github.sam260803.hackhub.entity.Utente;
import com.github.sam260803.hackhub.repository.UtenteRepository;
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
@RequestMapping("/api/utenti")
@Tag(name = "Inviti", description = "Gestione degli inviti ai team")
public class BoundaryVisualizzaInviti {
    private final GestoreVisualizzaInviti gestore;
    private final UtenteRepository utenteRepository;

    public BoundaryVisualizzaInviti(GestoreVisualizzaInviti gestore,
                                    UtenteRepository utenteRepository) {
        this.gestore = gestore;
        this.utenteRepository = utenteRepository;
    }

    @GetMapping("/{idUtente}/inviti")
    @Operation(summary = "Visualizza inviti",
            description = "Restituisce gli inviti pendenti dell'utente indicato.")
    @ApiResponse(responseCode = "200", description = "Elenco degli inviti pendenti")
    @ApiResponse(responseCode = "400", description = "Utente inesistente")
    public List<Invito> visualizzaInviti(
            @Parameter(description = "Identificativo dell'utente") @PathVariable int idUtente) {
        Utente utente = utenteRepository.getUtente(idUtente);
        return gestore.visualizzaInviti(utente);
    }
}
