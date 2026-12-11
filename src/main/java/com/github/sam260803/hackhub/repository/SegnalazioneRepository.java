package com.github.sam260803.hackhub.repository;

import com.github.sam260803.hackhub.entity.Segnalazione;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SegnalazioneRepository extends JpaRepository<Segnalazione, Integer> {

    @Query("select s from Segnalazione s where s.hackathon.id = :idHackathon")
    List<Segnalazione> getSegnalazioni(@Param("idHackathon") int idHackathon);

    default void salva(Segnalazione s) {
        save(s);
    }
}
