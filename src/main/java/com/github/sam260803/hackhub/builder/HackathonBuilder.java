package com.github.sam260803.hackhub.builder;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.MembroStaff;
import com.github.sam260803.hackhub.state.StatoHackathon;
import java.time.LocalDateTime;
import java.util.List;

public class HackathonBuilder {
    private final Hackathon hackathon;

    public HackathonBuilder() {
        this.hackathon = new Hackathon();
    }

    public HackathonBuilder nome(String n) {
        hackathon.setNome(n);
        return this;
    }

    public HackathonBuilder regolamento(String r) {
        hackathon.setRegolamento(r);
        return this;
    }

    public HackathonBuilder luogo(String l) {
        hackathon.setLuogo(l);
        return this;
    }

    public HackathonBuilder scadenzaIscrizioni(LocalDateTime d) {
        hackathon.setScadenzaIscrizioni(d);
        return this;
    }

    public HackathonBuilder dataInizio(LocalDateTime d) {
        hackathon.setDataInizio(d);
        return this;
    }

    public HackathonBuilder dataFine(LocalDateTime d) {
        hackathon.setDataFine(d);
        return this;
    }

    public HackathonBuilder premio(double p) {
        hackathon.setPremio(p);
        return this;
    }

    public HackathonBuilder numMaxTeam(int n) {
        hackathon.setNumMaxTeam(n);
        return this;
    }

    public HackathonBuilder stato(StatoHackathon s) {
        hackathon.setStato(s);
        return this;
    }

    public HackathonBuilder organizzatore(MembroStaff o) {
        hackathon.setOrganizzatore(o);
        return this;
    }

    public HackathonBuilder giudice(MembroStaff g) {
        hackathon.setGiudice(g);
        return this;
    }

    public HackathonBuilder mentori(List<MembroStaff> l) {
        hackathon.setMentori(l);
        return this;
    }

    public Hackathon build() {
        return hackathon;
    }
}
