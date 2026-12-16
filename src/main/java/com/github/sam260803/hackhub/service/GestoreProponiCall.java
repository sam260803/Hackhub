package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.builder.CallBuilder;
import com.github.sam260803.hackhub.entity.Call;
import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.MembroStaff;
import com.github.sam260803.hackhub.entity.StatoCall;
import com.github.sam260803.hackhub.entity.StatoTicket;
import com.github.sam260803.hackhub.entity.Team;
import com.github.sam260803.hackhub.entity.Ticket;
import com.github.sam260803.hackhub.repository.CallRepository;
import com.github.sam260803.hackhub.repository.MembroStaffRepository;
import com.github.sam260803.hackhub.repository.TicketRepository;
import com.github.sam260803.hackhub.state.InCorso;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestore del caso d'uso "Proponi Call".
 */
@Service
@Transactional
public class GestoreProponiCall {
    private final TicketRepository ticketRepository;
    private final MembroStaffRepository membroStaffRepository;
    private final CallRepository callRepository;

    public GestoreProponiCall(TicketRepository ticketRepository,
                              MembroStaffRepository membroStaffRepository,
                              CallRepository callRepository) {
        this.ticketRepository = ticketRepository;
        this.membroStaffRepository = membroStaffRepository;
        this.callRepository = callRepository;
    }

    /**
     * Propone una call per il ticket indicato.
     */
    public void proponiCall(CallBuilder data) {
        if (data == null) {
            throw new IllegalArgumentException("Dati della call mancanti");
        }

        Call riferimento = data.build();
        if (riferimento.getTicket() == null || riferimento.getMentore() == null) {
            throw new IllegalArgumentException("Ticket o mentore della call mancanti");
        }

        Ticket ticket = ticketRepository.getTicket(riferimento.getTicket().getId());
        if (ticket == null) {
            throw new IllegalArgumentException("Ticket inesistente");
        }

        Hackathon hackathon = ticket.getHackathon();
        if (hackathon == null) {
            throw new IllegalStateException("Hackathon del ticket mancante");
        }

        MembroStaff staff = membroStaffRepository.getStaff(riferimento.getMentore().getId());
        if (staff == null) {
            throw new IllegalArgumentException("Mentore inesistente");
        }

        Team team = ticket.getTeam();
        if (team == null) {
            throw new IllegalStateException("Team del ticket mancante");
        }

        if (!validaDati(ticket, hackathon, staff, riferimento.getDataInizio())) {
            throw new IllegalArgumentException("Dati della call non validi");
        }

        Call call = new CallBuilder()
                .ticket(ticket)
                .dataInizio(riferimento.getDataInizio())
                .nota(riferimento.getDescrizione())
                .stato(StatoCall.PROPOSTA)
                .team(team)
                .hackathon(hackathon)
                .mentore(staff)
                .build();

        callRepository.salva(call);
    }

    /**
     * Verifica ticket, mentore assegnato, data e stato dell'hackathon.
     */
    public boolean validaDati(Ticket t, Hackathon h, MembroStaff s, LocalDateTime d) {
        if (t == null || t.getStato() != StatoTicket.APERTO) {
            return false;
        }
        if (h == null || s == null) {
            return false;
        }
        if (h.getMentori() == null
                || h.getMentori().stream().noneMatch(m -> m != null && m.getId() == s.getId())) {
            return false;
        }
        if (d == null || !d.isAfter(LocalDateTime.now())) {
            return false;
        }
        if (h.getDataInizio() == null || h.getDataFine() == null) {
            return false;
        }
        if (d.isBefore(h.getDataInizio()) || d.isAfter(h.getDataFine())) {
            return false;
        }
        return h.getStato() instanceof InCorso;
    }
}
