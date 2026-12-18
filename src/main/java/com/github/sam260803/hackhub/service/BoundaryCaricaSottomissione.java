package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.builder.SottomissioneBuilder;
import com.github.sam260803.hackhub.entity.Sottomissione;
import com.github.sam260803.hackhub.entity.Team;
import com.github.sam260803.hackhub.entity.Utente;
import com.github.sam260803.hackhub.repository.TeamRepository;
import com.github.sam260803.hackhub.repository.UtenteRepository;
import com.github.sam260803.hackhub.state.Bozza;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDateTime;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sottomissioni")
@Tag(name = "Sottomissioni", description = "Gestione delle sottomissioni dei team")
public class BoundaryCaricaSottomissione {
    private final GestoreCaricaSottomissione gestore;
    private final UtenteRepository utenteRepository;
    private final TeamRepository teamRepository;

    public BoundaryCaricaSottomissione(GestoreCaricaSottomissione gestore,
                                       UtenteRepository utenteRepository,
                                       TeamRepository teamRepository) {
        this.gestore = gestore;
        this.utenteRepository = utenteRepository;
        this.teamRepository = teamRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Carica sottomissione",
            description = "Carica una sottomissione in bozza per l'hackathon indicato.")
    @ApiResponse(responseCode = "201", description = "Sottomissione caricata")
    @ApiResponse(responseCode = "400", description = "Dati della sottomissione non validi")
    @ApiResponse(responseCode = "409", description = "Hackathon non in corso")
    public Map<String, String> caricaSottomissione(@RequestBody Sottomissione data) {
        if (data.getHackathon() == null || data.getAutore() == null) {
            throw new IllegalArgumentException("Hackathon o autore della sottomissione mancanti");
        }

        int idAutore = data.getAutore().getId();
        Utente autore = utenteRepository.getUtente(idAutore);
        if (autore == null) {
            throw new IllegalArgumentException("Utente inesistente");
        }

        Team team = teamRepository.getTeam(idAutore);
        if (team == null) {
            throw new IllegalStateException("L'utente non appartiene a nessun team");
        }

        SottomissioneBuilder builder = new SottomissioneBuilder()
                .materiale(data.getMateriale())
                .dataCaricamento(LocalDateTime.now())
                .stato(new Bozza())
                .autore(autore)
                .team(team)
                .hackathon(data.getHackathon());

        gestore.caricaSottomissione(builder);
        return Map.of("message", "Sottomissione caricata");
    }
}
