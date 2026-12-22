package com.bdo.incidencias.converter;


import com.bdo.incidencias.model.enums.EstadoIncidencia;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class EstadoIncidenciaConverter implements AttributeConverter<EstadoIncidencia, Integer> {

    @Override
    public Integer convertToDatabaseColumn(EstadoIncidencia estado) {
        if (estado == null) {
            return null;
        }

        return estado.getCodigo();
    }

    @Override
    public EstadoIncidencia convertToEntityAttribute(Integer codigo) {
        if (codigo == null) {
            return null;
        }

        return EstadoIncidencia.obtenerPorCodigo(codigo);
    }
}