package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.repository.HackathonRepository;
import com.github.sam260803.hackhub.state.InCorso;
import com.github.sam260803.hackhub.state.InIscrizione;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestore del caso d'uso "Aggiorna Stato Hackathon".
 */
@Service
@Transactional
public class GestoreAggiornaStatoHackathon {
    private final HackathonRepository hackathonRepository;
    private LocalDateTime dataCorrente;

    public GestoreAggiornaStatoHackathon(HackathonRepository hackathonRepository) {
        this.hackathonRepository = hackathonRepository;
    }

    /**
     * Avanza lo stato degli hackathon i cui tempi sono scaduti.
     */
    public void innescaVerifica() {
        aggiornaTempo();

        List<Hackathon> inIscrizione = hackathonRepository.getHackathons(new InIscrizione());
        List<Hackathon> inCorso = hackathonRepository.getHackathons(new InCorso());

        // Nessun hackathon nel sistema: la boundary segnalerà l'assenza.
        if ((inIscrizione == null || inIscrizione.isEmpty())
                && (inCorso == null || inCorso.isEmpty())) {
            return;
        }

        if (inIscrizione != null) {
            for (Hackathon hackathon : inIscrizione) {
                if (hackathon.getDataInizio() != null
                        && !dataCorrente.isBefore(hackathon.getDataInizio())) {
                    hackathon.avanzaStato();
                    hackathonRepository.salva(hackathon);
                }
            }
        }

        if (inCorso != null) {
            for (Hackathon hackathon : inCorso) {
                if (hackathon.getDataFine() != null
                        && !dataCorrente.isBefore(hackathon.getDataFine())) {
                    hackathon.avanzaStato();
                    hackathonRepository.salva(hackathon);
                }
            }
        }
    }

    private void aggiornaTempo() {
        this.dataCorrente = LocalDateTime.now();
    }
}
