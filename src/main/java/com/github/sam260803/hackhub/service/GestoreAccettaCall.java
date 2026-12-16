package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Call;
import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.StatoCall;
import com.github.sam260803.hackhub.entity.Team;
import com.github.sam260803.hackhub.repository.CallRepository;
import com.github.sam260803.hackhub.repository.TeamRepository;
import com.github.sam260803.hackhub.state.InCorso;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestore del caso d'uso "Accetta Call".
 */
@Service
@Transactional
public class GestoreAccettaCall {
    private final CallRepository callRepository;
    private final TeamRepository teamRepository;
    private final CalendarSystem calendarSystem;

    public GestoreAccettaCall(CallRepository callRepository,
                              TeamRepository teamRepository,
                              CalendarSystem calendarSystem) {
        this.callRepository = callRepository;
        this.teamRepository = teamRepository;
        this.calendarSystem = calendarSystem;
    }

    /**
     * Accetta la call indicata, prenotando lo slot sul sistema di calendar.
     */
    public void accettaCall(int idMembro, int idCall) {
        Call call = callRepository.getCall(idCall);
        if (call == null) {
            throw new IllegalArgumentException("Call inesistente");
        }

        Team memberTeam = teamRepository.getTeam(idMembro);
        if (memberTeam == null) {
            throw new IllegalStateException("L'utente non appartiene a nessun team");
        }

        Hackathon hackathon = call.getHackathon();

        if (!validaDati(call, memberTeam, hackathon)) {
            throw new IllegalArgumentException("Dati della call non validi");
        }

        String riferimento = calendarSystem.prenota(call);
        if (riferimento == null || riferimento.isBlank()) {
            throw new IllegalStateException("Calendar non disponibile");
        }

        call.setStato(StatoCall.ACCETTATA);
        call.setRiferimentoCalendar(riferimento);
        callRepository.salva(call);
    }

    /**
     * Verifica che la call sia proposta, del team del membro e con hackathon in corso.
     */
    public boolean validaDati(Call c, Team t, Hackathon h) {
        if (c == null || c.getStato() != StatoCall.PROPOSTA) {
            return false;
        }
        if (c.getTeam() == null || t == null) {
            return false;
        }
        if (c.getTeam().getNome() == null || !c.getTeam().getNome().equals(t.getNome())) {
            return false;
        }
        return h != null && h.getStato() instanceof InCorso;
    }
}
