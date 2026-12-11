package com.github.sam260803.hackhub.entity;

import com.github.sam260803.hackhub.state.Archiviato;
import com.github.sam260803.hackhub.state.Concluso;
import com.github.sam260803.hackhub.state.InCorso;
import com.github.sam260803.hackhub.state.InIscrizione;
import com.github.sam260803.hackhub.state.InValutazione;
import com.github.sam260803.hackhub.state.StatoHackathon;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class StatoHackathonConverter implements AttributeConverter<StatoHackathon, String> {

    @Override
    public String convertToDatabaseColumn(StatoHackathon stato) {
        if (stato == null) {
            return null;
        }
        return stato.getClass().getSimpleName();
    }

    @Override
    public StatoHackathon convertToEntityAttribute(String value) {
        if (value == null) {
            return null;
        }
        return switch (value) {
            case "InIscrizione" -> new InIscrizione();
            case "InCorso" -> new InCorso();
            case "InValutazione" -> new InValutazione();
            case "Concluso" -> new Concluso();
            case "Archiviato" -> new Archiviato();
            default -> throw new IllegalArgumentException("Stato hackathon sconosciuto: " + value);
        };
    }
}
