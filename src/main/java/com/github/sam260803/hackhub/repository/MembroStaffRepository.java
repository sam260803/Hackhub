package com.github.sam260803.hackhub.repository;

import com.github.sam260803.hackhub.entity.MembroStaff;
import com.github.sam260803.hackhub.entity.RuoloStaff;
import java.util.List;

public interface MembroStaffRepository {
    MembroStaff getStaff(int id);

    List<MembroStaff> getStaffByRuolo(RuoloStaff ruolo);

    void salva(MembroStaff m);
}
