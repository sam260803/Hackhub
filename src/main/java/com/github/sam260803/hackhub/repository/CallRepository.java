package com.github.sam260803.hackhub.repository;

import com.github.sam260803.hackhub.entity.Call;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CallRepository extends JpaRepository<Call, Integer> {

    default Call getCall(int id) {
        return findById(id).orElse(null);
    }

    default void salva(Call c) {
        save(c);
    }
}
