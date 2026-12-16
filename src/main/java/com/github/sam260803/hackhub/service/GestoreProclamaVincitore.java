package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.Sottomissione;
import com.github.sam260803.hackhub.entity.Team;
import com.github.sam260803.hackhub.repository.HackathonRepository;
import com.github.sam260803.hackhub.repository.SottomissioneRepository;
import com.github.sam260803.hackhub.repository.TeamRepository;
import com.github.sam260803.hackhub.state.InValutazione;
import com.github.sam260803.hackhub.state.StatoHackathon;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestore del caso d'uso "Proclama Vincitore".
 */
@Service
@Transactional
public class GestoreProclamaVincitore {
    private final HackathonRepository hackathonRepository;
    private final SottomissioneRepository sottomissioneRepository;
    private final TeamRepository teamRepository;

    public GestoreProclamaVincitore(HackathonRepository hackathonRepository,
                                    SottomissioneRepository sottomissioneRepository,
                                    TeamRepository teamRepository) {
        this.hackathonRepository = hackathonRepository;
        this.sottomissioneRepository = sottomissioneRepository;
        this.teamRepository = teamRepository;
    }

    /**
     * Proclama il team vincitore dell'hackathon, che passa allo stato CONCLUSO.
     */
    public void proclamaVincitore(int idHackathon, String nomeTeam) {
        Hackathon hackathon = hackathonRepository.getHackathon(idHackathon);
        if (hackathon == null) {
            throw new IllegalArgumentException("Hackathon inesistente");
        }

        StatoHackathon stato = hackathon.getStato();

        List<Sottomissione> sottomissioniSenzaValutazioni =
                sottomissioneRepository.getSottomissioniSenzaValutazioni(idHackathon);

        // Il vincitore può essere proclamato solo a valutazioni concluse.
        if (!(stato instanceof InValutazione)) {
            throw new IllegalStateException("L'hackathon non è in stato InValutazione");
        }

        // Tutte le sottomissioni devono essere state valutate.
        if (sottomissioniSenzaValutazioni != null && !sottomissioniSenzaValutazioni.isEmpty()) {
            throw new IllegalStateException("Esistono sottomissioni senza valutazione");
        }

        if (nomeTeam == null || nomeTeam.isBlank()) {
            throw new IllegalArgumentException("Nome del team mancante");
        }

        Team team = teamRepository.getTeam(nomeTeam);
        if (team == null) {
            throw new IllegalArgumentException("Team inesistente");
        }

        // Il team selezionato deve essere iscritto all'hackathon.
        if (team.getHackathon(idHackathon) == null) {
            throw new IllegalArgumentException("Il team non è iscritto all'hackathon");
        }

        hackathon.setTeamVincitore(team);
        hackathon.proclamaVincitore();
        hackathonRepository.salva(hackathon);
    }
}
