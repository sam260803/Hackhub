package com.github.sam260803.hackhub.entity;

import com.github.sam260803.hackhub.state.InIscrizione;
import com.github.sam260803.hackhub.state.StatoHackathon;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

@Entity
public class Hackathon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nome;
    private LocalDateTime dataInizio;
    private LocalDateTime dataFine;
    @Column(length = 2000)
    private String regolamento;
    private LocalDateTime scadenzaIscrizioni;
    private String luogo;
    private double premio;
    private int numMaxTeam;
    @Convert(converter = StatoHackathonConverter.class)
    private StatoHackathon stato;
    @ManyToOne
    private MembroStaff organizzatore;
    @ManyToOne
    private MembroStaff giudice;
    @ManyToMany(fetch = FetchType.EAGER)
    @Fetch(FetchMode.SELECT)
    private List<MembroStaff> mentori = new ArrayList<>();
    @ManyToOne
    private Team teamVincitore;

    public Hackathon() {
        this.stato = new InIscrizione();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean validaSottomissione(Sottomissione s) {
        return s != null && s.getMateriale() != null && !s.getMateriale().isBlank();
    }

    public void avanzaStato() {
        if (stato == null) {
            throw new IllegalStateException("Stato dell'hackathon non impostato");
        }
        stato.avanzaStato(this);
    }

    public void proclamaVincitore() {
        if (stato == null) {
            throw new IllegalStateException("Stato dell'hackathon non impostato");
        }
        stato.proclamaVincitore(this);
    }

    public void archivia() {
        if (stato == null) {
            throw new IllegalStateException("Stato dell'hackathon non impostato");
        }
        stato.archivia(this);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDateTime getDataInizio() {
        return dataInizio;
    }

    public void setDataInizio(LocalDateTime dataInizio) {
        this.dataInizio = dataInizio;
    }

    public LocalDateTime getDataFine() {
        return dataFine;
    }

    public void setDataFine(LocalDateTime dataFine) {
        this.dataFine = dataFine;
    }

    public String getRegolamento() {
        return regolamento;
    }

    public void setRegolamento(String regolamento) {
        this.regolamento = regolamento;
    }

    public LocalDateTime getScadenzaIscrizioni() {
        return scadenzaIscrizioni;
    }

    public void setScadenzaIscrizioni(LocalDateTime scadenzaIscrizioni) {
        this.scadenzaIscrizioni = scadenzaIscrizioni;
    }

    public String getLuogo() {
        return luogo;
    }

    public void setLuogo(String luogo) {
        this.luogo = luogo;
    }

    public double getPremio() {
        return premio;
    }

    public void setPremio(double premio) {
        this.premio = premio;
    }

    public int getNumMaxTeam() {
        return numMaxTeam;
    }

    public void setNumMaxTeam(int numMaxTeam) {
        this.numMaxTeam = numMaxTeam;
    }

    public StatoHackathon getStato() {
        return stato;
    }

    public void setStato(StatoHackathon stato) {
        this.stato = stato;
    }

    public MembroStaff getOrganizzatore() {
        return organizzatore;
    }

    public void setOrganizzatore(MembroStaff organizzatore) {
        this.organizzatore = organizzatore;
    }

    public MembroStaff getGiudice() {
        return giudice;
    }

    public void setGiudice(MembroStaff giudice) {
        this.giudice = giudice;
    }

    public List<MembroStaff> getMentori() {
        return mentori;
    }

    public void setMentori(List<MembroStaff> mentori) {
        this.mentori = mentori == null ? new ArrayList<>() : new ArrayList<>(mentori);
    }

    public void addMentore(MembroStaff m) {
        if (m == null) {
            return;
        }
        if (mentori == null) {
            mentori = new ArrayList<>();
        }
        boolean giaPresente = mentori.stream()
                .anyMatch(mentore -> mentore != null && mentore.getId() == m.getId());
        if (!giaPresente) {
            mentori.add(m);
        }
    }

    public Team getTeamVincitore() {
        return teamVincitore;
    }

    public void setTeamVincitore(Team teamVincitore) {
        this.teamVincitore = teamVincitore;
    }
}
