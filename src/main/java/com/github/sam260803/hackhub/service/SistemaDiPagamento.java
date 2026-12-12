package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Team;

/**
 * Sistema esterno di pagamento: eroga il premio al team vincitore.
 */
public class SistemaDiPagamento {
    /**
     * Eroga il premio al team indicato; restituisce true se il pagamento va a buon fine.
     */
    public boolean eroga(double premio, Team t) {
        return premio > 0 && t != null;
    }
}
