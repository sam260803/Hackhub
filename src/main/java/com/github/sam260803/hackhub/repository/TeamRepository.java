package com.github.sam260803.hackhub.repository;

import com.github.sam260803.hackhub.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TeamRepository extends JpaRepository<Team, Integer> {

    @Query("select t from Team t where t.nome = :nome")
    Team getTeam(@Param("nome") String nome);

    @Query("select t from Team t join t.membri m where m.id = :idMembro")
    Team getTeam(@Param("idMembro") int idMembro);

    default void salva(Team t) {
        save(t);
    }
}
