package com.github.sam260803.hackhub.repository;

import com.github.sam260803.hackhub.entity.Valutazione;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ValutazioneRepository extends JpaRepository<Valutazione, Integer> {

    default Valutazione getValutazione(int id) {
        return findById(id).orElse(null);
    }

    default void salva(Valutazione v) {
        save(v);
    }

    default void elimina(int id) {
        deleteById(id);
    }
}
