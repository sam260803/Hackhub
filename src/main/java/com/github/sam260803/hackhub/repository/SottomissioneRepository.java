package com.github.sam260803.hackhub.repository;

import com.github.sam260803.hackhub.entity.Sottomissione;
import com.github.sam260803.hackhub.state.StatoSottomissione;
import java.util.List;

public interface SottomissioneRepository {
    Sottomissione getSottomissione(int id);

    List<Sottomissione> getSottomissioni(int idHackathon, StatoSottomissione stato);

    List<Sottomissione> getSottomissioniSenzaValutazioni(int idHackathon);

    void salva(Sottomissione s);
}
