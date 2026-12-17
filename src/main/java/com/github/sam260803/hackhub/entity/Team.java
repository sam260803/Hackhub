package com.github.sam260803.hackhub.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

@Entity
public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(unique = true)
    private String nome;
    private LocalDateTime dataCreazione;
    @ManyToOne
    private Utente creatore;
    @OneToMany(mappedBy = "team", fetch = FetchType.EAGER)
    @Fetch(FetchMode.SELECT)
    private List<Utente> membri = new ArrayList<>();
    @JsonIgnore
    @OneToMany(mappedBy = "daTeam")
    private List<Invito> inviti = new ArrayList<>();
    @JsonIgnore
    @OneToMany(mappedBy = "team")
    private List<Sottomissione> sottomissioni = new ArrayList<>();
    @JsonIgnore
    @ManyToMany(fetch = FetchType.EAGER)
    @Fetch(FetchMode.SELECT)
    private List<Hackathon> hackathons = new ArrayList<>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDateTime getDataCreazione() {
        return dataCreazione;
    }

    public void setDataCreazione(LocalDateTime dataCreazione) {
        this.dataCreazione = dataCreazione;
    }

    public Utente getCreatore() {
        return creatore;
    }

    public void setCreatore(Utente creatore) {
        this.creatore = creatore;
    }

    public List<Utente> getMembri() {
        return membri;
    }

    public void setMembri(List<Utente> membri) {
        this.membri = membri;
    }

    public List<Invito> getInviti() {
        return inviti;
    }

    public void setInviti(List<Invito> inviti) {
        this.inviti = inviti;
    }

    public List<Sottomissione> getSottomissioni() {
        return sottomissioni;
    }

    public void setSottomissioni(List<Sottomissione> sottomissioni) {
        this.sottomissioni = sottomissioni;
    }

    public List<Hackathon> getHackathons() {
        return hackathons;
    }

    public void setHackathons(List<Hackathon> hackathons) {
        this.hackathons = hackathons;
    }

    public Hackathon getHackathon(int id) {
        for (Hackathon hackathon : hackathons) {
            if (hackathon.getId() == id) {
                return hackathon;
            }
        }
        return null;
    }

    public void addHackathon(Hackathon h) {
        if (h == null) {
            return;
        }
        if (hackathons == null) {
            hackathons = new ArrayList<>();
        }
        if (!hackathons.contains(h)) {
            hackathons.add(h);
        }
    }
}
