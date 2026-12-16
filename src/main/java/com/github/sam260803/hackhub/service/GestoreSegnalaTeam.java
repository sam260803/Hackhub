package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.builder.SegnalazioneBuilder;
import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.MembroStaff;
import com.github.sam260803.hackhub.entity.Segnalazione;
import com.github.sam260803.hackhub.entity.StatoSegnalazione;
import com.github.sam260803.hackhub.entity.Team;
import com.github.sam260803.hackhub.repository.HackathonRepository;
import com.github.sam260803.hackhub.repository.MembroStaffRepository;
import com.github.sam260803.hackhub.repository.SegnalazioneRepository;
import com.github.sam260803.hackhub.repository.TeamRepository;
import com.github.sam260803.hackhub.state.Archiviato;
import com.github.sam260803.hackhub.state.Concluso;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestore del caso d'uso "Segnala Team".
 */
@Service
@Transactional
public class GestoreSegnalaTeam {
    private final HackathonRepository hackathonRepository;
    private final MembroStaffRepository membroStaffRepository;
    private final TeamRepository teamRepository;
    private final SegnalazioneRepository segnalazioneRepository;

    public GestoreSegnalaTeam(HackathonRepository hackathonRepository,
                              MembroStaffRepository membroStaffRepository,
                              TeamRepository teamRepository,
                              SegnalazioneRepository segnalazioneRepository) {
        this.hackathonRepository = hackathonRepository;
        this.membroStaffRepository = membroStaffRepository;
        this.teamRepository = teamRepository;
        this.segnalazioneRepository = segnalazioneRepository;
    }

    /**
     * Crea una segnalazione APERTA per il team indicato.
     */
    public void segnalaTeam(int idMentore, int idHackathon, String nomeTeam, String motivo) {
        Hackathon hackathon = hackathonRepository.getHackathon(idHackathon);
        MembroStaff mentore = membroStaffRepository.getStaff(idMentore);

        boolean hackathonValido = hackathon != null
                && !(hackathon.getStato() instanceof Concluso)
                && !(hackathon.getStato() instanceof Archiviato)
                && mentore != null
                && hackathon.getMentori() != null
                && hackathon.getMentori().stream()
                        .anyMatch(m -> m != null && m.getId() == mentore.getId());
        if (!hackathonValido) {
            throw new IllegalStateException("Hackathon non valido o mentore non assegnato");
        }

        Team team = teamRepository.getTeam(nomeTeam);
        if (team == null || team.getHackathon(idHackathon) == null) {
            throw new IllegalStateException("Team inesistente o non iscritto all'hackathon");
        }

        if (motivo == null || motivo.isBlank()) {
            throw new IllegalArgumentException("Motivo della segnalazione mancante");
        }

        Segnalazione segnalazione = new SegnalazioneBuilder()
                .motivo(motivo)
                .dataSegnalazione(LocalDateTime.now())
                .stato(StatoSegnalazione.APERTA)
                .team(team)
                .hackathon(hackathon)
                .segnalante(mentore)
                .build();

        segnalazioneRepository.salva(segnalazione);
    }
}
