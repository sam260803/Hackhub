package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.MembroStaff;
import com.github.sam260803.hackhub.entity.StatoTicket;
import com.github.sam260803.hackhub.entity.Ticket;
import com.github.sam260803.hackhub.repository.MembroStaffRepository;
import com.github.sam260803.hackhub.repository.TicketRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestore del caso d'uso "Visualizza Ticket".
 */
@Service
@Transactional
public class GestoreVisualizzaTicket {
    private final MembroStaffRepository membroStaffRepository;
    private final TicketRepository ticketRepository;

    public GestoreVisualizzaTicket(MembroStaffRepository membroStaffRepository,
                                   TicketRepository ticketRepository) {
        this.membroStaffRepository = membroStaffRepository;
        this.ticketRepository = ticketRepository;
    }

    /**
     * Restituisce gli hackathon assegnati al mentore indicato.
     */
    public List<Hackathon> visualizzaHackathon(int idMentore) {
        MembroStaff mentore = membroStaffRepository.getStaff(idMentore);
        if (mentore == null || mentore.getHackathons() == null) {
            return List.of();
        }
        return mentore.getHackathons();
    }

    /**
     * Restituisce i ticket aperti relativi all'hackathon indicato.
     */
    public List<Ticket> visualizzaTicket(int idHackathon) {
        List<Ticket> tickets = ticketRepository.getTickets(idHackathon, StatoTicket.APERTO);
        if (tickets == null) {
            return List.of();
        }
        return tickets;
    }
}
