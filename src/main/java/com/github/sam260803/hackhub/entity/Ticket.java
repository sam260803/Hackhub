package com.github.sam260803.hackhub.entity;

import java.time.LocalDateTime;

public class Ticket {
    private int id;
    private String titolo;
    private String descrizione;
    private LocalDateTime dataApertura;
    private StatoTicket stato;
    private Team team;
    private Hackathon hackathon;
    private Utente autore;

    public Ticket() {
        this.dataApertura = LocalDateTime.now();
        this.stato = StatoTicket.APERTO;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public LocalDateTime getDataApertura() {
        return dataApertura;
    }

    public void setDataApertura(LocalDateTime dataApertura) {
        this.dataApertura = dataApertura;
    }

    public StatoTicket getStato() {
        return stato;
    }

    public void setStato(StatoTicket stato) {
        this.stato = stato;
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

    public Utente getAutore() {
        return autore;
    }

    public void setAutore(Utente autore) {
        this.autore = autore;
    }
}
