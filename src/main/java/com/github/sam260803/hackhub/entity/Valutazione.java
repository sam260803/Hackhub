package com.github.sam260803.hackhub.entity;

import java.time.LocalDateTime;

public class Valutazione {
    private int id;
    private String giudizio;
    private int punteggio;
    private Sottomissione sottomissione;
    private MembroStaff giudice;
    private LocalDateTime dataValutazione;

    public Valutazione() {
        this.dataValutazione = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getGiudizio() {
        return giudizio;
    }

    public void setGiudizio(String giudizio) {
        this.giudizio = giudizio;
    }

    public int getPunteggio() {
        return punteggio;
    }

    public void setPunteggio(int punteggio) {
        this.punteggio = punteggio;
    }

    public Sottomissione getSottomissione() {
        return sottomissione;
    }

    public void setSottomissione(Sottomissione sottomissione) {
        this.sottomissione = sottomissione;
    }

    public MembroStaff getGiudice() {
        return giudice;
    }

    public void setGiudice(MembroStaff giudice) {
        this.giudice = giudice;
    }

    public LocalDateTime getDataValutazione() {
        return dataValutazione;
    }

    public void setDataValutazione(LocalDateTime dataValutazione) {
        this.dataValutazione = dataValutazione;
    }
}
