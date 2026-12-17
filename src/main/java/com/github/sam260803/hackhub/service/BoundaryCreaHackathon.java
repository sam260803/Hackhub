package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.builder.HackathonBuilder;
import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.MembroStaff;
import com.github.sam260803.hackhub.repository.MembroStaffRepository;
import com.github.sam260803.hackhub.state.InIscrizione;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hackathons")
@Tag(name = "Hackathon", description = "Gestione e consultazione degli hackathon")
public class BoundaryCreaHackathon {
    private final GestoreCreaHackathon gestore;
    private final MembroStaffRepository membroStaffRepository;

    public BoundaryCreaHackathon(GestoreCreaHackathon gestore,
                                 MembroStaffRepository membroStaffRepository) {
        this.gestore = gestore;
        this.membroStaffRepository = membroStaffRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crea hackathon",
            description = "Crea un nuovo hackathon in stato InIscrizione. Organizzatore, giudice e "
                    + "mentori devono essere indicati tramite i rispettivi id.")
    @ApiResponse(responseCode = "201", description = "Hackathon creato")
    @ApiResponse(responseCode = "400", description = "Dati dell'hackathon non validi")
    public Map<String, String> creaHackathon(@RequestBody Hackathon data) {
        MembroStaff organizzatore = risolviStaff(data.getOrganizzatore());
        MembroStaff giudice = risolviStaff(data.getGiudice());

        List<MembroStaff> mentori = new ArrayList<>();
        if (data.getMentori() != null) {
            for (MembroStaff mentore : data.getMentori()) {
                mentori.add(risolviStaff(mentore));
            }
        }

        HackathonBuilder builder = new HackathonBuilder()
                .nome(data.getNome())
                .regolamento(data.getRegolamento())
                .luogo(data.getLuogo())
                .scadenzaIscrizioni(data.getScadenzaIscrizioni())
                .dataInizio(data.getDataInizio())
                .dataFine(data.getDataFine())
                .premio(data.getPremio())
                .numMaxTeam(data.getNumMaxTeam())
                .stato(new InIscrizione())
                .organizzatore(organizzatore)
                .giudice(giudice)
                .mentori(mentori);

        gestore.creaHackathon(builder);
        return Map.of("message", "Hackathon creato");
    }

    private MembroStaff risolviStaff(MembroStaff staff) {
        if (staff == null) {
            return null;
        }
        return membroStaffRepository.getStaff(staff.getId());
    }
}
