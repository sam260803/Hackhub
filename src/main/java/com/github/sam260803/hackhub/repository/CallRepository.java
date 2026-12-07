package com.github.sam260803.hackhub.repository;

import com.github.sam260803.hackhub.entity.Call;

public interface CallRepository {
    Call getCall(int id);

    void salva(Call c);
}
