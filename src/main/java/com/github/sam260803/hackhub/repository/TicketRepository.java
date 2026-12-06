package com.github.sam260803.hackhub.repository;

import com.github.sam260803.hackhub.entity.Ticket;
import com.github.sam260803.hackhub.entity.StatoTicket;
import java.util.List;

public interface TicketRepository {
    Ticket getTicket(int id);

    List<Ticket> getTickets(int idHackathon, StatoTicket stato);

    void salva(Ticket t);
}
