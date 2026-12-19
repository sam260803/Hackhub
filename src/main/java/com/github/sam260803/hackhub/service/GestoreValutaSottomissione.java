package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.builder.ValutazioneBuilder;
import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.MembroStaff;
import com.github.sam260803.hackhub.entity.Sottomissione;
import com.github.sam260803.hackhub.entity.Valutazione;
import com.github.sam260803.hackhub.repository.HackathonRepository;
import com.github.sam260803.hackhub.repository.SottomissioneRepository;
import com.github.sam260803.hackhub.repository.ValutazioneRepository;
import com.github.sam260803.hackhub.state.InValutazione;
import com.github.sam260803.hackhub.state.Inviata;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestore del caso d'uso "Valuta Sottomissione".
 */
@Service
@Transactional
public class GestoreValutaSottomissione {
    private final HackathonRepository hackathonRepository;
    private final SottomissioneRepository sottomissioneRepository;
    private final ValutazioneRepository valutazioneRepository;

    public GestoreValutaSottomissione(HackathonRepository hackathonRepository,
                                      SottomissioneRepository sottomissioneRepository,
                                      ValutazioneRepository valutazioneRepository) {
        this.hackathonRepository = hackathonRepository;
        this.sottomissioneRepository = sottomissioneRepository;
        this.valutazioneRepository = valutazioneRepository;
    }

    /**
     * Valuta la sottomissione indicata; se era già presente una valutazione, la sostituisce.
     */
    public void valutaSottomissione(int idSottomissione, String giudizio, int punteggio) {
        Sottomissione sottomissione = sottomissioneRepository.getSottomissione(idSottomissione);
        if (sottomissione == null) {
            throw new IllegalArgumentException("Sottomissione inesistente");
        }
        if (sottomissione.getHackathon() == null) {
            throw new IllegalStateException("Hackathon della sottomissione mancante");
        }

        Hackathon hackathon = hackathonRepository.getHackathon(
                sottomissione.getHackathon().getId());
        if (hackathon == null) {
            throw new IllegalArgumentException("Hackathon inesistente");
        }

        // Punteggio tra 0 e 10 e giudizio non vuoto.
        if (!validaPunteggio(punteggio, giudizio)) {
            throw new IllegalArgumentException("Punteggio o giudizio non valido");
        }

        // Solo un hackathon IN VALUTAZIONE accetta valutazioni.
        if (!(hackathon.getStato() instanceof InValutazione)) {
            throw new IllegalStateException("L'hackathon non è in stato InValutazione");
        }

        // La sottomissione deve essere stata inviata.
        if (!(sottomissione.getStato() instanceof Inviata)) {
            throw new IllegalStateException("La sottomissione non è in stato Inviata");
        }

        MembroStaff giudice = hackathon.getGiudice();
        if (giudice == null) {
            throw new IllegalStateException("Giudice non assegnato all'hackathon");
        }

        Valutazione nuovaValutazione = new ValutazioneBuilder()
                .giudice(giudice)
                .giudizio(giudizio)
                .punteggio(punteggio)
                .sottomissione(sottomissione)
                .build();

        Valutazione vecchiaValutazione = sottomissione.getValutazione();
        if (vecchiaValutazione != null) {
            sottomissione.setValutazione(null);
            valutazioneRepository.elimina(vecchiaValutazione.getId());
            valutazioneRepository.flush();
        }

        valutazioneRepository.salva(nuovaValutazione);
        sottomissione.setValutazione(nuovaValutazione);
        sottomissioneRepository.salva(sottomissione);
    }

    /**
     * Verifica che il punteggio sia compreso tra 0 e 10 e che il giudizio non sia vuoto.
     */
    public boolean validaPunteggio(int punteggio, String giudizio) {
        return punteggio >= 0 && punteggio <= 10
                && giudizio != null && !giudizio.isBlank();
    }
}
