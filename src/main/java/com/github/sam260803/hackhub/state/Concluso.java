package com.github.sam260803.hackhub.state;

import com.github.sam260803.hackhub.entity.Hackathon;

public class Concluso implements StatoHackathon {
    @Override
    public void avanzaStato(Hackathon hackathon) {
        throw new IllegalStateException(
                "L'hackathon è concluso: nessuna ulteriore transizione è prevista");
    }

    @Override
    public void proclamaVincitore(Hackathon hackathon) {
        throw new IllegalStateException(
                "L'hackathon è concluso: il vincitore è già stato proclamato");
    }

    @Override
    public void archivia(Hackathon hackathon) {
        if (hackathon == null) {
            throw new IllegalArgumentException("L'hackathon non può essere null");
        }
        hackathon.setStato(new Archiviato());
    }
}
