package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.MembroStaff;
import com.github.sam260803.hackhub.entity.Segnalazione;
import com.github.sam260803.hackhub.repository.HackathonRepository;
import com.github.sam260803.hackhub.repository.SegnalazioneRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestore del caso d'uso "Visualizza Segnalazioni".
 */
@Service
@Transactional
public class GestoreVisualizzaSegnalazioni {
    private final HackathonRepository hackathonRepository;
    private final SegnalazioneRepository segnalazioneRepository;

    public GestoreVisualizzaSegnalazioni(HackathonRepository hackathonRepository,
                                         SegnalazioneRepository segnalazioneRepository) {
        this.hackathonRepository = hackathonRepository;
        this.segnalazioneRepository = segnalazioneRepository;
    }

    /**
     * Restituisce le segnalazioni dell'hackathon se organizzato dall'organizzatore indicato.
     */
    public List<Segnalazione> visualizzaSegnalazioni(int idHackathon, int idOrganizzatore) {
        Hackathon hackathon = hackathonRepository.getHackathon(idHackathon);
        if (hackathon == null) {
            throw new IllegalArgumentException("Hackathon inesistente");
        }
        if (!validaOrganizzatore(hackathon.getOrganizzatore(), idOrganizzatore)) {
            throw new IllegalStateException("Hackathon non organizzato dall'organizzatore");
        }

        List<Segnalazione> segnalazioni = segnalazioneRepository.getSegnalazioni(idHackathon);
        if (segnalazioni == null) {
            return List.of();
        }
        return segnalazioni;
    }

    /**
     * Verifica che lo staff indicato sia l'organizzatore atteso.
     */
    public boolean validaOrganizzatore(MembroStaff o, int idOrganizzatore) {
        return o != null && o.getId() == idOrganizzatore;
    }
}
