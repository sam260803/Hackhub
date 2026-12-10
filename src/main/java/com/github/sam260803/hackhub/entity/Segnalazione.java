package com.github.sam260803.hackhub.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import java.time.LocalDateTime;

@Entity
public class Segnalazione {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(length = 2000)
    private String motivo;
    private LocalDateTime dataSegnalazione;
    @Enumerated(EnumType.STRING)
    private StatoSegnalazione stato;
    @ManyToOne
    private Team team;
    @ManyToOne
    private Hackathon hackathon;
    @ManyToOne
    private MembroStaff segnalante;

    public Segnalazione() {
        this.dataSegnalazione = LocalDateTime.now();
        this.stato = StatoSegnalazione.APERTA;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public LocalDateTime getDataSegnalazione() {
        return dataSegnalazione;
    }

    public void setDataSegnalazione(LocalDateTime dataSegnalazione) {
        this.dataSegnalazione = dataSegnalazione;
    }

    public StatoSegnalazione getStato() {
        return stato;
    }

    public void setStato(StatoSegnalazione stato) {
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

    public MembroStaff getSegnalante() {
        return segnalante;
    }

    public void setSegnalante(MembroStaff segnalante) {
        this.segnalante = segnalante;
    }
}
