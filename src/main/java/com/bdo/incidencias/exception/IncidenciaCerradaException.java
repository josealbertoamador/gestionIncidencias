package com.bdo.incidencias.exception;

public class IncidenciaCerradaException extends RuntimeException {

    public IncidenciaCerradaException(Long id) {
        super("No se puede reabrir la incidencia cerrada con identificador: " + id);
    }
}
