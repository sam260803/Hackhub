package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.builder.TicketBuilder;
import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.StatoTicket;
import com.github.sam260803.hackhub.entity.Team;
import com.github.sam260803.hackhub.entity.Ticket;
import com.github.sam260803.hackhub.entity.Utente;
import com.github.sam260803.hackhub.repository.HackathonRepository;
import com.github.sam260803.hackhub.repository.TeamRepository;
import com.github.sam260803.hackhub.repository.TicketRepository;
import com.github.sam260803.hackhub.repository.UtenteRepository;
import com.github.sam260803.hackhub.state.InCorso;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestore del caso d'uso "Apri Ticket".
 */
@Service
@Transactional
public class GestoreApriTicket {
    private final HackathonRepository hackathonRepository;
    private final TeamRepository teamRepository;
    private final UtenteRepository utenteRepository;
    private final TicketRepository ticketRepository;

    public GestoreApriTicket(HackathonRepository hackathonRepository,
                             TeamRepository teamRepository,
                             UtenteRepository utenteRepository,
                             TicketRepository ticketRepository) {
        this.hackathonRepository = hackathonRepository;
        this.teamRepository = teamRepository;
        this.utenteRepository = utenteRepository;
        this.ticketRepository = ticketRepository;
    }

    /**
     * Apre un ticket di supporto per il team del membro indicato.
     */
    public void apriTicket(TicketBuilder data) {
        if (data == null) {
            throw new IllegalArgumentException("Dati del ticket mancanti");
        }

        Ticket riferimento = data.build();
        if (riferimento.getHackathon() == null || riferimento.getAutore() == null) {
            throw new IllegalArgumentException("Hackathon o autore del ticket mancanti");
        }

        Hackathon hackathon = hackathonRepository.getHackathon(riferimento.getHackathon().getId());
        if (hackathon == null) {
            throw new IllegalArgumentException("Hackathon inesistente");
        }

        int idMembro = riferimento.getAutore().getId();

        Team team = teamRepository.getTeam(idMembro);
        if (team == null) {
            throw new IllegalStateException("L'utente non appartiene a nessun team");
        }

        Utente utente = utenteRepository.getUtente(idMembro);
        if (utente == null) {
            throw new IllegalArgumentException("Utente inesistente");
        }

        if (!validaDati(riferimento.getTitolo(), riferimento.getDescrizione(), hackathon)) {
            throw new IllegalArgumentException("Dati del ticket non validi");
        }

        Ticket ticket = new TicketBuilder()
                .titolo(riferimento.getTitolo())
                .descrizione(riferimento.getDescrizione())
                .stato(StatoTicket.APERTO)
                .team(team)
                .hackathon(hackathon)
                .autore(utente)
                .build();

        ticketRepository.salva(ticket);
    }

    /**
     * Verifica titolo, descrizione e stato dell'hackathon.
     */
    public boolean validaDati(String titolo, String descrizione, Hackathon h) {
        if (titolo == null || titolo.isBlank()) {
            return false;
        }
        if (descrizione == null || descrizione.isBlank()) {
            return false;
        }
        return h != null && h.getStato() instanceof InCorso;
    }
}
