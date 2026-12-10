package com.github.sam260803.hackhub.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "calls")
public class Call {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @OneToOne
    @JoinColumn(name = "ticket_id", unique = true)
    private Ticket ticket;
    @ManyToOne
    private Team team;
    @ManyToOne
    private Hackathon hackathon;
    @ManyToOne
    private MembroStaff mentore;
    @Column(length = 2000)
    private String descrizione;
    private LocalDateTime dataInizio;
    @Enumerated(EnumType.STRING)
    private StatoCall stato;
    private String riferimentoCalendar;

    public Call() {
        this.stato = StatoCall.PROPOSTA;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    public Hackathon getHackathon() {
        return hackathon;
    }

    public void setHackathon(Hackathon hackathon) {
        this.hackathon = hackathon;
    }

    public MembroStaff getMentore() {
        return mentore;
    }

    public void setMentore(MembroStaff mentore) {
        this.mentore = mentore;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public LocalDateTime getDataInizio() {
        return dataInizio;
    }

    public void setDataInizio(LocalDateTime dataInizio) {
        this.dataInizio = dataInizio;
    }

    public StatoCall getStato() {
        return stato;
    }

    public void setStato(StatoCall stato) {
        this.stato = stato;
    }

    public String getRiferimentoCalendar() {
        return riferimentoCalendar;
    }

    public void setRiferimentoCalendar(String riferimentoCalendar) {
        this.riferimentoCalendar = riferimentoCalendar;
    }
}
