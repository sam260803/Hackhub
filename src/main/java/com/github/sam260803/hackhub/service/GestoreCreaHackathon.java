package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.builder.HackathonBuilder;
import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.MembroStaff;
import com.github.sam260803.hackhub.entity.RuoloStaff;
import com.github.sam260803.hackhub.repository.HackathonRepository;
import com.github.sam260803.hackhub.repository.MembroStaffRepository;
import com.github.sam260803.hackhub.state.InIscrizione;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestore del caso d'uso "Crea Hackathon".
 */
@Service
@Transactional
public class GestoreCreaHackathon {
    private final HackathonRepository hackathonRepository;
    private final MembroStaffRepository membroStaffRepository;

    public GestoreCreaHackathon(HackathonRepository hackathonRepository,
                                MembroStaffRepository membroStaffRepository) {
        this.hackathonRepository = hackathonRepository;
        this.membroStaffRepository = membroStaffRepository;
    }

    /**
     * Valida i dati ricevuti, crea l'hackathon tramite il builder e lo salva.
     */
    public void creaHackathon(HackathonBuilder data) {
        if (data == null) {
            throw new IllegalArgumentException("Dati dell'hackathon mancanti");
        }
        if (!validaHackathon(data)) {
            throw new IllegalArgumentException("Dati dell'hackathon non validi");
        }

        Hackathon riferimento = data.build();

        Hackathon hackathon = new HackathonBuilder()
                .nome(riferimento.getNome())
                .regolamento(riferimento.getRegolamento())
                .luogo(riferimento.getLuogo())
                .scadenzaIscrizioni(riferimento.getScadenzaIscrizioni())
                .dataInizio(riferimento.getDataInizio())
                .dataFine(riferimento.getDataFine())
                .premio(riferimento.getPremio())
                .numMaxTeam(riferimento.getNumMaxTeam())
                .stato(new InIscrizione())
                .giudice(riferimento.getGiudice())
                .mentori(riferimento.getMentori())
                .organizzatore(riferimento.getOrganizzatore())
                .build();

        hackathonRepository.salva(hackathon);
    }

    /**
     * Verifica che i dati siano completi e che lo staff selezionato esista.
     */
    public boolean validaHackathon(HackathonBuilder data) {
        if (data == null) {
            return false;
        }

        Hackathon hackathon = data.build();

        if (hackathon.getNome() == null || hackathon.getNome().isBlank()) {
            return false;
        }
        if (hackathon.getRegolamento() == null || hackathon.getRegolamento().isBlank()) {
            return false;
        }
        if (hackathon.getLuogo() == null || hackathon.getLuogo().isBlank()) {
            return false;
        }
        if (hackathon.getScadenzaIscrizioni() == null
                || hackathon.getDataInizio() == null
                || hackathon.getDataFine() == null) {
            return false;
        }
        if (hackathon.getScadenzaIscrizioni().isAfter(hackathon.getDataInizio())) {
            return false;
        }
        if (!hackathon.getDataInizio().isBefore(hackathon.getDataFine())) {
            return false;
        }
        if (hackathon.getPremio() <= 0 || hackathon.getNumMaxTeam() <= 0) {
            return false;
        }

        MembroStaff organizzatore = hackathon.getOrganizzatore();
        MembroStaff giudice = hackathon.getGiudice();
        if (organizzatore == null || giudice == null) {
            return false;
        }
        if (hackathon.getMentori() == null || hackathon.getMentori().isEmpty()) {
            return false;
        }

        if (organizzatore.getRuolo() != RuoloStaff.ORGANIZZATORE) {
            return false;
        }
        if (giudice.getRuolo() != RuoloStaff.GIUDICE) {
            return false;
        }
        if (membroStaffRepository.getStaff(organizzatore.getId()) == null
                || membroStaffRepository.getStaff(giudice.getId()) == null) {
            return false;
        }

        for (MembroStaff mentore : hackathon.getMentori()) {
            if (mentore == null || mentore.getRuolo() != RuoloStaff.MENTORE) {
                return false;
            }
            if (membroStaffRepository.getStaff(mentore.getId()) == null) {
                return false;
            }
        }

        return true;
    }
}
