package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.Team;
import com.github.sam260803.hackhub.repository.HackathonRepository;
import com.github.sam260803.hackhub.repository.TeamRepository;
import com.github.sam260803.hackhub.state.InIscrizione;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestore del caso d'uso "Iscrivi Team".
 */
@Service
@Transactional
public class GestoreIscriviTeam {
    private final HackathonRepository hackathonRepository;
    private final TeamRepository teamRepository;

    public GestoreIscriviTeam(HackathonRepository hackathonRepository,
                              TeamRepository teamRepository) {
        this.hackathonRepository = hackathonRepository;
        this.teamRepository = teamRepository;
    }

    /**
     * Restituisce gli hackathon attualmente in iscrizione.
     */
    public List<Hackathon> iscriviTeam() {
        List<Hackathon> hackathons = hackathonRepository.getHackathons(new InIscrizione());
        if (hackathons == null) {
            return List.of();
        }
        return hackathons;
    }

    /**
     * Iscrive il team del membro indicato all'hackathon selezionato.
     */
    public void iscriviTeam(int idMembro, int idHackathon) {
        Team team = teamRepository.getTeam(idMembro);
        if (team == null) {
            throw new IllegalStateException("L'utente non appartiene a nessun team");
        }

        Hackathon hackathon = hackathonRepository.getHackathon(idHackathon);
        if (hackathon == null) {
            throw new IllegalArgumentException("Hackathon inesistente");
        }

        if (!validaIscrizione(team, hackathon)) {
            throw new IllegalStateException("Iscrizione non valida");
        }

        team.addHackathon(hackathon);
        teamRepository.salva(team);
    }

    /**
     * Verifica dimensione del team, doppia iscrizione e scadenza delle iscrizioni.
     */
    public boolean validaIscrizione(Team t, Hackathon h) {
        if (t == null || h == null) {
            return false;
        }

        // La dimensione del team non può superare il massimo dell'hackathon.
        if (t.getMembri() != null && t.getMembri().size() > h.getNumMaxTeam()) {
            return false;
        }

        // Il team non deve essere già iscritto.
        if (t.getHackathon(h.getId()) != null) {
            return false;
        }

        // Le iscrizioni devono essere ancora aperte.
        if (h.getScadenzaIscrizioni() == null
                || LocalDateTime.now().isAfter(h.getScadenzaIscrizioni())) {
            return false;
        }

        // L'hackathon deve essere ancora in iscrizione.
        return h.getStato() instanceof InIscrizione;
    }
}
