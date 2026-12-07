package com.github.sam260803.hackhub.builder;

import com.github.sam260803.hackhub.entity.Call;
import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.entity.MembroStaff;
import com.github.sam260803.hackhub.entity.StatoCall;
import com.github.sam260803.hackhub.entity.Team;
import com.github.sam260803.hackhub.entity.Ticket;
import java.time.LocalDateTime;

public class CallBuilder {
    private final Call call;

    public CallBuilder() {
        this.call = new Call();
    }

    public CallBuilder ticket(Ticket t) {
        call.setTicket(t);
        return this;
    }

    public CallBuilder dataInizio(LocalDateTime d) {
        call.setDataInizio(d);
        return this;
    }

    public CallBuilder nota(String n) {
        call.setDescrizione(n);
        return this;
    }

    public CallBuilder stato(StatoCall s) {
        call.setStato(s);
        return this;
    }

    public CallBuilder team(Team t) {
        call.setTeam(t);
        return this;
    }

    public CallBuilder hackathon(Hackathon h) {
        call.setHackathon(h);
        return this;
    }

    public CallBuilder mentore(MembroStaff m) {
        call.setMentore(m);
        return this;
    }

    public Call build() {
        return call;
    }
}
