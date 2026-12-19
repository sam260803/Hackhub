package com.github.sam260803.hackhub.entity;

import com.github.sam260803.hackhub.state.Bozza;
import com.github.sam260803.hackhub.state.Inviata;
import com.github.sam260803.hackhub.state.StatoSottomissione;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class StatoSottomissioneConverter implements AttributeConverter<StatoSottomissione, String> {

    @Override
    public String convertToDatabaseColumn(StatoSottomissione stato) {
        if (stato == null) {
            return null;
        }
        return stato.getClass().getSimpleName();
    }

    @Override
    public StatoSottomissione convertToEntityAttribute(String value) {
        if (value == null) {
            return null;
        }
        return switch (value) {
            case "Bozza" -> new Bozza();
            case "Inviata" -> new Inviata();
            default -> throw new IllegalArgumentException(
                    "Stato sottomissione sconosciuto: " + value);
        };
    }
}
