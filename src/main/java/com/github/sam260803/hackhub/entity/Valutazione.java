package com.github.sam260803.hackhub.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import java.time.LocalDateTime;

@Entity
public class Valutazione {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(length = 1000)
    private String giudizio;
    private int punteggio;
    @OneToOne
    @JoinColumn(name = "sottomissione_id", unique = true)
    private Sottomissione sottomissione;
    @ManyToOne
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
