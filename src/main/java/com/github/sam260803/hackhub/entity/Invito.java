package com.github.sam260803.hackhub.entity;

import com.github.sam260803.hackhub.state.Pendente;
import com.github.sam260803.hackhub.state.StatoInvito;
import java.time.LocalDateTime;

public class Invito {
    private int id;
    private LocalDateTime dataInvio;
    private StatoInvito stato;
    private Utente daUtente;
    private Utente perUtente;
    private Team daTeam;

    public Invito() {
        setStato(new Pendente());
    }

    public StatoInvito getStato() {
        return stato;
    }

    public void setStato(StatoInvito stato) {
        this.stato = stato;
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

    public LocalDateTime getDataInvio() {
        return dataInvio;
    }

    public void setDataInvio(LocalDateTime dataInvio) {
        this.dataInvio = dataInvio;
    }

    public Utente getDaUtente() {
        return daUtente;
    }

    public void setDaUtente(Utente daUtente) {
        this.daUtente = daUtente;
    }

    public Utente getPerUtente() {
        return perUtente;
    }

    public void setPerUtente(Utente perUtente) {
        this.perUtente = perUtente;
    }

    public Team getDaTeam() {
        return daTeam;
    }

    public void setDaTeam(Team daTeam) {
        this.daTeam = daTeam;
    }
}
