package com.github.sam260803.hackhub.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.github.sam260803.hackhub.state.Bozza;
import com.github.sam260803.hackhub.state.StatoSottomissione;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PostLoad;
import java.time.LocalDateTime;

@Entity
public class Sottomissione {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(length = 1000)
    private String materiale;
    private LocalDateTime dataCaricamento;
    private LocalDateTime dataInvio;
    @Convert(converter = StatoSottomissioneConverter.class)
    private StatoSottomissione stato;
    @ManyToOne
    private Team team;
    @ManyToOne
    private Hackathon hackathon;
    @ManyToOne
    private Utente autore;
    @JsonIgnore
    @OneToOne(mappedBy = "sottomissione", fetch = FetchType.EAGER)
    private Valutazione valutazione;

    public Sottomissione() {
        setStato(new Bozza());
    }

    @PostLoad
    private void ripristinaContestoStato() {
        if (stato != null) {
            stato.impostaContesto(this);
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMateriale() {
        return materiale;
    }

    public void setMateriale(String materiale) {
        this.materiale = materiale;
    }

    public LocalDateTime getDataCaricamento() {
        return dataCaricamento;
    }

    public void setDataCaricamento(LocalDateTime dataCaricamento) {
        this.dataCaricamento = dataCaricamento;
    }

    public LocalDateTime getDataInvio() {
        return dataInvio;
    }

    public void setDataInvio(LocalDateTime dataInvio) {
        this.dataInvio = dataInvio;
    }

    public StatoSottomissione getStato() {
        return stato;
    }

    public void setStato(StatoSottomissione stato) {
        this.stato = stato;
        if (stato != null) {
            stato.impostaContesto(this);
        }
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

    public Valutazione getValutazione() {
        return valutazione;
    }

    public void setValutazione(Valutazione valutazione) {
        this.valutazione = valutazione;
    }
}
