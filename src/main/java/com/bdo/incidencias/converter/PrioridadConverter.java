package com.bdo.incidencias.converter;


import com.bdo.incidencias.model.enums.Prioridad;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class PrioridadConverter implements AttributeConverter<Prioridad, Integer> {

    @Override
    public Integer convertToDatabaseColumn(Prioridad prioridad) {
        if (prioridad == null) {
            return null;
        }

        return prioridad.getCodigo();
    }

    @Override
    public Prioridad convertToEntityAttribute(Integer codigo) {
        if (codigo == null) {
            return null;
        }

        return Prioridad.obtenerPorCodigo(codigo);
    }
}