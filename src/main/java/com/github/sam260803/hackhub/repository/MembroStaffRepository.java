package com.github.sam260803.hackhub.repository;

import com.github.sam260803.hackhub.entity.MembroStaff;
import com.github.sam260803.hackhub.entity.RuoloStaff;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MembroStaffRepository extends JpaRepository<MembroStaff, Integer> {

    default MembroStaff getStaff(int id) {
        return findById(id).orElse(null);
    }

    @Query("select m from MembroStaff m where m.ruolo = :ruolo")
    List<MembroStaff> getStaffByRuolo(@Param("ruolo") RuoloStaff ruolo);

    default void salva(MembroStaff m) {
        save(m);
    }
}
