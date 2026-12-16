package com.github.sam260803.hackhub.service;

import com.github.sam260803.hackhub.entity.Call;
import org.springframework.stereotype.Component;

/**
 * Sistema esterno di calendar: gestisce la prenotazione degli slot.
 */
@Component
public class CalendarSystem {
    /**
     * Prenota lo slot della call e restituisce il riferimento della prenotazione.
     */
    public String prenota(Call c) {
        if (c == null) {
            return null;
        }
        return "CAL-" + c.getId();
    }
}
