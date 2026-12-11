package com.github.sam260803.hackhub.state;

import com.github.sam260803.hackhub.entity.Hackathon;

public class InCorso implements StatoHackathon {
    @Override
    public void avanzaStato(Hackathon hackathon) {
        if (hackathon == null) {
            throw new IllegalArgumentException("L'hackathon non può essere null");
        }
        hackathon.setStato(new InValutazione());
    }

    @Override
    public void proclamaVincitore(Hackathon hackathon) {
        throw new IllegalStateException(
                "L'hackathon non è in stato InValutazione: vincitore non proclamabile");
    }

    @Override
    public void archivia(Hackathon hackathon) {
        throw new IllegalStateException(
                "Solo un hackathon in stato Concluso può essere archiviato");
    }
}
