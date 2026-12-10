package com.github.sam260803.hackhub.entity;

import com.github.sam260803.hackhub.state.Accettato;
import com.github.sam260803.hackhub.state.Annullato;
import com.github.sam260803.hackhub.state.Pendente;
import com.github.sam260803.hackhub.state.Rifiutato;
import com.github.sam260803.hackhub.state.StatoInvito;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class StatoInvitoConverter implements AttributeConverter<StatoInvito, String> {

    @Override
    public String convertToDatabaseColumn(StatoInvito stato) {
        if (stato == null) {
            return null;
        }
        return stato.getClass().getSimpleName();
    }

    @Override
    public StatoInvito convertToEntityAttribute(String value) {
        if (value == null) {
            return null;
        }
        return switch (value) {
            case "Pendente" -> new Pendente();
            case "Accettato" -> new Accettato();
            case "Rifiutato" -> new Rifiutato();
            case "Annullato" -> new Annullato();
            default -> throw new IllegalArgumentException("Stato invito sconosciuto: " + value);
        };
    }
}
