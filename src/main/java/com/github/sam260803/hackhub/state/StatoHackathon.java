package com.github.sam260803.hackhub.state;

import com.fasterxml.jackson.annotation.JsonValue;
import com.github.sam260803.hackhub.entity.Hackathon;

public interface StatoHackathon {
    void avanzaStato(Hackathon hackathon);

    void proclamaVincitore(Hackathon hackathon);

    void archivia(Hackathon hackathon);

    @JsonValue
    default String getNomeStato() {
        return getClass().getSimpleName();
    }
}
