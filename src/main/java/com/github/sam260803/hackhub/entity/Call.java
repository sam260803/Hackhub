package com.github.sam260803.hackhub.entity;

import java.time.LocalDateTime;

public class Call {
    private int id;
    private Ticket ticket;
    private Team team;
    private Hackathon hackathon;
    private MembroStaff mentore;
    private String descrizione;
    private LocalDateTime dataInizio;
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
