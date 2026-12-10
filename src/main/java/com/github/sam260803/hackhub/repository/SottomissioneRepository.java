package com.github.sam260803.hackhub.repository;

import com.github.sam260803.hackhub.entity.Sottomissione;
import com.github.sam260803.hackhub.state.Inviata;
import com.github.sam260803.hackhub.state.StatoSottomissione;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SottomissioneRepository extends JpaRepository<Sottomissione, Integer> {

    default Sottomissione getSottomissione(int id) {
        return findById(id).orElse(null);
    }

    @Query("select s from Sottomissione s where s.hackathon.id = :idHackathon and s.stato = :stato")
    List<Sottomissione> getSottomissioni(@Param("idHackathon") int idHackathon,
                                         @Param("stato") StatoSottomissione stato);

    @Query("select s from Sottomissione s "
            + "where s.hackathon.id = :idHackathon and s.stato = :stato and s.valutazione is null")
    List<Sottomissione> trovaSenzaValutazioni(@Param("idHackathon") int idHackathon,
                                              @Param("stato") StatoSottomissione stato);

    default List<Sottomissione> getSottomissioniSenzaValutazioni(int idHackathon) {
        return trovaSenzaValutazioni(idHackathon, new Inviata());
    }

    default void salva(Sottomissione s) {
        save(s);
    }
}
