package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.Sottomissione;
import com.github.sam260803.hackhub.repository.HackathonRepository;
import com.github.sam260803.hackhub.repository.SottomissioneRepository;
import com.github.sam260803.hackhub.state.Inviata;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestore del caso d'uso "Visualizza Sottomissioni".
 */
@Service
@Transactional
public class GestoreVisualizzaSottomissioni {
    private final HackathonRepository hackathonRepository;
    private final SottomissioneRepository sottomissioneRepository;

    public GestoreVisualizzaSottomissioni(HackathonRepository hackathonRepository,
                                          SottomissioneRepository sottomissioneRepository) {
        this.hackathonRepository = hackathonRepository;
        this.sottomissioneRepository = sottomissioneRepository;
    }

    /**
     * Restituisce le sottomissioni inviate relative all'hackathon indicato.
     */
    public List<Sottomissione> visualizzaSottomissioni(int idHackathon) {
        Hackathon hackathon = hackathonRepository.getHackathon(idHackathon);
        if (hackathon == null) {
            return List.of();
        }

        List<Sottomissione> sottomissioni =
                sottomissioneRepository.getSottomissioni(idHackathon, new Inviata());
        if (sottomissioni == null) {
            return List.of();
        }
        return sottomissioni;
    }
}
