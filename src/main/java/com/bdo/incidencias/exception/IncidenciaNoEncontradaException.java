package com.bdo.incidencias.exception;

public class IncidenciaNoEncontradaException extends RuntimeException {

    public IncidenciaNoEncontradaException(Long id) {
        super("No existe ninguna incidencia con identificador: " + id);
    }
}
