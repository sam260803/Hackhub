package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.Sottomissione;
import com.github.sam260803.hackhub.entity.Valutazione;
import com.github.sam260803.hackhub.repository.HackathonRepository;
import com.github.sam260803.hackhub.repository.SottomissioneRepository;
import com.github.sam260803.hackhub.state.Concluso;
import com.github.sam260803.hackhub.state.InValutazione;
import com.github.sam260803.hackhub.state.Inviata;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestore del caso d'uso "Visualizza Classifica".
 */
@Service
@Transactional
public class GestoreVisualizzaClassifica {
    private final HackathonRepository hackathonRepository;
    private final SottomissioneRepository sottomissioneRepository;

    public GestoreVisualizzaClassifica(HackathonRepository hackathonRepository,
                                       SottomissioneRepository sottomissioneRepository) {
        this.hackathonRepository = hackathonRepository;
        this.sottomissioneRepository = sottomissioneRepository;
    }

    /**
     * Restituisce la classifica dell'hackathon come valutazioni ordinate per punteggio.
     */
    public List<Valutazione> visualizzaClassifica(int idHackathon) {
        Hackathon hackathon = hackathonRepository.getHackathon(idHackathon);
        if (hackathon == null) {
            throw new IllegalArgumentException("Hackathon inesistente");
        }
        if (!(hackathon.getStato() instanceof InValutazione)
                && !(hackathon.getStato() instanceof Concluso)) {
            throw new IllegalStateException(
                    "L'hackathon non è in stato InValutazione o Concluso");
        }

        List<Sottomissione> sottomissioni =
                sottomissioneRepository.getSottomissioni(idHackathon, new Inviata());
        return calcolaClassifica(sottomissioni);
    }

    /**
     * Filtra le sottomissioni valutate e le ordina per punteggio decrescente.
     */
    public List<Valutazione> calcolaClassifica(List<Sottomissione> l) {
        if (l == null) {
            return List.of();
        }
        return l.stream()
                .filter(s -> s != null && s.getValutazione() != null)
                .map(Sottomissione::getValutazione)
                .sorted(Comparator.comparingInt(Valutazione::getPunteggio).reversed())
                .toList();
    }
}
