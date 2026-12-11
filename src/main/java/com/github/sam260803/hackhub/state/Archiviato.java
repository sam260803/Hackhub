package com.github.sam260803.hackhub.state;

import com.github.sam260803.hackhub.entity.Hackathon;

public class Archiviato implements StatoHackathon {
    @Override
    public void avanzaStato(Hackathon hackathon) {
        throw new IllegalStateException(
                "L'hackathon è in stato Archiviato: nessuna ulteriore transizione è prevista");
    }

    @Override
    public void proclamaVincitore(Hackathon hackathon) {
        throw new IllegalStateException(
                "L'hackathon è in stato Archiviato: nessuna ulteriore operazione è prevista");
    }

    @Override
    public void archivia(Hackathon hackathon) {
        throw new IllegalStateException("L'hackathon è già in stato Archiviato");
    }
}
