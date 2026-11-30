package com.github.sam260803.hackhub.state;

import com.github.sam260803.hackhub.entity.Hackathon;

public interface StatoHackathon {
    void avanza(Hackathon hackathon);

    void proclamaVincitore(Hackathon hackathon);
}
