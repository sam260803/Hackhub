package com.github.sam260803.hackhub.repository;

import com.github.sam260803.hackhub.entity.StatoTicket;
import com.github.sam260803.hackhub.entity.Ticket;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TicketRepository extends JpaRepository<Ticket, Integer> {

    default Ticket getTicket(int id) {
        return findById(id).orElse(null);
    }

    @Query("select t from Ticket t where t.hackathon.id = :idHackathon and t.stato = :stato")
    List<Ticket> getTickets(@Param("idHackathon") int idHackathon,
                            @Param("stato") StatoTicket stato);

    default void salva(Ticket t) {
        save(t);
    }
}
