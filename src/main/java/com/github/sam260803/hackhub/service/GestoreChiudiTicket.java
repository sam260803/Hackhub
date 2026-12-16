package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.StatoTicket;
import com.github.sam260803.hackhub.entity.Ticket;
import com.github.sam260803.hackhub.repository.TicketRepository;
import com.github.sam260803.hackhub.state.InCorso;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestore del caso d'uso "Chiudi Ticket".
 */
@Service
@Transactional
public class GestoreChiudiTicket {
    private final TicketRepository ticketRepository;

    public GestoreChiudiTicket(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    /**
     * Chiude il ticket indicato se è aperto e l'hackathon è in corso.
     */
    public void chiudiTicket(Ticket data) {
        if (data == null) {
            throw new IllegalArgumentException("Dati del ticket mancanti");
        }

        Ticket ticket = ticketRepository.getTicket(data.getId());
        if (ticket == null) {
            throw new IllegalArgumentException("Ticket inesistente");
        }

        // Il ticket deve essere ancora aperto.
        if (ticket.getStato() != StatoTicket.APERTO) {
            throw new IllegalStateException("Il ticket non è in stato APERTO");
        }

        Hackathon hackathon = ticket.getHackathon();
        if (hackathon == null || !(hackathon.getStato() instanceof InCorso)) {
            throw new IllegalStateException("L'hackathon non è in stato InCorso");
        }

        ticket.setStato(StatoTicket.CHIUSO);
        ticketRepository.salva(ticket);
    }
}
