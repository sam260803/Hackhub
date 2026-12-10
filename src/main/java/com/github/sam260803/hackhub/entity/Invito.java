package com.github.sam260803.hackhub.entity;

import com.github.sam260803.hackhub.state.Pendente;
import com.github.sam260803.hackhub.state.StatoInvito;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PostLoad;
import java.time.LocalDateTime;

@Entity
public class Invito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private LocalDateTime dataInvio;
    @Convert(converter = StatoInvitoConverter.class)
    private StatoInvito stato;
    @ManyToOne
    private Utente daUtente;
    @ManyToOne
    private Utente perUtente;
    @ManyToOne
    private Team daTeam;

    public Invito() {
        setStato(new Pendente());
    }

    @PostLoad
    private void ripristinaContestoStato() {
        if (stato != null) {
            stato.impostaContesto(this);
        }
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
