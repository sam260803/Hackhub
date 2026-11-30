package com.github.sam260803.hackhub.builder;

import com.github.sam260803.hackhub.entity.MembroStaff;
import com.github.sam260803.hackhub.entity.Sottomissione;
import com.github.sam260803.hackhub.entity.Valutazione;

public class ValutazioneBuilder {
    private final Valutazione valutazione;

    public ValutazioneBuilder() {
        this.valutazione = new Valutazione();
    }

    public ValutazioneBuilder giudizio(String g) {
        valutazione.setGiudizio(g);
        return this;
    }

    public ValutazioneBuilder punteggio(int p) {
        valutazione.setPunteggio(p);
        return this;
    }

    public ValutazioneBuilder sottomissione(Sottomissione s) {
        valutazione.setSottomissione(s);
        return this;
    }

    public ValutazioneBuilder giudice(MembroStaff g) {
        valutazione.setGiudice(g);
        return this;
    }

    public Valutazione build() {
        return valutazione;
    }
}
