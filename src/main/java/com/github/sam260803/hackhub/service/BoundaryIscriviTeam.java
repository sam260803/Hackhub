package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Hackathon;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hackathons")
@Tag(name = "Iscrizioni", description = "Iscrizione dei team agli hackathon")
public class BoundaryIscriviTeam {
    private final GestoreIscriviTeam gestore;

    public BoundaryIscriviTeam(GestoreIscriviTeam gestore) {
        this.gestore = gestore;
    }

    @GetMapping("/iscrivibili")
    @Operation(summary = "Hackathon iscrivibili",
            description = "Restituisce gli hackathon in stato InIscrizione.")
    @ApiResponse(responseCode = "200", description = "Elenco degli hackathon iscrivibili")
    public List<Hackathon> iscriviTeam() {
        return gestore.iscriviTeam();
    }

    @PostMapping("/{idHackathon}/iscrizioni/{idMembro}")
    @Operation(summary = "Iscrivi team",
            description = "Iscrive il team del membro indicato all'hackathon.")
    @ApiResponse(responseCode = "200", description = "Team iscritto")
    @ApiResponse(responseCode = "400", description = "Hackathon inesistente")
    @ApiResponse(responseCode = "409", description = "Iscrizione non valida")
    public Map<String, String> iscriviTeam(
            @Parameter(description = "Identificativo dell'hackathon") @PathVariable int idHackathon,
            @Parameter(description = "Identificativo del membro del team")
            @PathVariable int idMembro) {
        gestore.iscriviTeam(idMembro, idHackathon);
        return Map.of("message", "Team iscritto all'hackathon");
    }
}
