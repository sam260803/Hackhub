package com.github.sam260803.hackhub.state;

import com.fasterxml.jackson.annotation.JsonValue;
import com.github.sam260803.hackhub.entity.Invito;

public interface StatoInvito {
    void accetta();

    void rifiuta();

    void annulla();

    default void impostaContesto(Invito invito) {
    }

    @JsonValue
    default String getNomeStato() {
        return getClass().getSimpleName();
    }
}
