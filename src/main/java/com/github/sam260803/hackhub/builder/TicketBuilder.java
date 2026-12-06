package com.github.sam260803.hackhub.builder;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.StatoTicket;
import com.github.sam260803.hackhub.entity.Team;
import com.github.sam260803.hackhub.entity.Ticket;
import com.github.sam260803.hackhub.entity.Utente;

public class TicketBuilder {
    private final Ticket ticket;

    public TicketBuilder() {
        this.ticket = new Ticket();
    }

    public TicketBuilder titolo(String t) {
        ticket.setTitolo(t);
        return this;
    }

    public TicketBuilder descrizione(String d) {
        ticket.setDescrizione(d);
        return this;
    }

    public TicketBuilder stato(StatoTicket s) {
        ticket.setStato(s);
        return this;
    }

    public TicketBuilder team(Team t) {
        ticket.setTeam(t);
        return this;
    }

    public TicketBuilder hackathon(Hackathon h) {
        ticket.setHackathon(h);
        return this;
    }

    public TicketBuilder autore(Utente u) {
        ticket.setAutore(u);
        return this;
    }

    public Ticket build() {
        return ticket;
    }
}
