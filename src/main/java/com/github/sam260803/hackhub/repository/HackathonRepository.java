package com.github.sam260803.hackhub.repository;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.state.Archiviato;
import com.github.sam260803.hackhub.state.StatoHackathon;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface HackathonRepository extends JpaRepository<Hackathon, Integer> {

    default Hackathon getHackathon(int id) {
        return findById(id).orElse(null);
    }

    @Query("select h from Hackathon h where h.stato = :stato")
    List<Hackathon> getHackathons(@Param("stato") StatoHackathon stato);

    default List<Hackathon> getHackathonsNonArchiviati() {
        return trovaNonArchiviati(new Archiviato());
    }

    @Query("select h from Hackathon h where h.stato <> :stato")
    List<Hackathon> trovaNonArchiviati(@Param("stato") StatoHackathon stato);

    default void salva(Hackathon h) {
        save(h);
    }
}
