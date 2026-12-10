package com.github.sam260803.hackhub.repository;

import com.github.sam260803.hackhub.entity.Invito;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvitoRepository extends JpaRepository<Invito, Integer> {

    default Invito getInvito(Invito i) {
        if (i == null) {
            return null;
        }
        return findById(i.getId()).orElse(null);
    }

    default void salva(Invito i) {
        save(i);
    }
}
