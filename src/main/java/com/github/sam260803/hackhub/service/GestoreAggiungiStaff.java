package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.MembroStaff;
import com.github.sam260803.hackhub.entity.RuoloStaff;
import com.github.sam260803.hackhub.repository.HackathonRepository;
import com.github.sam260803.hackhub.repository.MembroStaffRepository;
import com.github.sam260803.hackhub.state.InCorso;
import com.github.sam260803.hackhub.state.InIscrizione;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestore del caso d'uso "Aggiungi Staff".
 */
@Service
@Transactional
public class GestoreAggiungiStaff {
    private final HackathonRepository hackathonRepository;
    private final MembroStaffRepository membroStaffRepository;

    public GestoreAggiungiStaff(HackathonRepository hackathonRepository,
                                MembroStaffRepository membroStaffRepository) {
        this.hackathonRepository = hackathonRepository;
        this.membroStaffRepository = membroStaffRepository;
    }

    /**
     * Aggiunge un Giudice o un Mentore all'hackathon selezionato.
     */
    public void aggiungiStaff(int idStaff, int idHackathon) {
        Hackathon hackathon = hackathonRepository.getHackathon(idHackathon);
        if (hackathon == null) {
            throw new IllegalArgumentException("Hackathon inesistente");
        }

        MembroStaff staff = membroStaffRepository.getStaff(idStaff);
        if (staff == null) {
            throw new IllegalArgumentException("Membro dello staff inesistente");
        }

        // Lo staff può essere aggiunto solo durante iscrizione o svolgimento.
        if (!(hackathon.getStato() instanceof InIscrizione)
                && !(hackathon.getStato() instanceof InCorso)) {
            throw new IllegalStateException("L'hackathon non è in stato InIscrizione o InCorso");
        }

        if (staff.getRuolo() == RuoloStaff.GIUDICE) {
            if (!validaGiudice(staff, hackathon)) {
                throw new IllegalStateException("Giudice non valido per l'hackathon");
            }
            hackathon.setGiudice(staff);
        } else if (staff.getRuolo() == RuoloStaff.MENTORE) {
            if (!validaMentore(staff, hackathon)) {
                throw new IllegalStateException("Mentore non valido per l'hackathon");
            }
            hackathon.addMentore(staff);
        } else {
            throw new IllegalArgumentException("Ruolo non aggiungibile allo staff dell'hackathon");
        }

        hackathonRepository.salva(hackathon);
    }

    /**
     * Verifica che lo staff sia un Giudice valido e che non ce ne sia già uno.
     */
    public boolean validaGiudice(MembroStaff s, Hackathon h) {
        if (s == null || h == null) {
            return false;
        }
        if (s.getRuolo() != RuoloStaff.GIUDICE) {
            return false;
        }
        return h.getGiudice() == null;
    }

    /**
     * Verifica che lo staff sia un Mentore valido e non già assegnato.
     */
    public boolean validaMentore(MembroStaff s, Hackathon h) {
        if (s == null || h == null) {
            return false;
        }
        if (s.getRuolo() != RuoloStaff.MENTORE) {
            return false;
        }
        if (h.getMentori() == null) {
            return true;
        }
        return h.getMentori().stream()
                .noneMatch(mentore -> mentore != null && mentore.getId() == s.getId());
    }
}
