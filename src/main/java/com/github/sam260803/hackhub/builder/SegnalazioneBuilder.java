package com.github.sam260803.hackhub.builder;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.MembroStaff;
import com.github.sam260803.hackhub.entity.Segnalazione;
import com.github.sam260803.hackhub.entity.StatoSegnalazione;
import com.github.sam260803.hackhub.entity.Team;
import java.time.LocalDateTime;

public class SegnalazioneBuilder {
    private final Segnalazione segnalazione;

    public SegnalazioneBuilder() {
        this.segnalazione = new Segnalazione();
    }

    public SegnalazioneBuilder motivo(String m) {
        segnalazione.setMotivo(m);
        return this;
    }

    public SegnalazioneBuilder dataSegnalazione(LocalDateTime d) {
        segnalazione.setDataSegnalazione(d);
        return this;
    }

    public SegnalazioneBuilder stato(StatoSegnalazione s) {
        segnalazione.setStato(s);
        return this;
    }

    public SegnalazioneBuilder team(Team t) {
        segnalazione.setTeam(t);
        return this;
    }

    public SegnalazioneBuilder hackathon(Hackathon h) {
        segnalazione.setHackathon(h);
        return this;
    }

    public SegnalazioneBuilder segnalante(MembroStaff m) {
        segnalazione.setSegnalante(m);
        return this;
    }

    public Segnalazione build() {
        return segnalazione;
    }
}
