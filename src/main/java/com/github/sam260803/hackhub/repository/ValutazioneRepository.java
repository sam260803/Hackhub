package com.github.sam260803.hackhub.repository;

import com.github.sam260803.hackhub.entity.Valutazione;

public interface ValutazioneRepository {
    Valutazione getValutazione(int id);

    void salva(Valutazione v);

    void elimina(int id);
}
