package com.github.sam260803.hackhub.repository;

import com.github.sam260803.hackhub.entity.Invito;
import com.github.sam260803.hackhub.entity.Team;
import com.github.sam260803.hackhub.entity.Utente;
import com.github.sam260803.hackhub.state.StatoInvito;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UtenteRepository extends JpaRepository<Utente, Integer> {

    default Utente getUtente(int id) {
        return findById(id).orElse(null);
    }

    @Query("select u.team from Utente u where u.id = :id")
    Team getTeam(@Param("id") int id);

    @Query("select u.team from Utente u where u.id = :id")
    Team getUserTeam(@Param("id") int id);

    @Query("select i from Invito i where i.perUtente = :utente and i.stato = :stato")
    List<Invito> getInviti(@Param("utente") Utente utente, @Param("stato") StatoInvito stato);

    default void salva(Utente u) {
        save(u);
    }
}
