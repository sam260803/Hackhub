package com.github.sam260803.hackhub.repository;

import com.github.sam260803.hackhub.entity.Hackathon;
import com.github.sam260803.hackhub.state.StatoHackathon;
import java.util.List;

public interface HackathonRepository {
    Hackathon getHackathon(int id);

    List<Hackathon> getHackathons(StatoHackathon stato);

    void salva(Hackathon h);
}
