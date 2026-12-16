package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.repository.HackathonRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestore del caso d'uso "Visualizza Hackathon".
 */
@Service
@Transactional
public class GestoreVisualizzaHackathon {
    private final HackathonRepository hackathonRepository;

    public GestoreVisualizzaHackathon(HackathonRepository hackathonRepository) {
        this.hackathonRepository = hackathonRepository;
    }

    /**
     * Restituisce tutti gli hackathon non archiviati.
     */
    public List<Hackathon> visualizzaHackathon() {
        List<Hackathon> hackathons = hackathonRepository.getHackathonsNonArchiviati();
        if (hackathons == null) {
            return List.of();
        }
        return hackathons;
    }
}
